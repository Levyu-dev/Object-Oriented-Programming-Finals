package Quiz;

import java.util.ArrayList;
import java.util.List;

public class TeacherQuestions {

    private final List<Questions> teacherQuestionBank = new ArrayList<>();

    public void addMultipleChoiceQuestion(
            String questionText,
            String correctAnswer,
            Questions.Difficulty difficulty,
            Questions.Topic topic,
            int points,
            String[] choices) {

        Questions question = new MultipleChoiceQuestions(
                questionText,
                correctAnswer,
                difficulty,
                topic,
                points,
                choices
        );

        teacherQuestionBank.add(question);
    }

    public void addIdentificationQuestion(
            String questionText,
            String correctAnswer,
            Questions.Difficulty difficulty,
            Questions.Topic topic,
            int points) {

        Questions question = new IdentificationQuestions(
                questionText,
                correctAnswer,
                difficulty,
                topic,
                points
        );

        teacherQuestionBank.add(question);
    }

    public void addCodeOutputQuestion(
            String questionText,
            String correctAnswer,
            Questions.Difficulty difficulty,
            Questions.Topic topic,
            int points) {

        Questions question = new CodeOutputQuestions(
                questionText,
                correctAnswer,
                difficulty,
                topic,
                points
        );

        teacherQuestionBank.add(question);
    }

    public void addCodeCompletionQuestion(
            String questionText,
            String correctAnswer,
            Questions.Difficulty difficulty,
            Questions.Topic topic,
            int points) {

        Questions question = new CodeCompletionQuestions(
                questionText,
                correctAnswer,
                difficulty,
                topic,
                points
        );

        teacherQuestionBank.add(question);
    }

    public void addDebuggingQuestion(
            String questionText,
            String correctAnswer,
            Questions.Difficulty difficulty,
            Questions.Topic topic,
            int points) {

        Questions question = new DebuggingQuestions(
                questionText,
                correctAnswer,
                difficulty,
                topic,
                points
        );

        teacherQuestionBank.add(question);
    }

    public List<Questions> getTeacherQuestionBank() {
        return new ArrayList<>(teacherQuestionBank);
    }

    public void addQuestionsToQuiz(Quiz quiz) {
        if (quiz == null) {
            throw new IllegalArgumentException("Quiz cannot be null.");
        }

        quiz.addAll(teacherQuestionBank);
    }

    public void displayTeacherQuestionBank() {
        System.out.println("\nTeacher Question Bank");
        System.out.println("--------------------");

        for (int i = 0; i < teacherQuestionBank.size(); i++) {
            Questions question = teacherQuestionBank.get(i);

            System.out.println((i + 1) + ". " + question.getQuestionText());
            System.out.println("Topic: " + question.getTopic());
            System.out.println("Difficulty: " + question.getDifficulty());
            System.out.println("Points: " + question.getPoints());
            System.out.println();
        }
    }
}