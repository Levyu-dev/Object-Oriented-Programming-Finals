package App.model;

import Quiz.Questions;
import Quiz.QuizGenerator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class QuizQuestionBank {
    private static final List<String> QUICK_PRACTICE_TOPICS = Collections.unmodifiableList(Arrays.asList(
            "Variables & Data Types", "Operators", "Conditionals", "Loops",
            "Methods", "Arrays", "OOP", "Exception Handling"));

    public static List<String> getQuickPracticeTopics() {
        return QUICK_PRACTICE_TOPICS;
    }

    public static int getQuickPracticeQuestionCount(String topic) {
        return createQuestionsForTopic(topic).size()
                + getBackendQuestionsForTopic(topic).size();
    }

    public static int getQuickPracticeQuestionCount(String topic, String difficulty) {
        return createQuestionsForTopic(topic, difficulty).size()
                + createBackendQuestionsForTopic(topic, difficulty).size();
    }

    public static List<Questions> createBackendQuestionsForTopic(
            String topic, String difficulty) {
        Questions.Difficulty selectedDifficulty;
        try {
            selectedDifficulty = Questions.Difficulty.valueOf(
                    difficulty.trim().toUpperCase(java.util.Locale.ROOT));
        } catch (NullPointerException | IllegalArgumentException exception) {
            throw new IllegalArgumentException("Choose Easy, Medium, or Hard.", exception);
        }

        List<Questions> selectedQuestions = new ArrayList<>();
        for (Questions question : getBackendQuestionsForTopic(topic)) {
            if (question.getDifficulty() == selectedDifficulty) {
                selectedQuestions.add(question);
            }
        }
        return selectedQuestions;
    }

    private static List<Questions> getBackendQuestionsForTopic(String topic) {
        List<Questions> selectedQuestions = new ArrayList<>();
        for (Questions question : QuizGenerator.getQuestionBank()) {
            if (isInTopic(question.getTopic(), topic)) {
                selectedQuestions.add(question);
            }
        }
        return selectedQuestions;
    }

    private static boolean isInTopic(Questions.Topic questionTopic, String topic) {
        if ("Variables & Data Types".equals(topic) || "Java Basics".equals(topic)) {
            return questionTopic == Questions.Topic.VARIABLES_DATA;
        }
        if ("Operators".equals(topic)) {
            return questionTopic == Questions.Topic.OPERATORS;
        }
        if ("OOP".equals(topic) || "OOP Basics".equals(topic)) {
            return questionTopic == Questions.Topic.OOP;
        }
        if ("Conditionals".equals(topic)) {
            return questionTopic == Questions.Topic.CONDITIONAL_STATEMENTS;
        }
        if ("Loops".equals(topic)) {
            return questionTopic == Questions.Topic.LOOPS;
        }
        if ("Methods".equals(topic)) {
            return questionTopic == Questions.Topic.METHODS;
        }
        if ("Arrays".equals(topic)) {
            return questionTopic == Questions.Topic.ARRAYS;
        }
        if ("Exception Handling".equals(topic)) {
            return questionTopic == Questions.Topic.EXCEPTION_HANDLING;
        }
        return false;
    }

    public static List<QuizQuestion> createQuestionsForTopic(String topic) {
        if ("OOP".equals(topic) || "OOP Basics".equals(topic)) {
            return new ArrayList<>(createCoreQuizQuestions());
        }

        List<QuizQuestion> quizQuestions = new ArrayList<>();
        if ("Variables & Data Types".equals(topic) || "Java Basics".equals(topic)) {
            addMultipleChoiceQuestion(quizQuestions,
                    "Which primitive type stores whole numbers?",
                    "A) int", "B) String", "C) boolean", "D) char", "A");
            addMultipleChoiceQuestion(quizQuestions,
                    "Which declaration creates an integer variable?",
                    "A) int score;", "B) score int;", "C) integer score;", "D) var = score;", "A");
            addMultipleChoiceQuestion(quizQuestions,
                    "Which type stores text?",
                    "A) String", "B) int", "C) boolean", "D) double", "A");
            addMultipleChoiceQuestion(quizQuestions,
                    "Which type stores true or false?",
                    "A) char", "B) boolean", "C) double", "D) String", "B");
            addMultipleChoiceQuestion(quizQuestions,
                    "Which type can store decimal values with double precision?",
                    "A) int", "B) char", "C) double", "D) boolean", "C");
            addMultipleChoiceQuestion(quizQuestions,
                    "What is a variable?",
                    "A) A named place to store a value", "B) A loop", "C) A method", "D) A package", "A");
            addMultipleChoiceQuestion(quizQuestions,
                    "Which keyword makes a variable's value unchangeable?",
                    "A) final", "B) fixed", "C) const", "D) static", "A");
            addMultipleChoiceQuestion(quizQuestions,
                    "Which one is a reference type?",
                    "A) int", "B) boolean", "C) String", "D) char", "C");
        } else if ("Operators".equals(topic)) {
            addMultipleChoiceQuestion(quizQuestions,
                    "Which symbol assigns a value to a variable?",
                    "A) =", "B) ==", "C) !=", "D) >=", "A");
            addMultipleChoiceQuestion(quizQuestions,
                    "Which operator checks whether two values are equal?",
                    "A) =", "B) ==", "C) !", "D) +", "B");
            addMultipleChoiceQuestion(quizQuestions,
                    "Which operator means 'not equal'?",
                    "A) ==", "B) >=", "C) !=", "D) &&", "C");
            addMultipleChoiceQuestion(quizQuestions,
                    "Which operator adds two numbers?",
                    "A) +", "B) %", "C) /=", "D) ||", "A");
            addMultipleChoiceQuestion(quizQuestions,
                    "What does the % operator return?",
                    "A) A quotient", "B) A remainder", "C) A power", "D) A boolean", "B");
            addMultipleChoiceQuestion(quizQuestions,
                    "Which operator means logical AND?",
                    "A) ||", "B) &&", "C) !", "D) %", "B");
            addMultipleChoiceQuestion(quizQuestions,
                    "Which operator means logical OR?",
                    "A) ||", "B) &&", "C) ==", "D) !=", "A");
            addMultipleChoiceQuestion(quizQuestions,
                    "Which operator checks whether the left value is greater?",
                    "A) <", "B) <=", "C) >", "D) ==", "C");
        } else if ("Conditionals".equals(topic)) {
            addMultipleChoiceQuestion(quizQuestions,
                    "Which statement runs code only when a condition is true?",
                    "A) if", "B) import", "C) class", "D) return", "A");
            addMultipleChoiceQuestion(quizQuestions,
                    "Which keyword runs when an if condition is false?",
                    "A) extends", "B) else", "C) break", "D) static", "B");
            addMultipleChoiceQuestion(quizQuestions,
                    "What does else if let a program do?",
                    "A) Declare a class", "B) Test another condition", "C) Repeat a loop", "D) End the program", "B");
            addMultipleChoiceQuestion(quizQuestions,
                    "Which statement selects from matching cases?",
                    "A) switch", "B) while", "C) package", "D) new", "A");
            addMultipleChoiceQuestion(quizQuestions,
                    "What is the result of the condition 4 < 2?",
                    "A) true", "B) false", "C) 4", "D) 2", "B");
            addMultipleChoiceQuestion(quizQuestions,
                    "Which value means a condition is true?",
                    "A) yes", "B) 1", "C) true", "D) on", "C");
            addMultipleChoiceQuestion(quizQuestions,
                    "Which block runs when none of the earlier conditions match?",
                    "A) finally", "B) else", "C) catch", "D) continue", "B");
            addMultipleChoiceQuestion(quizQuestions,
                    "What does a nested if contain?",
                    "A) An if inside another if", "B) A loop inside a method",
                    "C) A class inside a package", "D) A variable inside an array", "A");
        } else if ("Loops".equals(topic)) {
            addMultipleChoiceQuestion(quizQuestions, "Which loop is convenient when the iteration count is known?", "A) for", "B) if", "C) switch", "D) try", "A");
            addMultipleChoiceQuestion(quizQuestions, "Which loop checks its condition before each iteration?", "A) do-while", "B) while", "C) constructor", "D) if-else", "B");
            addMultipleChoiceQuestion(quizQuestions, "Which loop always executes its body at least once?", "A) for", "B) while", "C) do-while", "D) enhanced for", "C");
            addMultipleChoiceQuestion(quizQuestions, "Which keyword exits a loop immediately?", "A) continue", "B) break", "C) skip", "D) stop", "B");
            addMultipleChoiceQuestion(quizQuestions, "Which keyword skips to the next loop iteration?", "A) continue", "B) break", "C) return", "D) exit", "A");
            addMultipleChoiceQuestion(quizQuestions, "What does i++ do?", "A) Decreases i", "B) Increases i by one", "C) Resets i to zero", "D) Compares i", "B");
            addMultipleChoiceQuestion(quizQuestions, "What can while (true) create if it never exits?", "A) An infinite loop", "B) A constructor", "C) An array", "D) A class", "A");
            addMultipleChoiceQuestion(quizQuestions, "What is a loop inside another loop called?", "A) Infinite loop", "B) Nested loop", "C) Conditional loop", "D) Return loop", "B");
        } else if ("Methods".equals(topic)) {
            addMultipleChoiceQuestion(quizQuestions, "Where is a method's return type written?", "A) Before its name", "B) After its body", "C) Inside its parameters", "D) It is omitted", "A");
            addMultipleChoiceQuestion(quizQuestions, "What does void mean for a method?", "A) It returns an integer", "B) It returns no value", "C) It cannot be called", "D) It is a class", "B");
            addMultipleChoiceQuestion(quizQuestions, "What is a parameter?", "A) A value received by a method", "B) A package name", "C) A loop condition", "D) An object created by new", "A");
            addMultipleChoiceQuestion(quizQuestions, "What is an argument?", "A) The method name", "B) A value passed to a method call", "C) The return type", "D) A class field", "B");
            addMultipleChoiceQuestion(quizQuestions, "When are two methods overloaded?", "A) Same name with different parameter lists", "B) Same body in two files", "C) Both are private", "D) Both return void", "A");
            addMultipleChoiceQuestion(quizQuestions, "Which keyword sends a value back from a method?", "A) yield", "B) return", "C) send", "D) break", "B");
            addMultipleChoiceQuestion(quizQuestions, "How can a static method be called without creating an object?", "A) Through its class name", "B) Through a loop", "C) Through a constructor only", "D) It cannot be called", "A");
            addMultipleChoiceQuestion(quizQuestions, "A variable declared inside a method is generally what?", "A) A local variable", "B) A package", "C) A superclass", "D) An interface", "A");
        } else if ("Arrays".equals(topic)) {
            addMultipleChoiceQuestion(quizQuestions, "What is the index of the first array element?", "A) 1", "B) 0", "C) -1", "D) It depends on the type", "B");
            addMultipleChoiceQuestion(quizQuestions, "How do you get an array's number of elements?", "A) size()", "B) count", "C) length", "D) capacity()", "C");
            addMultipleChoiceQuestion(quizQuestions, "Which declaration creates an integer array variable?", "A) int[] scores;", "B) array int scores;", "C) scores<int>;", "D) int scores[]()", "A");
            addMultipleChoiceQuestion(quizQuestions, "What is the last valid index of an array?", "A) length", "B) length + 1", "C) length - 1", "D) 0", "C");
            addMultipleChoiceQuestion(quizQuestions, "Which expression creates space for five integers?", "A) int[5] scores;", "B) new int[5]", "C) int scores(5)", "D) new array int", "B");
            addMultipleChoiceQuestion(quizQuestions, "What kind of values does a Java array hold?", "A) Values of its declared element type", "B) Any unrelated values", "C) Methods only", "D) Classes only", "A");
            addMultipleChoiceQuestion(quizQuestions, "Which loop is designed to visit each array value?", "A) enhanced for", "B) switch", "C) if", "D) do", "A");
            addMultipleChoiceQuestion(quizQuestions, "How do you access the first value in an array named values?", "A) values[1]", "B) values.first", "C) values[0]", "D) values()", "C");
        } else if ("Exception Handling".equals(topic)) {
            addMultipleChoiceQuestion(quizQuestions,
                    "Which block contains code that may cause an exception?",
                    "A) try", "B) catch", "C) finally", "D) switch", "A");
            addMultipleChoiceQuestion(quizQuestions,
                    "Which block handles an exception?",
                    "A) try", "B) catch", "C) throw", "D) return", "B");
            addMultipleChoiceQuestion(quizQuestions,
                    "Which block can run whether or not an exception occurs?",
                    "A) else", "B) finally", "C) switch", "D) while", "B");
            addMultipleChoiceQuestion(quizQuestions,
                    "Which keyword sends an exception to the caller?",
                    "A) throws", "B) throw", "C) catch", "D) final", "A");
            addMultipleChoiceQuestion(quizQuestions,
                    "Which keyword appears in a method declaration for a possible exception?",
                    "A) throws", "B) throw", "C) catch", "D) error", "A");
            addMultipleChoiceQuestion(quizQuestions,
                    "What exception can happen when dividing an integer by zero?",
                    "A) IOException", "B) ArithmeticException",
                    "C) NullPointerException", "D) NumberFormatException", "B");
            addMultipleChoiceQuestion(quizQuestions,
                    "Which exception can happen when parsing invalid number text?",
                    "A) NumberFormatException", "B) ArithmeticException",
                    "C) IOException", "D) IndexOutOfBoundsException", "A");
            addMultipleChoiceQuestion(quizQuestions,
                    "What should a catch block do?",
                    "A) Handle the error", "B) Start a loop", "C) Create a class", "D) Declare a package", "A");
        }
        assignDifficulties(quizQuestions);
        return quizQuestions;
    }

    public static List<QuizQuestion> createQuestionsForTopic(
            String topic,
            String difficulty) {
        QuizQuestion.Difficulty selectedDifficulty;
        try {
            selectedDifficulty = QuizQuestion.Difficulty.valueOf(
                    difficulty.trim().toUpperCase(java.util.Locale.ROOT));
        } catch (NullPointerException | IllegalArgumentException exception) {
            throw new IllegalArgumentException("Choose Easy, Medium, or Hard.", exception);
        }
        List<QuizQuestion> filtered = new ArrayList<>();
        for (QuizQuestion question : createQuestionsForTopic(topic)) {
            if (question.getDifficulty() == selectedDifficulty) {
                filtered.add(question);
            }
        }
        return filtered;
    }

    public static List<QuizQuestion> createAllQuizQuestions() {
        List<QuizQuestion> questions = new ArrayList<>(createCoreQuizQuestions());
        for (String topic : QUICK_PRACTICE_TOPICS) {
            if (!"OOP".equals(topic)) {
                questions.addAll(createQuestionsForTopic(topic));
            }
        }
        return questions;
    }

    public static int getGameModeQuestionCount() {
        return createAllQuizQuestions().size() + QuizGenerator.getQuestionBank().size();
    }

    private static void assignDifficulties(List<QuizQuestion> questions) {
        int easyEnd = (questions.size() + 2) / 3;
        int mediumEnd = (questions.size() * 2 + 2) / 3;
        for (int index = 0; index < questions.size(); index++) {
            if (index < easyEnd) {
                questions.get(index).setDifficulty(QuizQuestion.Difficulty.EASY);
            } else if (index < mediumEnd) {
                questions.get(index).setDifficulty(QuizQuestion.Difficulty.MEDIUM);
            } else {
                questions.get(index).setDifficulty(QuizQuestion.Difficulty.HARD);
            }
        }
    }

    private static void addMultipleChoiceQuestion(
            List<QuizQuestion> quizQuestions, String prompt,
            String choiceA, String choiceB, String choiceC, String choiceD,
            String correctAnswerLetter) {
        quizQuestions.add(new MultipleChoiceQuestion(
                prompt, new String[]{choiceA, choiceB, choiceC, choiceD}, correctAnswerLetter));
    }

    public static List<QuizQuestion> createCoreQuizQuestions() {
        List<QuizQuestion> quizQuestions = new ArrayList<>();

        quizQuestions.add(new MultipleChoiceQuestion(
                "A method that calculates and returns a value.",
                new String[]{"A) Void Method", "B) Value-returning method", "C) User-defined Method", "D) Equivalent Method"},
                "B"));
        quizQuestions.add(new MultipleChoiceQuestion(
                "A keyword used to make a class inherit from another.",
                new String[]{"A) super", "B) static", "C) override", "D) extends"},
                "D"));
        quizQuestions.add(new MultipleChoiceQuestion(
                "Which keyword hides implementation details and shows essential features?",
                new String[]{"A) abstraction", "B) inheritance", "C) overloading", "D) encapsulation"},
                "A"));
        quizQuestions.add(new ShortAnswerQuestion(
                "What does polymorphism mean?", "many forms"));
        quizQuestions.add(new ShortAnswerQuestion(
                "A parent-child relationship between classes.", "inheritance"));
        quizQuestions.add(new CodeOutputQuestion(
                "class Low { Low() { System.out.println(1); } }\nclass High extends Low { High() { System.out.println(2); } }\nLow obj = new High();",
                "12"));
        quizQuestions.add(new CodeCompletionQuestion(
                "Expected Outcome: Meow.\nclass Animal { void speak() {} }\nclass Cat _____ Animal { void speak() { System.out.println(\"Meow\"); } }",
                "extends"));
        quizQuestions.add(new DebuggingQuestion(
                "class Parent { Parent(String msg) { System.out.println(msg); } }\nclass Child extends Parent { Child() { System.out.println(\"Child code\"); } }",
                "super(msg);"));

        assignDifficulties(quizQuestions);
        return Collections.unmodifiableList(quizQuestions);
    }
}
