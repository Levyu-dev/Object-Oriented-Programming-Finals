package App.ui;

import App.controller.ApplicationController;
import App.model.QuizEvent;
import App.model.MultipleChoiceQuestion;
import App.model.QuizQuestion;
import App.model.QuizQuestionBank;
import App.model.UserSession;
import Quiz.FinalBossChallenge;
import Quiz.InvalidQuizSubmissionException;
import Quiz.PartyMode;
import Quiz.Questions;
import Quiz.Quiz;
import Quiz.QuizGenerator;
import Quiz.QuizResult;
import Quiz.QuizSettings;
import Quiz.TimedQuiz;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class QuizPlayPanel extends BaseScreen {
    public enum QuizMode {
        STANDARD,
        QUICK_PRACTICE,
        TIMED,
        FINAL_BOSS,
        PARTY
    }

    private List<Questions> quizQuestions = new ArrayList<>();
    private int currentQuestionIndex = 0;
    private int score = 0;
    private boolean answerSubmitted;
    private boolean quizFinished;
    private int lastQuestionCount;

    private JLabel progressLabel;
    private JLabel badgeLabel;
    private JLabel feedbackLabel;
    private JTextArea questionArea;
    private JPanel questionCard;
    private JPanel quizContent;
    private JPanel answerPanel;
    private QuizMode quizMode = QuizMode.STANDARD;
    private javax.swing.Timer timedQuizTimer;
    private int secondsRemaining;
    private String countdownTitle = "";
    private final String[] partyPlayerNames = {"You", "Jumana", "Iyce"};
    private String activeQuickPracticeTopic = "";
    private String activeQuickPracticeDifficulty = "Medium";
    private UserSession.TeacherQuiz activeTeacherQuiz;
    private Quiz activeQuiz;
    private TimedQuiz activeTimedQuiz;
    private FinalBossChallenge activeFinalBoss;
    private PartyMode activePartyMode;

    public QuizPlayPanel(ApplicationController controller) {
        super(controller);
        setLayout(new BorderLayout(10, 0));
        setBackground(Theme.PALE_LIME);
        setBorder(new EmptyBorder(10, 12, 10, 12));

        JPanel topPanel = new JPanel(new BorderLayout(4, 4));
        topPanel.setBackground(Theme.PALE_LIME);

        progressLabel = new JLabel("Question 1");
        progressLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 15));
        progressLabel.setForeground(Theme.TEXT_DARK);

        badgeLabel = new JLabel("OOP QUIZ");
        badgeLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 11));
        badgeLabel.setForeground(Theme.DEEP_TEAL);

        topPanel.add(progressLabel, BorderLayout.NORTH);
        topPanel.add(badgeLabel, BorderLayout.SOUTH);

        questionCard = Theme.createRoundedCard(Theme.SOFT_LIME_CARD, 2);
        questionCard.setLayout(new BorderLayout());

        questionArea = new JTextArea(4, 40);
        questionArea.setEditable(false);
        questionArea.setLineWrap(true);
        questionArea.setWrapStyleWord(true);
        questionArea.setFont(new Font("Monospaced", Font.BOLD, 12));
        questionArea.setForeground(Theme.TEXT_DARK);
        questionArea.setBackground(Theme.SOFT_LIME_CARD);
        questionArea.setBorder(new EmptyBorder(0, 2, 0, 2));

        JScrollPane scroll = new JScrollPane(questionArea);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(Theme.SOFT_LIME_CARD);
        questionCard.add(scroll, BorderLayout.CENTER);

        quizContent = new JPanel();
        quizContent.setLayout(new BoxLayout(quizContent, BoxLayout.Y_AXIS));
        quizContent.setBackground(Theme.PALE_LIME);
        quizContent.add(topPanel);
        quizContent.add(questionCard);
        quizContent.add(Box.createVerticalStrut(18));
        feedbackLabel = new JLabel(" ");
        feedbackLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 12));
        feedbackLabel.setForeground(Theme.DEEP_TEAL);
        quizContent.add(feedbackLabel);
        add(quizContent, BorderLayout.NORTH);
    }

    public void startStandardQuiz(int questionCount) {
        quizMode = QuizMode.STANDARD;
        activeQuickPracticeTopic = "";
        activeTeacherQuiz = null;
        lastQuestionCount = questionCount;
        startShuffledQuiz(
                new Quiz("OOP Quiz"),
                QuizQuestionBank.createCoreQuizQuestions(),
                "OOP Basics",
                questionCount);
    }

    public void startQuickPractice(String topic, int questionCount) {
        startQuickPractice(topic, questionCount, "Medium");
    }

    public void startQuickPractice(String topic, int questionCount, String difficulty) {
        String selectedDifficulty = difficulty == null ? "Medium" : difficulty;
        List<QuizQuestion> topicQuestions =
                QuizQuestionBank.createQuestionsForTopic(topic, selectedDifficulty);
        List<Questions> availableQuestions = adaptQuestions(topicQuestions, topic);
        availableQuestions.addAll(
                QuizQuestionBank.createBackendQuestionsForTopic(topic, selectedDifficulty));
        if (availableQuestions.isEmpty()) {
            controller.showError(
                    "No " + selectedDifficulty + " questions are available for " + topic + ".");
            return;
        }
        if (questionCount < 1 || questionCount > availableQuestions.size()) {
            controller.showError(
                    "Choose between 1 and " + availableQuestions.size() + " questions.");
            return;
        }
        quizMode = QuizMode.QUICK_PRACTICE;
        activeQuickPracticeTopic = topic;
        activeQuickPracticeDifficulty = selectedDifficulty;
        activeTeacherQuiz = null;
        lastQuestionCount = questionCount;
        startQuizWithBackend(
                new Quiz("Quick Practice"),
                selectBackendQuestions(availableQuestions, questionCount));
    }

    private void startShuffledQuiz(
            Quiz quiz,
            List<QuizQuestion> availableQuestions,
            String topic,
            int questionCount) {
        try {
            List<QuizQuestion> selectedQuestions = selectQuestions(
                    availableQuestions, questionCount);
            startQuizWithBackend(
                    quiz, adaptQuestions(selectedQuestions, topic));
        } catch (IllegalArgumentException exception) {
            controller.showError(exception.getMessage());
        }
    }

    public void startTimedQuiz(int questionCount) {
        quizMode = QuizMode.TIMED;
        activeQuickPracticeTopic = "";
        activeTeacherQuiz = null;
        secondsRemaining = 60;
        lastQuestionCount = questionCount;
        activeTimedQuiz = new TimedQuiz("Timed Quiz", secondsRemaining);
        if (!startSelectedGameQuestions(activeTimedQuiz, questionCount)) {
            return;
        }
        startCountdown(secondsRemaining, "TIMED QUIZ");
    }

    public void startFinalBossQuiz(int questionCount) {
        quizMode = QuizMode.FINAL_BOSS;
        activeQuickPracticeTopic = "";
        activeTeacherQuiz = null;
        lastQuestionCount = questionCount;
        activeFinalBoss = new FinalBossChallenge("Final Boss", 100, 20, 3);
        startSelectedGameQuestions(activeFinalBoss, questionCount);
    }

    public void startPartyQuiz(int questionCount) {
        quizMode = QuizMode.PARTY;
        activeQuickPracticeTopic = "";
        activeTeacherQuiz = null;
        lastQuestionCount = questionCount;
        if (timedQuizTimer != null) {
            timedQuizTimer.stop();
        }
        List<Questions> partyQuestionBank = createGameQuestionPool();
        activePartyMode = new PartyMode(partyQuestionBank);
        try {
            activePartyMode.startSession(
                    Arrays.asList(partyPlayerNames), questionCount);
        } catch (IllegalArgumentException exception) {
            controller.showError(exception.getMessage());
            return;
        }
        activeQuiz = null;
        activeTimedQuiz = null;
        activeFinalBoss = null;
        quizQuestions = new ArrayList<>();
        currentQuestionIndex = 0;
        score = 0;
        quizFinished = false;
        answerSubmitted = false;
        feedbackLabel.setText(" ");
        refresh();
    }

    public void startTeacherQuiz(UserSession.TeacherQuiz quiz) {
        if (quiz == null) {
            controller.showError("This quiz is unavailable.");
            return;
        }
        QuizSettings settings;
        try {
            settings = quiz.createQuizSettings();
            settings.checkCanStart(quiz.getAttempts());
        } catch (InvalidQuizSubmissionException exception) {
            controller.showError(exception.getMessage());
            return;
        } catch (IllegalArgumentException exception) {
            controller.showError(exception.getMessage());
            return;
        }

        quizMode = QuizMode.STANDARD;
        activeQuickPracticeTopic = "";
        activeTeacherQuiz = quiz;
        List<Questions> teacherQuestions = new ArrayList<>();
        for (UserSession.TeacherQuestion question : quiz.getQuestions()) {
            if (question.getType() == UserSession.QuestionType.MULTIPLE_CHOICE) {
                teacherQuestions.add(Questions.multipleChoice(
                        question.getPrompt(),
                        question.getCorrectAnswer(),
                        Questions.Difficulty.MEDIUM,
                        Questions.Topic.OOP,
                        Math.max(1, question.getPoints()),
                        question.getChoices()));
            } else {
                teacherQuestions.add(Questions.shortAnswer(
                        question.getPrompt(),
                        question.getCorrectAnswer(),
                        Questions.Difficulty.MEDIUM,
                        Questions.Topic.OOP,
                        Math.max(1, question.getPoints())));
            }
        }
        lastQuestionCount = teacherQuestions.size();
        if (startQuizWithBackend(new Quiz(quiz.getTitle(), settings), teacherQuestions)) {
            startCountdown(settings.getTimeLimitSeconds(), quiz.getTitle());
        }
    }

    private void startCountdown(int timeLimitSeconds, String title) {
        if (timedQuizTimer != null) {
            timedQuizTimer.stop();
        }
        secondsRemaining = timeLimitSeconds;
        countdownTitle = title;
        badgeLabel.setText(countdownTitle + " - " + secondsRemaining + " seconds");
        timedQuizTimer = new javax.swing.Timer(1000, timerEvent -> {
            secondsRemaining--;
            if (secondsRemaining <= 0) {
                timedQuizTimer.stop();
                if (activeTimedQuiz != null) {
                    activeTimedQuiz.markTimeExpired();
                }
                finishQuiz("Time is up!", QuizEvent.TIME_EXPIRED);
            } else {
                badgeLabel.setText(countdownTitle + " - " + secondsRemaining + " seconds");
            }
        });
        timedQuizTimer.start();
    }

    private boolean startQuizWithBackend(Quiz quiz, List<Questions> selectedQuestions) {
        if (timedQuizTimer != null) {
            timedQuizTimer.stop();
        }
        activeQuiz = quiz;
        activeTimedQuiz = quiz instanceof TimedQuiz ? (TimedQuiz) quiz : null;
        activeFinalBoss = quiz instanceof FinalBossChallenge
                ? (FinalBossChallenge) quiz
                : null;
        activePartyMode = null;
        quiz.addAll(selectedQuestions);
        try {
            quiz.startSession();
        } catch (InvalidQuizSubmissionException exception) {
            controller.showError(exception.getMessage());
            return false;
        }
        quizQuestions = quiz.getRandomizedQuestions();
        currentQuestionIndex = 0;
        score = 0;
        quizFinished = false;
        answerSubmitted = false;
        feedbackLabel.setText(" ");
        refresh();
        return true;
    }

    private boolean startSelectedGameQuestions(Quiz quiz, int questionCount) {
        try {
            return startQuizWithBackend(
                    quiz, selectBackendQuestions(createGameQuestionPool(), questionCount));
        } catch (IllegalArgumentException exception) {
            controller.showError(exception.getMessage());
            return false;
        }
    }

    private List<Questions> createGameQuestionPool() {
        List<Questions> questions = adaptQuestions(
                QuizQuestionBank.createAllQuizQuestions(), "Java Basics");
        questions.addAll(QuizGenerator.getQuestionBank());
        return questions;
    }

    private List<Questions> selectBackendQuestions(
            List<Questions> availableQuestions, int questionCount) {
        if (questionCount < 1 || questionCount > availableQuestions.size()) {
            throw new IllegalArgumentException(
                    "Choose between 1 and " + availableQuestions.size() + " questions.");
        }
        List<Questions> shuffled = new ArrayList<>(availableQuestions);
        Collections.shuffle(shuffled);
        return new ArrayList<>(shuffled.subList(0, questionCount));
    }

    private List<QuizQuestion> selectQuestions(
            List<QuizQuestion> availableQuestions,
            int questionCount) {
        if (questionCount < 1 || questionCount > availableQuestions.size()) {
            throw new IllegalArgumentException(
                    "Choose between 1 and " + availableQuestions.size() + " questions.");
        }
        List<QuizQuestion> shuffled = new ArrayList<>(availableQuestions);
        Collections.shuffle(shuffled);
        return new ArrayList<>(shuffled.subList(0, questionCount));
    }

    private List<Questions> adaptQuestions(
            List<QuizQuestion> appQuestions,
            String topicName) {
        List<Questions> adapted = new ArrayList<>();
        Questions.Topic topic = getBackendTopic(topicName);
        for (QuizQuestion question : appQuestions) {
            Questions.Difficulty difficulty = Questions.Difficulty.valueOf(
                    question.getDifficulty().name());
            String[] choices = question instanceof MultipleChoiceQuestion
                    ? ((MultipleChoiceQuestion) question).getChoices()
                    : new String[0];
            adapted.add(new AppQuestionAdapter(question, difficulty, topic, choices));
        }
        return adapted;
    }

    private Questions.Topic getBackendTopic(String topicName) {
        if ("Conditionals".equals(topicName)) {
            return Questions.Topic.CONDITIONAL_STATEMENTS;
        }
        if ("Loops".equals(topicName)) {
            return Questions.Topic.LOOPS;
        }
        if ("Methods".equals(topicName)) {
            return Questions.Topic.METHODS;
        }
        if ("Arrays".equals(topicName)) {
            return Questions.Topic.ARRAYS;
        }
        if ("Variables & Data Types".equals(topicName) || "Java Basics".equals(topicName)) {
            return Questions.Topic.VARIABLES_DATA;
        }
        if ("Operators".equals(topicName)) {
            return Questions.Topic.OPERATORS;
        }
        if ("Exception Handling".equals(topicName)) {
            return Questions.Topic.EXCEPTION_HANDLING;
        }
        return Questions.Topic.OOP;
    }

    private static class AppQuestionAdapter extends Questions {
        private final QuizQuestion question;
        private final String[] choices;

        private AppQuestionAdapter(
                QuizQuestion question,
                Questions.Difficulty difficulty,
                Questions.Topic topic,
                String[] choices) {
            super(question.getQuestionText(), question.getCorrectAnswer(),
                    difficulty, topic, Math.max(1, question.getPoints()));
            this.question = question;
            this.choices = choices.clone();
        }

        @Override
        public void showQuestions() {
        }

        @Override
        protected boolean checkAnswer(String answer) {
            return question.checkAnswer(answer);
        }

        @Override
        public String[] getChoices() {
            return choices.clone();
        }
    }

    @Override
    public void refresh() {
        if (quizFinished
                || (activePartyMode == null && quizQuestions.isEmpty())
                || (activePartyMode != null && activePartyMode.isFinished())) {
            return;
        }

        Questions currentQuestion = activePartyMode == null
                ? quizQuestions.get(currentQuestionIndex)
                : activePartyMode.getCurrentQuestion();
        answerSubmitted = false;
        score = activePartyMode == null
                ? activeQuiz.getScore()
                : activePartyMode.getScore(activePartyMode.getCurrentPlayerName());
        controller.reactStudyBuddyToEvent(currentQuestion.isMultipleChoice()
                ? QuizEvent.QUESTION_PRESENTED
                : QuizEvent.CHALLENGING_QUESTION);
        int visibleQuestionNumber = activePartyMode == null
                ? currentQuestionIndex + 1
                : activePartyMode.getCurrentQuestionNumber();
        int totalQuestionCount = activePartyMode == null
                ? quizQuestions.size()
                : activePartyMode.getTotalQuestions();
        progressLabel.setText("Question " + visibleQuestionNumber + " of "
                + totalQuestionCount + "  |  Score: " + score);
        String questionType = currentQuestion.isMultipleChoice()
                ? "MULTIPLE CHOICE"
                : "SHORT ANSWER";
        String quizModeLabel = quizMode == QuizMode.TIMED ? "TIMED"
                : quizMode == QuizMode.FINAL_BOSS ? "FINAL BOSS"
                : quizMode == QuizMode.PARTY
                        ? "PARTY - " + activePartyMode.getCurrentPlayerName()
                : quizMode == QuizMode.QUICK_PRACTICE
                        ? "QUICK PRACTICE - " + activeQuickPracticeTopic
                                + " (" + activeQuickPracticeDifficulty + ")"
                : "OOP QUIZ";
        if (timedQuizTimer != null && timedQuizTimer.isRunning()) {
            badgeLabel.setText(countdownTitle + " - " + secondsRemaining + " seconds");
        } else if (quizMode == QuizMode.FINAL_BOSS) {
            badgeLabel.setText(quizModeLabel + " - Boss "
                    + activeFinalBoss.getBossHealth() + " HP / You "
                    + activeFinalBoss.getLives() + " lives");
        } else {
            badgeLabel.setText(quizModeLabel + " - " + questionType + " - "
                    + currentQuestion.getPoints() + " POINTS");
        }
        questionArea.setText(currentQuestion.getQuestionText());
        questionArea.setCaretPosition(0);
        questionCard.setVisible(!currentQuestion.getQuestionText().trim().isEmpty());

        if (answerPanel != null) {
            quizContent.remove(answerPanel);
        }

        if (currentQuestion.isMultipleChoice()) {
            String[] choices = currentQuestion.getChoices();
            JPanel answerChoiceGrid = new JPanel(
                    new GridLayout(choices.length, 1, 0, 8));
            answerChoiceGrid.setBackground(Theme.PALE_LIME);

            for (int index = 0; index < choices.length; index++) {
                String choiceText = choices[index];
                String answerLetter = String.valueOf((char) ('A' + index));
                String displayChoice = choiceText.matches("(?i)^[A-D][).].*")
                        ? choiceText
                        : answerLetter + ". " + choiceText;
                JButton answerButton = Theme.createPrimaryButton(
                        "<html><div style='width:240px; text-align:left;'>"
                                + displayChoice + "</div></html>");
                answerButton.setHorizontalAlignment(SwingConstants.LEFT);
                answerButton.setMargin(new Insets(0, 12, 0, 12));
                answerButton.addActionListener(
                        event -> submitAnswer(currentQuestion, answerLetter));
                answerChoiceGrid.add(answerButton);
            }
            answerPanel = answerChoiceGrid;
        } else {
            JPanel inputBox = Theme.createRoundedCard(Theme.SOFT_LIME_CARD, 12);
            inputBox.setLayout(new BorderLayout(8, 8));

            JLabel prompt = new JLabel("Enter your answer:");
            prompt.setFont(new Font(Theme.UI_FONT, Font.BOLD, 12));
            prompt.setForeground(Theme.TEXT_DARK);

            JTextField answerField = new JTextField();
            Theme.styleTextField(answerField);

            JButton submitBtn = Theme.createPrimaryButton("SUBMIT ANSWER");
            submitBtn.addActionListener(
                    event -> submitAnswer(currentQuestion, answerField.getText()));

            inputBox.add(prompt, BorderLayout.NORTH);
            inputBox.add(answerField, BorderLayout.CENTER);
            inputBox.add(submitBtn, BorderLayout.SOUTH);
            answerPanel = inputBox;
        }

        quizContent.add(answerPanel);
        quizContent.revalidate();
        revalidate();
        repaint();
    }

    private void submitAnswer(Questions question, String userAnswer) {
        if (answerSubmitted || quizFinished) {
            return;
        }
        answerSubmitted = true;
        boolean correct;
        try {
            correct = activePartyMode == null
                    ? activeQuiz.submitAnswer(question, userAnswer)
                    : activePartyMode.submitAnswer(userAnswer);
        } catch (IllegalArgumentException | IllegalStateException exception) {
            answerSubmitted = false;
            controller.showError(exception.getMessage());
            return;
        }
        controller.reactStudyBuddyToEvent(
                correct ? QuizEvent.CORRECT_ANSWER : QuizEvent.INCORRECT_ANSWER);
        if (correct) {
            feedbackLabel.setForeground(Theme.DEEP_TEAL);
            feedbackLabel.setText("Correct!");
        } else {
            feedbackLabel.setForeground(new Color(150, 45, 45));
            feedbackLabel.setText("Incorrect. Correct answer: "
                    + question.getCorrectAnswer());
        }

        if (activePartyMode != null) {
            if (activePartyMode.isFinished()) {
                finishQuiz("Party Mode is complete.", QuizEvent.QUIZ_COMPLETED);
            } else {
                refresh();
            }
            return;
        }

        score = activeQuiz.getScore();
        if (activeFinalBoss != null
                && (activeFinalBoss.getBossHealth() == 0
                        || activeFinalBoss.getLives() == 0)) {
            finishQuiz(
                    activeFinalBoss.isVictory()
                            ? "You defeated the final boss!"
                            : "The boss defeated you!",
                    QuizEvent.QUIZ_COMPLETED);
            return;
        }

        currentQuestionIndex++;
        if (currentQuestionIndex < quizQuestions.size()) {
            refresh();
            return;
        }

        finishQuiz("Quiz complete!", QuizEvent.QUIZ_COMPLETED);
    }

    private void finishQuiz(String resultMessage, QuizEvent completionEvent) {
        if (quizFinished) {
            return;
        }
        quizFinished = true;
        if (timedQuizTimer != null) {
            timedQuizTimer.stop();
        }
        QuizResult result;
        if (activePartyMode != null) {
            if (!activePartyMode.claimResult()) {
                quizFinished = false;
                return;
            }
            result = activePartyMode.getResult("You");
        } else {
            if (activeQuiz == null || !activeQuiz.claimResult()) {
                quizFinished = false;
                return;
            }
            result = activeQuiz.getResult();
        }
        if (result == null) {
            controller.showError("Quiz results are unavailable.");
            return;
        }

        List<String> unlockedAchievements = result.getAnswered() == 0
                ? java.util.Collections.emptyList()
                : controller.getSession().recordQuizCompletion(
                        getProgressTopic(), result.getXpEarned(),
                        result.getCorrect(), result.getAnswered());
        if (activeTeacherQuiz != null) {
            controller.getSession().recordTeacherQuizAttempt(
                    controller.getSession().getCurrentSection(),
                    activeTeacherQuiz, result.getCorrect(), result.getTotalQuestions());
        }
        StringBuilder completionMessage = new StringBuilder(resultMessage)
                .append("\nMode: ").append(result.getModeName())
                .append("\nCorrect: ").append(result.getCorrect())
                .append("\nIncorrect: ").append(result.getIncorrect())
                .append("\nUnanswered: ")
                .append(result.getTotalQuestions() - result.getAnswered())
                .append("\nAccuracy: ")
                .append(String.format(java.util.Locale.ROOT, "%.1f%%", result.getAccuracy()))
                .append("\nXP earned: +").append(result.getXpEarned());
        if (activeFinalBoss != null) {
            completionMessage.append("\nBoss result: ")
                    .append(activeFinalBoss.isVictory() ? "Victory" : "Not defeated");
        }
        if (activePartyMode != null) {
            completionMessage.append("\n\n").append(activePartyMode.getResultsSummary());
        }
        if (!unlockedAchievements.isEmpty()) {
            completionMessage.append("\nAchievements: ")
                    .append(String.join(", ", unlockedAchievements));
        }
        String[] options = {"Retry", "Dashboard"};
        int selected = JOptionPane.showOptionDialog(
                this,
                completionMessage.toString(),
                "Quiz Results",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]);
        if (selected == 0) {
            retryLastQuiz();
            return;
        }

        controller.showStudentScreen("STUDENT_DASH");
        controller.reactStudyBuddyToEvent(completionEvent);
        if (!unlockedAchievements.isEmpty()) {
            controller.reactStudyBuddyToAchievement(unlockedAchievements.get(0));
        }
    }

    private String getProgressTopic() {
        if (activeTeacherQuiz != null) {
            return activeTeacherQuiz.getTitle();
        }
        if (!activeQuickPracticeTopic.isEmpty()) {
            return activeQuickPracticeTopic;
        }
        switch (quizMode) {
            case TIMED:
                return "Timed Quiz";
            case FINAL_BOSS:
                return "Final Boss";
            case PARTY:
                return "Party Mode";
            default:
                return "OOP Basics";
        }
    }

    private void retryLastQuiz() {
        if (activeTeacherQuiz != null) {
            startTeacherQuiz(activeTeacherQuiz);
            return;
        }
        switch (quizMode) {
            case QUICK_PRACTICE:
                startQuickPractice(
                        activeQuickPracticeTopic,
                        lastQuestionCount,
                        activeQuickPracticeDifficulty);
                break;
            case TIMED:
                startTimedQuiz(lastQuestionCount);
                break;
            case FINAL_BOSS:
                startFinalBossQuiz(lastQuestionCount);
                break;
            case PARTY:
                startPartyQuiz(lastQuestionCount);
                break;
            case STANDARD:
            default:
                startStandardQuiz(lastQuestionCount);
                break;
        }
    }
}
