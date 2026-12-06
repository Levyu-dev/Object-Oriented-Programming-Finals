package Quiz;

import java.util.*;

abstract class TeacherQuestions{
    
    public enum Difficulty {
        EASY, MEDIUM, HARD
    }

    public enum Topic {
        VARIABLES_DATA, OPERATORS, CONDITIONAL_STATEMENTS, LOOPS, METHODS, ARRAYS, OOP, EXCEPTION_HANDLING
    }

    //Attributes
    protected String questionText;
    protected String correctAnswer;
    protected Difficulty difficulty;
    protected Topic topic;
    protected int points;

    //Question parameter
    TeacherQuestions(String questionText, String correctAnswer, Difficulty difficulty, Topic topic, int points) {
        this.questionText = questionText;
        this.correctAnswer = correctAnswer;
        this.difficulty = difficulty;
        this.topic = topic;
        this.points = points;
    }

    //Abstract operation
    abstract void showQuestions();
    
    //Boolean Constructor that checks the answer if it's correct or not
    boolean askQuestions (Scanner input) {
        showQuestions();
        System.out.println("Enter your answer: ");
        String userAnswer = input.nextLine();

        if (checkAnswer(userAnswer)) {
            System.out.println("Correct!");
            return true;
        }

        else {
            System.out.println("Wrong Answer! The correct answer is " + correctAnswer);
            return false;
        } 
    }

    //Ignores the case difference in scanner inputs
    protected boolean checkAnswer (String userAnswer) {
        return userAnswer.equalsIgnoreCase(correctAnswer);
    }

    //Gets the question text
    public String getQuestionText() {
        return questionText;
    }

    //Gets the quiz difficulty
    public Difficulty getDifficulty() {
        return difficulty;
    }

    //Gets the quiz topic
    public Topic getTopic() {
        return topic;
    }

    //Gets the points
    public int getPoints() {
        return points;
    }
}

//Sub classes for every type of questions using overriding

class MultipleChoiceQuestions extends Questions {
    private String[] choices;

    MultipleChoiceQuestions(String questionText, String[] choices, String correctAnswer, Difficulty difficulty, Topic topic, int points) {
        super(questionText, correctAnswer, difficulty, topic, points);
        this.choices = choices;
    }

    @Override
    void showQuestions() {
        System.out.println("[MULTIPLE CHOICE] " + questionText);
        for (String c :choices) {
            System.out.println(c);
        }
    }
}

class IdentificationQuestions extends Questions {

    IdentificationQuestions(String questionText, String correctAnswer, Difficulty difficulty, Topic topic, int points) {
        super(questionText, correctAnswer, difficulty, topic, points);
    }

    @Override
    void showQuestions() {
        System.out.println("[IDENTIFICATION] " + questionText);
    }
}

class CodeOutputQuestions extends Questions {
    CodeOutputQuestions(String questionText, String correctAnswer, Difficulty difficulty, Topic topic, int points) {
        super(questionText, correctAnswer, difficulty, topic, points);
    }

    @Override
    void showQuestions() {
        System.out.println("\n[CODE TRACING] Enter the code's predicted output.\n" + questionText);
    }
}

class CodeCompletionQuestions extends Questions {
    CodeCompletionQuestions(String questionText, String correctAnswer, Difficulty difficulty, Topic topic, int points) {
        super(questionText, correctAnswer, difficulty, topic, points);
    }

    @Override
    void showQuestions() {
        System.out.println("\n[CODE COMPLETION] Fill the missing keywords in the code to make it run.\n" + questionText);
    }
}

class DebuggingQuestions extends Questions {
    DebuggingQuestions(String questionText, String correctAnswer, Difficulty difficulty, Topic topic, int points) {
        super(questionText, correctAnswer, difficulty, topic, points);
    }

    @Override
    void showQuestions() {
        System.out.println("\n[DEBUGGING] Find the errors present in the code and enter the right or missing code.\n" + questionText);
    }
}