package Quiz;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuizGenerator {

    private static final List<Questions> questionBank = new ArrayList<>();

    static {
        populateQuestionBank();
    }

    private static void populateQuestionBank() {

        questionBank.add(new MultipleChoiceQuestions(
                "Which keyword declares an integer variable in Java?",
                "int",
                Questions.Difficulty.EASY,
                Questions.Topic.VARIABLES_DATA,
                5,
                new String[]{"int", "integer", "number", "var"}
        ));

        questionBank.add(new IdentificationQuestions(
                "What is the symbol used for assignment in Java?",
                "=",
                Questions.Difficulty.EASY,
                Questions.Topic.OPERATORS,
                5
        ));

        questionBank.add(new MultipleChoiceQuestions(
                "Which operator checks whether two values are equal?",
                "==",
                Questions.Difficulty.EASY,
                Questions.Topic.OPERATORS,
                5,
                new String[]{"=", "==", "!=", "&&"}
        ));

        questionBank.add(new CodeOutputQuestions(
                "int x = 5;\nSystem.out.println(x + 3);",
                "8",
                Questions.Difficulty.EASY,
                Questions.Topic.VARIABLES_DATA,
                5
        ));

        questionBank.add(new MultipleChoiceQuestions(
                "Which statement is used to make a decision in Java?",
                "if",
                Questions.Difficulty.EASY,
                Questions.Topic.CONDITIONAL_STATEMENTS,
                5,
                new String[]{"for", "if", "class", "void"}
        ));

        questionBank.add(new CodeOutputQuestions(
                "for (int i = 0; i < 3; i++) {\n    System.out.print(i);\n}",
                "012",
                Questions.Difficulty.MEDIUM,
                Questions.Topic.LOOPS,
                10
        ));

        questionBank.add(new IdentificationQuestions(
                "What keyword is used to define a method that returns no value?",
                "void",
                Questions.Difficulty.EASY,
                Questions.Topic.METHODS,
                5
        ));

        questionBank.add(new MultipleChoiceQuestions(
                "What is the index of the first element in a Java array?",
                "0",
                Questions.Difficulty.EASY,
                Questions.Topic.ARRAYS,
                5,
                new String[]{"0", "1", "-1", "10"}
        ));

        questionBank.add(new IdentificationQuestions(
                "What keyword is used to create an object in Java?",
                "new",
                Questions.Difficulty.EASY,
                Questions.Topic.OOP,
                5
        ));

        questionBank.add(new MultipleChoiceQuestions(
                "Which block handles an exception in Java?",
                "catch",
                Questions.Difficulty.MEDIUM,
                Questions.Topic.EXCEPTION_HANDLING,
                10,
                new String[]{"try", "catch", "throw", "finally"}
        ));

        questionBank.add(new CodeOutputQuestions(
                "int x = 10;\nif (x > 5) {\n    System.out.print(\"Yes\");\n} else {\n    System.out.print(\"No\");\n}",
                "Yes",
                Questions.Difficulty.MEDIUM,
                Questions.Topic.CONDITIONAL_STATEMENTS,
                10
        ));

        questionBank.add(new CodeCompletionQuestions(
                "Fill in the missing keyword:\n_____ class Student { }",
                "public",
                Questions.Difficulty.MEDIUM,
                Questions.Topic.OOP,
                10
        ));

        questionBank.add(new DebuggingQuestions(
                "Correct the error:\nint number = \"10\";",
                "int number = 10;",
                Questions.Difficulty.MEDIUM,
                Questions.Topic.VARIABLES_DATA,
                10
        ));
    }

    public static List<Questions> getQuestionBank() {
        return new ArrayList<>(questionBank);
    }

    public static List<Questions> getQuestionsByTopic(Questions.Topic topic) {
        List<Questions> filtered = new ArrayList<>();

        for (Questions question : questionBank) {
            if (question.getTopic() == topic) {
                filtered.add(question);
            }
        }

        return filtered;
    }

    public static List<Questions> getQuestionsByDifficulty(
            Questions.Difficulty difficulty) {

        List<Questions> filtered = new ArrayList<>();

        for (Questions question : questionBank) {
            if (question.getDifficulty() == difficulty) {
                filtered.add(question);
            }
        }

        return filtered;
    }

    public static Quiz generateQuiz(String title, int numberOfQuestions) {

        if (numberOfQuestions <= 0) {
            throw new IllegalArgumentException(
                    "Number of questions must be greater than zero.");
        }

        List<Questions> availableQuestions = getQuestionBank();

        if (numberOfQuestions > availableQuestions.size()) {
            throw new IllegalArgumentException(
                    "Not enough questions in the question bank.");
        }

        Collections.shuffle(availableQuestions);

        List<Questions> selectedQuestions =
                new ArrayList<>(availableQuestions.subList(0, numberOfQuestions));

        Quiz quiz = new Quiz(title);
        quiz.addAll(selectedQuestions);

        return quiz;
    }

    public static Quiz generateQuiz(String title,
                                    Questions.Topic topic,
                                    int numberOfQuestions) {

        List<Questions> availableQuestions = getQuestionsByTopic(topic);

        if (numberOfQuestions <= 0
                || numberOfQuestions > availableQuestions.size()) {
            throw new IllegalArgumentException(
                    "Invalid number of questions for this topic.");
        }

        Collections.shuffle(availableQuestions);

        Quiz quiz = new Quiz(title);
        quiz.addAll(new ArrayList<>(
                availableQuestions.subList(0, numberOfQuestions)));

        return quiz;
    }
}