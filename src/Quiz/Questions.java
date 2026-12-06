package Quiz;

import java.util.Scanner;

public abstract class Questions {

    public enum Difficulty {
        EASY, MEDIUM, HARD
    }

    public enum Topic {
        VARIABLES_DATA,
        OPERATORS,
        CONDITIONAL_STATEMENTS,
        LOOPS,
        METHODS,
        ARRAYS,
        OOP,
        EXCEPTION_HANDLING
    }

    protected String questionText;
    protected String correctAnswer;
    protected Difficulty difficulty;
    protected Topic topic;
    protected int points;

    public Questions(String questionText, String correctAnswer,
                     Difficulty difficulty, Topic topic, int points) {

        if (questionText == null || questionText.trim().isEmpty()) {
            throw new IllegalArgumentException("Question cannot be empty.");
        }

        if (correctAnswer == null || correctAnswer.trim().isEmpty()) {
            throw new IllegalArgumentException("Correct answer cannot be empty.");
        }

        if (difficulty == null || topic == null) {
            throw new IllegalArgumentException("Difficulty and topic are required.");
        }

        if (points <= 0) {
            throw new IllegalArgumentException("Points must be greater than zero.");
        }

        this.questionText = questionText;
        this.correctAnswer = correctAnswer.trim();
        this.difficulty = difficulty;
        this.topic = topic;
        this.points = points;
    }

    public abstract void showQuestions();

    public boolean askQuestions(Scanner input) {
        showQuestions();
        System.out.print("Enter your answer: ");

        String userAnswer = input.nextLine().trim();

        if (checkAnswer(userAnswer)) {
            System.out.println("Correct!");
            return true;
        }

        System.out.println("Incorrect!");
        System.out.println("Correct answer: " + correctAnswer);
        return false;
    }

    protected boolean checkAnswer(String userAnswer) {
        return userAnswer != null
                && userAnswer.trim().equalsIgnoreCase(correctAnswer);
    }

    public String getQuestionText() {
        return questionText;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public Topic getTopic() {
        return topic;
    }

    public int getPoints() {
        return points;
    }

    public String[] getChoices() {
        return new String[0];
    }

    public boolean isMultipleChoice() {
        return getChoices().length > 0;
    }

    public boolean isCorrectAnswer(String userAnswer) {
        return checkAnswer(userAnswer);
    }

    public static Questions multipleChoice(
            String questionText,
            String correctAnswer,
            Difficulty difficulty,
            Topic topic,
            int points,
            String[] choices) {
        return new MultipleChoiceQuestions(
                questionText, correctAnswer, difficulty, topic, points, choices);
    }

    public static Questions shortAnswer(
            String questionText,
            String correctAnswer,
            Difficulty difficulty,
            Topic topic,
            int points) {
        return new IdentificationQuestions(
                questionText, correctAnswer, difficulty, topic, points);
    }
}

class MultipleChoiceQuestions extends Questions {

    private final String[] choices;

    public MultipleChoiceQuestions(String questionText, String correctAnswer,
                                   Difficulty difficulty, Topic topic,
                                   int points, String[] choices) {

        super(questionText, correctAnswer, difficulty, topic, points);

        if (choices == null || choices.length < 2) {
            throw new IllegalArgumentException("At least two choices are required.");
        }

        this.choices = choices.clone();
    }

    @Override
    public void showQuestions() {
        System.out.println("\n" + questionText);

        for (int i = 0; i < choices.length; i++) {
            System.out.println((char) ('A' + i) + ". " + choices[i]);
        }
    }

    @Override
    protected boolean checkAnswer(String userAnswer) {
        if (userAnswer == null) {
            return false;
        }

        String answer = userAnswer.trim();

        if (answer.equalsIgnoreCase(correctAnswer)) {
            return true;
        }

        if (answer.length() == 1) {
            int index = Character.toUpperCase(answer.charAt(0)) - 'A';

            if (index >= 0 && index < choices.length) {
                return choices[index].equalsIgnoreCase(correctAnswer)
                        || String.valueOf((char) ('A' + index))
                        .equalsIgnoreCase(correctAnswer);
            }
        }

        return false;
    }

    @Override
    public String[] getChoices() {
        return choices.clone();
    }
}

class IdentificationQuestions extends Questions {

    public IdentificationQuestions(String questionText, String correctAnswer,
                                   Difficulty difficulty, Topic topic, int points) {
        super(questionText, correctAnswer, difficulty, topic, points);
    }

    @Override
    public void showQuestions() {
        System.out.println("\n" + questionText);
    }
}

class CodeOutputQuestions extends Questions {

    public CodeOutputQuestions(String questionText, String correctAnswer,
                               Difficulty difficulty, Topic topic, int points) {
        super(questionText, correctAnswer, difficulty, topic, points);
    }

    @Override
    public void showQuestions() {
        System.out.println("\nPredict the output of this code:");
        System.out.println(questionText);
    }
}

class CodeCompletionQuestions extends Questions {

    public CodeCompletionQuestions(String questionText, String correctAnswer,
                                   Difficulty difficulty, Topic topic, int points) {
        super(questionText, correctAnswer, difficulty, topic, points);
    }

    @Override
    public void showQuestions() {
        System.out.println("\nComplete the missing code:");
        System.out.println(questionText);
    }
}

class DebuggingQuestions extends Questions {

    public DebuggingQuestions(String questionText, String correctAnswer,
                              Difficulty difficulty, Topic topic, int points) {
        super(questionText, correctAnswer, difficulty, topic, points);
    }

    @Override
    public void showQuestions() {
        System.out.println("\nFind and correct the error:");
        System.out.println(questionText);
    }
}