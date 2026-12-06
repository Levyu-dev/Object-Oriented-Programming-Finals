
package Quiz;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Quiz implements GameMode {

    private String title;
    protected List<Questions> questions;
    protected QuizSettings settings;

    protected int score;
    protected int attempts;
    protected int correctAnswers;
    protected int answeredQuestions;

    private boolean resultClaimed;
    private final Set<Questions> answeredQuestionSet =
            Collections.newSetFromMap(new IdentityHashMap<Questions, Boolean>());

    // Default constructor
    public Quiz(String title) {
        this(title, QuizSettings.defaults());
    }

    // Constructor with custom settings
    public Quiz(String title, QuizSettings settings) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Quiz title cannot be empty.");
        }

        if (settings == null) {
            throw new IllegalArgumentException("Quiz settings cannot be null.");
        }

        this.title = title;
        this.settings = settings;
        this.questions = new ArrayList<>();

        this.score = 0;
        this.attempts = 0;
        this.correctAnswers = 0;
        this.answeredQuestions = 0;
        this.resultClaimed = false;
    }

    // Add one question
    public void addQuestion(Questions question) {
        if (question == null) {
            return;
        }

        if (!containsQuestion(question.getQuestionText())) {
            questions.add(question);
        }
    }

    // Add multiple questions
    public void addAll(List<Questions> questionList) {
        if (questionList == null) {
            return;
        }

        for (Questions question : questionList) {
            addQuestion(question);
        }
    }

    // Check if a question already exists
    private boolean containsQuestion(String questionText) {
        if (questionText == null) {
            return false;
        }

        for (Questions question : questions) {
            if (question.getQuestionText() != null
                    && question.getQuestionText().equalsIgnoreCase(questionText)) {
                return true;
            }
        }

        return false;
    }

    // Return shuffled copy of the question list
    protected List<Questions> getShuffledQuestions() {
        List<Questions> shuffled = new ArrayList<>(questions);
        Collections.shuffle(shuffled);
        return shuffled;
    }

    public List<Questions> getRandomizedQuestions() {
        return getShuffledQuestions();
    }

    public void startSession() throws InvalidQuizSubmissionException {
        settings.checkCanStart(attempts);
        if (questions.isEmpty()) {
            throw new InvalidQuizSubmissionException(
                    "This quiz has no questions available.");
        }
        resetProgress();
        attempts++;
        onSessionStarted();
    }

    // Prepare quiz before starting
    protected boolean prepare() {
        try {
            startSession();

            System.out.println("\n===== " + title + " =====");
            System.out.println("Quiz is starting!");
            System.out.println("Total Questions: " + questions.size());

            return true;

        } catch (InvalidQuizSubmissionException e) {
            System.out.println("Cannot start quiz: " + e.getMessage());
            return false;
        }
    }

    protected void onSessionStarted() {
    }

    // Reset score and result data for a new attempt
    protected void resetProgress() {
        score = 0;
        correctAnswers = 0;
        answeredQuestions = 0;
        resultClaimed = false;
        answeredQuestionSet.clear();
    }

    // Record the answer result
    protected void recordResult(boolean correct) {
        answeredQuestions++;

        if (correct) {
            correctAnswers++;
            score++;
        }
    }

    public boolean submitAnswer(Questions question, String answer) {
        if (attempts == 0 || resultClaimed) {
            throw new IllegalStateException("Start an active quiz before submitting answers.");
        }
        if (question == null || !questions.contains(question)) {
            throw new IllegalArgumentException("The question does not belong to this quiz.");
        }
        if (!answeredQuestionSet.add(question)) {
            throw new IllegalStateException("This question has already been answered.");
        }

        boolean correct = question.isCorrectAnswer(answer);
        recordResult(correct);
        onAnswerSubmitted(correct);
        return correct;
    }

    protected void onAnswerSubmitted(boolean correct) {
    }

    // Start quiz
    @Override
    public void play(Scanner input) {
        if (input == null) {
            System.out.println("Scanner cannot be null.");
            return;
        }

        if (!prepare()) {
            return;
        }

        List<Questions> quizQuestions = getShuffledQuestions();

        for (Questions question : quizQuestions) {
            boolean correct = question.askQuestions(input);
            recordResult(correct);
        }

        showSummary();
    }

    // Display quiz summary
    protected void showSummary() {
        System.out.println("\n===== QUIZ SUMMARY =====");
        System.out.println("Quiz: " + title);
        System.out.println("Total Questions: " + questions.size());
        System.out.println("Answered: " + answeredQuestions);
        System.out.println("Correct Answers: " + correctAnswers);
        System.out.println("Incorrect Answers: "
                + (answeredQuestions - correctAnswers));
        System.out.println("Score: " + score);
        System.out.println("XP Earned: " + getXpEarned());
        System.out.println("========================");
    }

    // Generate quiz result
    public QuizResult getResult() {
        if (attempts == 0) {
            return null;
        }

        return new QuizResult(
                title,
                questions.size(),
                answeredQuestions,
                correctAnswers,
                getXpEarned(),
                settings.getPassingScore()
        );
    }

    // Claim result once
    public boolean claimResult() {
        if (resultClaimed || attempts == 0) {
            return false;
        }

        resultClaimed = true;
        return true;
    }

    // Calculate XP
    public int getXpEarned() {
        return score * 10;
    }

    // Interface method
    @Override
    public String getModeName() {
        return title;
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public int getScore() {
        return score;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public int getAnsweredQuestions() {
        return answeredQuestions;
    }

    public int getTotalQuestions() {
        return questions.size();
    }

    public List<Questions> getQuestions() {
        return Collections.unmodifiableList(questions);
    }

    public QuizSettings getSettings() {
        return settings;
    }
}
