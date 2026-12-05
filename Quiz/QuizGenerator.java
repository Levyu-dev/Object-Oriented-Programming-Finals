package Quiz;

import java.util.*;

import Quiz.Questions.difficulty;
import Quiz.Questions.topic;

public class QuizGenerator {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        char select;

        System.out.println("[SELECT A QUIZ TOPIC]\n (a)Variables and Data Types\n (b)Operators\n (c)Conditional Statements\n (d)Loops\n (e)Methods\n (f)Arrays\n (g)Object-Oriented Programming (h)Exception Handling\n");
        System.out.println("Enter: ");
        select = Character.toLowerCase(input.next().charAt(0));

        topic selectedtopic = switch (select) {
            case 'a' -> topic.VARIABLES_DATA;
            case 'b' -> topic.OPERATORS;
            case 'c' -> topic.CONDITIONAL_STATEMENTS;
            case 'd' -> topic.LOOPS;
            case 'e' -> topic.METHODS;
            case 'f' -> topic.ARRAYS;
            case 'g' -> topic.OOP;
            case 'h' -> topic.EXCEPTION_HANDLING;
            default -> throw new IllegalArgumentException("User hasn't picked a quiz topic.");
        }

        System.out.println("[SELECT A QUIZ DIFFCULTY]\n (a)Easy (b)Medium (c)Hard");
        System.out.println("Enter: ");
        select = Character.toLowerCase(input.next().charAt(0));

        difficulty selectedifficulty = switch (select) {
            case 'a' -> difficulty.EASY;
            case 'b' -> difficulty.MEDIUM;
            case 'c' -> difficulty.HARD;
            default -> System.out.println("User hasn't picked a quiz difficulty.");
        }
        
        //An array list for the predetermined questions
        List<Questions> quizBank = new ArrayList<>();

        //Variables and Data Types (Easy Questions)
        quizBank.add(new MultipleChoiceQuestions("", args, "", difficulty.EASY, topic.VARIABLES_DATA, 1));
        quizBank.add(new MultipleChoiceQuestions("", args, "", difficulty.EASY, topic.VARIABLES_DATA, 1));
        quizBank.add(new MultipleChoiceQuestions("", args, "", difficulty.EASY, topic.VARIABLES_DATA, 1));
        quizBank.add(new MultipleChoiceQuestions("", args, "", difficulty.EASY, topic.VARIABLES_DATA, 1));
        quizBank.add(new MultipleChoiceQuestions("", args, "", difficulty.EASY, topic.VARIABLES_DATA, 1));

        quizBank.add(new IdentificationQuestions("Which data type is used to store true and false values?", "boolean", difficulty.EASY, topic.VARIABLES_DATA, 1));
        quizBank.add(new IdentificationQuestions("The 32-bit signed integer data type used as Java's default for whole numbers.", "int", difficulty.EASY, topic.VARIABLES_DATA, 1));
        quizBank.add(new IdentificationQuestions("The keyword used to declare a constant variable whose value cannot be changed once assigned.", "final", difficulty.EASY, topic.VARIABLES_DATA, 1));
        quizBank.add(new IdentificationQuestions("The default value assigned to any uninitialized object or String instance variable.", "null", difficulty.EASY, topic.VARIABLES_DATA, 1));
        quizBank.add(new IdentificationQuestions("The automatic conversion of a smaller primitive data type into a larger primitive dat type without data loss.", "Widening Casting", difficulty.EASY, topic.VARIABLES_DATA, 1));

        //Medium Questions
        quizBank.add(new MultipleChoiceQuestions("", args, "", difficulty.MEDIUM, topic.VARIABLES_DATA, 3));
        quizBank.add(new MultipleChoiceQuestions("", args, "", difficulty.MEDIUM, topic.VARIABLES_DATA, 3));
        quizBank.add(new MultipleChoiceQuestions("", args, "", difficulty.MEDIUM, topic.VARIABLES_DATA, 3));
        quizBank.add(new MultipleChoiceQuestions("", args, "", difficulty.MEDIUM, topic.VARIABLES_DATA, 3));
        quizBank.add(new MultipleChoiceQuestions("", args, "", difficulty.MEDIUM, topic.VARIABLES_DATA, 3));

        quizBank.add(new IdentificationQuestions("The keyword used to declare a class-level variable shared across all instances of a class.", "static", difficulty.MEDIUM, topic.VARIABLES_DATA, 3));
        quizBank.add(new IdentificationQuestions("The concept where a local variable inside a method shares the same name as an instance variable, hiding it within that scope.", "Variable Shadowing", difficulty.MEDIUM, topic.VARIABLES_DATA, 3));
        quizBank.add(new IdentificationQuestions("The runtime exception thrown when attempting to unbox a wrapper class reference that holds null.", "NullPointerException", difficulty.MEDIUM, topic.VARIABLES_DATA, 3));
        quizBank.add(new IdentificationQuestions("The region of memory where local primitive variables and object reference handles are stored.", "Stack Memory", difficulty.MEDIUM, topic.VARIABLES_DATA, 3));
        quizBank.add(new IdentificationQuestions("The automatic conversion of a primitive value into an object of its corresponding wrapper class.", "Autoboxing", difficulty.MEDIUM, topic.VARIABLES_DATA, 3));

        //Hard Questions
        quizBank.add(new MultipleChoiceQuestions("", args, "", difficulty.HARD, topic.VARIABLES_DATA, 5));
        quizBank.add(new MultipleChoiceQuestions("", args, "", difficulty.HARD, topic.VARIABLES_DATA, 5));
        quizBank.add(new MultipleChoiceQuestions("", args, "", difficulty.HARD, topic.VARIABLES_DATA, 5));
        quizBank.add(new MultipleChoiceQuestions("", args, "", difficulty.HARD, topic.VARIABLES_DATA, 5));
        quizBank.add(new MultipleChoiceQuestions("", args, "", difficulty.HARD, topic.VARIABLES_DATA, 5));

        quizBank.add(new IdentificationQuestions("The keyword that ensures a variable's value is always read from and written directly to main memory across multiple threads.", "volatile", difficulty.HARD, topic.VARIABLES_DATA, 5));
        quizBank.add(new IdentificationQuestions("The Java class found in java.math recommended for high-precision financial calculations instead of float or double.", "BigDecimal", difficulty.HARD, topic.VARIABLES_DATA, 5));
        quizBank.add(new IdentificationQuestions("The region of memory where all dynamically instantiated objects and arrays are allocated.", "Heap memory", difficulty.HARD, topic.VARIABLES_DATA, 5));
        quizBank.add(new IdentificationQuestions("The keyword used to prevent an instance variable from being serialized when an object is converted into a byte stream.", "transient", difficulty.HARD, topic.VARIABLES_DATA, 5));
        quizBank.add(new IdentificationQuestions("The binary encoding system used to represent negative signed integers in Java(byte, short, int, long).", "Two's complement", difficulty.HARD, topic.VARIABLES_DATA, 5));



        //Operators (Easy Questions)
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.OPERATORS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.OPERATORS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.OPERATORS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.OPERATORS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.OPERATORS, 1));

        quizBank.add(new IdentificationQuestions("The basic operator used to store a value ito a variable.", "Assignment operator", difficulty.EASY, topic.OPERATORS, 1));
        quizBank.add(new IdentificationQuestions("The arithmetic operator that returns the remainder of a division operation.", "Modulus", difficulty.EASY, topic.OPERATORS, 1));
        quizBank.add(new IdentificationQuestions("The unary operator that decreases a numeric variable's value by 1", "Decrement operator", difficulty.EASY, topic.OPERATORS, 1));
        quizBank.add(new IdentificationQuestions("The logical operator that reverses the boolean state of an expression.", "Logical NOT operator", difficulty.EASY, topic.OPERATORS, 1));
        quizBank.add(new IdentificationQuestions("The relatioal operator used to check if two primitive values are equal.", "Equality operator", difficulty.EASY, topic.OPERATORS, 1));

        //Medium Questions
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.MEDIUM, topic.OPERATORS, 3));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.MEDIUM, topic.OPERATORS, 3));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.MEDIUM, topic.OPERATORS, 3));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.MEDIUM, topic.OPERATORS, 3));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.MEDIUM, topic.OPERATORS, 3));

        quizBank.add(new IdentificationQuestions("Operators like +=, -=, *=, and /= that combine an arithmetic operation with an assignment and include an implicit cast.", "Compound Assignment Operators", difficulty.MEDIUM, topic.OPERATORS, 3));
        quizBank.add(new IdentificationQuestions("The behavior of && and || where the second operand is skipped if the overall result is already determined by the first operand.", "Short-circuit evaluation", difficulty.MEDIUM, topic.OPERATORS, 3));
        quizBank.add(new IdentificationQuestions("The unary bit-wise operator that inverts every bit of its integer operand (0 becomes 1 and 1 becomes 0).", "Bitwise complement operator", difficulty.MEDIUM, topic.OPERATORS, 3));
        quizBank.add(new IdentificationQuestions("The form of the increment operator(x++) that returns the variable's current value before incrementing it.", "Post-increment operator", difficulty.MEDIUM, topic.OPERATORS, 3));
        quizBank.add(new IdentificationQuestions("The bitwise operator that sets each result bit to 1 only if both corresnponding bits are 1", "Bitwise AND operator", difficulty.MEDIUM, topic.OPERATORS, 3));

        //Hard Questions
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.HARD, topic.OPERATORS, 5));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.HARD, topic.OPERATORS, 5));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.HARD, topic.OPERATORS, 5));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.HARD, topic.OPERATORS, 5));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.HARD, topic.OPERATORS, 5));

        quizBank.add(new IdentificationQuestions("The shift operator that shifts bits to the left, effectively multiplying an integer by powers of 2.", "Left shift operator", difficulty.HARD, topic.OPERATORS, 5));
        quizBank.add(new IdentificationQuestions("The rule set that determines the exact order in which operrators in a complex expressions are evaluated (i.e. * before +).", "Operator precedence", difficulty.HARD, topic.OPERATORS, 5));
        quizBank.add(new IdentificationQuestions("The rule that determines the evaluation direction when multiple operators share the exact same precedence level.", "Operator associativity", difficulty.HARD, topic.OPERATORS, 5));
        quizBank.add(new IdentificationQuestions("The runtime exception thrown when the integer division or modulus operator has 0 as its right-hand operand.", "ArithmeticException", difficulty.HARD, topic.OPERATORS, 5));
        quizBank.add(new IdentificationQuestions("The associativity direction of all assignment and unary operators.", "Right-to-left associativity", difficulty.HARD, topic.OPERATORS, 5));



        //Conditional Statement (Easy Questions)
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.CONDITIONAL_STATEMENTS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.CONDITIONAL_STATEMENTS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.CONDITIONAL_STATEMENTS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.CONDITIONAL_STATEMENTS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.CONDITIONAL_STATEMENTS, 1));

        quizBank.add(new IdentificationQuestions("The ladder-style conditional construct used to test muliple conditions sequentially from top to bottom.", "else if", difficulty.EASY, topic.CONDITIONAL_STATEMENTS, 1));
        quizBank.add(new IdentificationQuestions("The multi-way branching statement that selects one of many code blocks to execute based on the exact value of a single variable or expression.", "switch statement", difficulty.EASY, topic.CONDITIONAL_STATEMENTS, 1));
        quizBank.add(new IdentificationQuestions("The practice of placing one if or if-else statement completely inside another if or else block.", "Nested if statement", difficulty.EASY, topic.CONDITIONAL_STATEMENTS, 1));
        quizBank.add(new IdentificationQuestions("The optional label in a switch statement that runs when none of the specified case values match.", "default", difficulty.EASY, topic.CONDITIONAL_STATEMENTS, 1));
        quizBank.add(new IdentificationQuestions("The keyword used inside a switch block to define a specific value match to test against", "case", difficulty.EASY, topic.CONDITIONAL_STATEMENTS, 1));

        //Medium Questions
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.MEDIUM, topic.CONDITIONAL_STATEMENTS, 3));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.MEDIUM, topic.CONDITIONAL_STATEMENTS, 3));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.MEDIUM, topic.CONDITIONAL_STATEMENTS, 3));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.MEDIUM, topic.CONDITIONAL_STATEMENTS, 3));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.MEDIUM, topic.CONDITIONAL_STATEMENTS, 3));
        
        quizBank.add(new IdentificationQuestions("The behavior in a tradtional switch statement where execution continues into the next case block when a break statement is omitted.", "Fall-through", difficulty.MEDIUM, topic.CONDITIONAL_STATEMENTS, 3));
        quizBank.add(new IdentificationQuestions("The keyword that returns a value from switch expression block.", "yield", difficulty.MEDIUM, topic.CONDITIONAL_STATEMENTS, 3));
        quizBank.add(new IdentificationQuestions("The compilation error or logic ambiguity that occurs when an else clause is placed after two unbraced if statements, causing it to attach to the nearest if.", "Dangling else problem", difficulty.MEDIUM, topic.CONDITIONAL_STATEMENTS, 3));
        quizBank.add(new IdentificationQuestions("The code cleanup tecnhique of placing an if condition with return at the very start of a method to handle invalid inputs early and avoid deep nesting", "Guard clause", difficulty.MEDIUM, topic.CONDITIONAL_STATEMENTS, 3));
        quizBank.add(new IdentificationQuestions("The arrow syntax in switch expressions that automatically prevenets fall-through without needing break.", "Arrow label", difficulty.MEDIUM, topic.CONDITIONAL_STATEMENTS, 3));

        //Hard Questions
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.HARD, topic.CONDITIONAL_STATEMENTS, 5));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.HARD, topic.CONDITIONAL_STATEMENTS, 5));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.HARD, topic.CONDITIONAL_STATEMENTS, 5));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.HARD, topic.CONDITIONAL_STATEMENTS, 5));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.HARD, topic.CONDITIONAL_STATEMENTS, 5));

        quizBank.add(new IdentificationQuestions("The compiler requirement for switch expressions that every possible input value must be handled, usually via a default branch or complete enum/sealed cases.", "Exhaustiveness", difficulty.HARD, topic.CONDITIONAL_STATEMENTS, 5));
        quizBank.add(new IdentificationQuestions("The bug caused by accidentally placing a semicolon immediately after an if header, creating an empty statement body.", "Empty statement bug", difficulty.HARD, topic.CONDITIONAL_STATEMENTS, 5));
        quizBank.add(new IdentificationQuestions("The capability allowing a single case label in a switch to match multiple comma-separated constants.", "Multi-constant case label", difficulty.HARD, topic.CONDITIONAL_STATEMENTS, 5));
        quizBank.add(new IdentificationQuestions("The class modifier that restricts which subclasses can extend it, allowing the compiler to verify switch exhaustiveness without a default case.", "Sealed class", difficulty.HARD, topic.CONDITIONAL_STATEMENTS, 5));
        quizBank.add(new IdentificationQuestions("The underlying JVM bytecode instructions that make dense switch statements faster than long if-else-if chains.", "Jump tables", difficulty.HARD, topic.CONDITIONAL_STATEMENTS, 5));


        //Loops (Easy Questions)
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.LOOPS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.LOOPS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.LOOPS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.LOOPS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.LOOPS, 1));

        quizBank.add(new IdentificationQuestions("The exit-controlled loop that always executes its body at least once before checking its boolean condition.", "do-while loop", difficulty.EASY, topic.LOOPS, 1));
        quizBank.add(new IdentificationQuestions("The keyword used inside a loop to skip the remaining statements in the current iteration and jump straight to the next iteration.", "continue", difficulty.EASY, topic.LOOPS, 1));
        quizBank.add(new IdentificationQuestions("The single pass or execution cycle of a loop's body.", "Iteration", difficulty.EASY, topic.LOOPS, 1));
        quizBank.add(new IdentificationQuestions("The variable declared in a for loop header that tracks the current iteration count.", "Loop control variable", difficulty.EASY, topic.LOOPS, 1));
        quizBank.add(new IdentificationQuestions("The loop construct best suited when the exact number fo iterations is known beforehand, consisting of an initialization, condition, and update header.", "for loop", difficulty.EASY, topic.LOOPS, 1));

        quizBank.add(new CodeOutputQuestions(null, null, difficulty.EASY, topic.LOOPS, 3));
        quizBank.add(new CodeOutputQuestions(null, null, difficulty.EASY, topic.LOOPS, 3));
        quizBank.add(new CodeOutputQuestions(null, null, difficulty.EASY, topic.LOOPS, 3));

        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.EASY, topic.LOOPS, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.EASY, topic.LOOPS, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.EASY, topic.LOOPS, 3));

        quizBank.add(new DebuggingQuestions(null, null, difficulty.EASY, topic.LOOPS, 3));
        quizBank.add(new DebuggingQuestions(null, null, difficulty.EASY, topic.LOOPS, 3));
        quizBank.add(new DebuggingQuestions(null, null, difficulty.EASY, topic.LOOPS, 3));

        //Medium Questions
        quizBank.add(new CodeOutputQuestions(null, null, difficulty.MEDIUM, topic.LOOPS, 3));
        quizBank.add(new CodeOutputQuestions(null, null, difficulty.MEDIUM, topic.LOOPS, 3));
        quizBank.add(new CodeOutputQuestions(null, null, difficulty.MEDIUM, topic.LOOPS, 3));

        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.MEDIUM, topic.LOOPS, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.MEDIUM, topic.LOOPS, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.MEDIUM, topic.LOOPS, 3));

        quizBank.add(new DebuggingQuestions(null, null, difficulty.MEDIUM, topic.LOOPS, 3));
        quizBank.add(new DebuggingQuestions(null, null, difficulty.MEDIUM, topic.LOOPS, 3));
        quizBank.add(new DebuggingQuestions(null, null, difficulty.MEDIUM, topic.LOOPS, 3));

        //Hard Questions
        quizBank.add(new CodeOutputQuestions(null, null, difficulty.HARD, topic.LOOPS, 5));
        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.HARD, topic.LOOPS, 5));
        quizBank.add(new DebuggingQuestions(null, null, difficulty.HARD, topic.LOOPS, 5));



        //Methods (Easy Questions)
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.METHODS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.METHODS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.METHODS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.METHODS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.METHODS, 1));

        quizBank.add(new IdentificationQuestions("The keyword used inside a method body to exit the method and send a value back to the caller.", "return", difficulty.EASY, topic.METHODS, 1));
        quizBank.add(new IdentificationQuestions("The keyword used as a method's return type when the method does not return any value.", "void", difficulty.EASY, topic.METHODS, 1));
        quizBank.add(new IdentificationQuestions("The entry-point method signature where every standalone application begins execution.", "main method", difficulty.EASY, topic.METHODS, 1));
        quizBank.add(new IdentificationQuestions("The keyword used in a method declaration to allow calling the method directly on the class name without creating an object instance first", "static", difficulty.EASY, topic.METHODS, 1));
        quizBank.add(new IdentificationQuestions("A method that belongs to an object instance and requires creating an object with new before it can be invoked.", "instance method", difficulty.EASY, topic.METHODS, 1));

        quizBank.add(new CodeOutputQuestions(null, null, difficulty.EASY, topic.METHODS, 3));
        quizBank.add(new CodeOutputQuestions(null, null, difficulty.EASY, topic.METHODS, 3));
        quizBank.add(new CodeOutputQuestions(null, null, difficulty.EASY, topic.METHODS, 3));

        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.EASY, topic.METHODS, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.EASY, topic.METHODS, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.EASY, topic.METHODS, 3));

        quizBank.add(new DebuggingQuestions(null, null, difficulty.EASY, topic.METHODS, 3));
        quizBank.add(new DebuggingQuestions(null, null, difficulty.EASY, topic.METHODS, 3));
        quizBank.add(new DebuggingQuestions(null, null, difficulty.EASY, topic.METHODS, 3));

        //Medium Questions
        quizBank.add(new CodeOutputQuestions(null, null, difficulty.MEDIUM, topic.METHODS, 3));
        quizBank.add(new CodeOutputQuestions(null, null, difficulty.MEDIUM, topic.METHODS, 3));
        quizBank.add(new CodeOutputQuestions(null, null, difficulty.MEDIUM, topic.METHODS, 3));

        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.MEDIUM, topic.METHODS, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.MEDIUM, topic.METHODS, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.MEDIUM, topic.METHODS, 3));

        quizBank.add(new DebuggingQuestions(null, null, difficulty.MEDIUM, topic.METHODS, 3));
        quizBank.add(new DebuggingQuestions(null, null, difficulty.MEDIUM, topic.METHODS, 3));
        quizBank.add(new DebuggingQuestions(null, null, difficulty.MEDIUM, topic.METHODS, 3));

        //Hard Questions
        quizBank.add(new CodeOutputQuestions(null, null, difficulty.HARD, topic.METHODS, 5));
        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.HARD, topic.METHODS, 5));
        quizBank.add(new DebuggingQuestions(null, null, difficulty.HARD, topic.METHODS, 5));



        //Arrays (Easy Questions)
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.ARRAYS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.ARRAYS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.ARRAYS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.ARRAYS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.ARRAYS, 1));

        quizBank.add(new IdentificationQuestions("The keyword used to dynamically allocate memory for a array of a specified size.", "new", difficulty.EASY, topic.ARRAYS, 1));
        quizBank.add(new IdentificationQuestions("The pair of punctuation symbols used to declare an array type and access its elements.", "Square brackets", difficulty.EASY, topic.ARRAYS, 1));
        quizBank.add(new IdentificationQuestions("The integer position used access a specific element inside an array starting at 0.", "Index", difficulty.EASY, topic.ARRAYS, 1));
        quizBank.add(new IdentificationQuestions("The shorthand syntax using curly braces that declares, allocates, and populates an array in a sinle statement.", "Array initializer", difficulty.EASY, topic.ARRAYS, 1));
        quizBank.add(new IdentificationQuestions("The built-in final field used to find the total number of elements an array can hold.", "length", difficulty.EASY, topic.ARRAYS, 1));

        quizBank.add(new CodeOutputQuestions(null, null, difficulty.EASY, topic.ARRAYS, 3));
        quizBank.add(new CodeOutputQuestions(null, null, difficulty.EASY, topic.ARRAYS, 3));
        quizBank.add(new CodeOutputQuestions(null, null, difficulty.EASY, topic.ARRAYS, 3));

        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.EASY, topic.ARRAYS, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.EASY, topic.ARRAYS, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.EASY, topic.ARRAYS, 3));

        quizBank.add(new DebuggingQuestions(null, null, difficulty.EASY, topic.ARRAYS, 3));
        quizBank.add(new DebuggingQuestions(null, null, difficulty.EASY, topic.ARRAYS, 3));
        quizBank.add(new DebuggingQuestions(null, null, difficulty.EASY, topic.ARRAYS, 3));

        //Medium Questions
        quizBank.add(new CodeOutputQuestions(null, null, difficulty.MEDIUM, topic.ARRAYS, 3));
        quizBank.add(new CodeOutputQuestions(null, null, difficulty.MEDIUM, topic.ARRAYS, 3));
        quizBank.add(new CodeOutputQuestions(null, null, difficulty.MEDIUM, topic.ARRAYS, 3));

        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.MEDIUM, topic.ARRAYS, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.MEDIUM, topic.ARRAYS, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.MEDIUM, topic.ARRAYS, 3));

        quizBank.add(new DebuggingQuestions(null, null, difficulty.MEDIUM, topic.ARRAYS, 3));
        quizBank.add(new DebuggingQuestions(null, null, difficulty.MEDIUM, topic.ARRAYS, 3));
        quizBank.add(new DebuggingQuestions(null, null, difficulty.MEDIUM, topic.ARRAYS, 3));

        //Hard Questions
        quizBank.add(new CodeOutputQuestions(null, null, difficulty.HARD, topic.ARRAYS, 5));
        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.HARD, topic.ARRAYS, 5));
        quizBank.add(new DebuggingQuestions(null, null, difficulty.HARD, topic.ARRAYS, 5));

        //OOP(Easy Questions)
        quizBank.add(new MultipleChoiceQuestions("A method that calculates and returns a value.", new String[] {"A) Void Method", "B) Value-returning method", "C) User-defined Method", "D) Equivalent Method"} , "B", difficulty.EASY, topic.OOP, 1));
        quizBank.add(new MultipleChoiceQuestions("A keyword used to make a class inherit from another.", new String[] {"A) super", "B) static", "C) override", "D) extends"}, "D", difficulty.EASY, topic.OOP, 1));
        quizBank.add(new MultipleChoiceQuestions("This keyword is used so that variables are only visible to the class, its subclasses, and its package.", new String[] {"A) public", "B) final", "C) protected", "D) private"}, "C", difficulty.EASY, topic.OOP, 1));
        quizBank.add(new MultipleChoiceQuestions("How do you connect the child to is parent when making an UML diagram?", new String[] {"A) Dashed line with a hollow triangle arrow", "B) Solid line with a hollow triangle arrow", "C) Solid line with a bold triangle arrow", "D) Dashed line with a bold triangle arrow"}, "B", difficulty.EASY, topic.OOP, 1));
        quizBank.add(new MultipleChoiceQuestions("What does the final method do?", new String[] {"A) It cannot be overriden", "B) It cannot be inherited", "C) Hides the parent method", "D) Hides the object"}, "A", difficulty.EASY, topic.OOP, 1));

        quizBank.add(new IdentificationQuestions("A method override that resolves at runtime", "dynamic method dispatch", difficulty.EASY, topic.OOP, 1));
        quizBank.add(new IdentificationQuestions("What does Polymorphism mean?", "many forms", difficulty.EASY, topic.OOP, 1));
        quizBank.add(new IdentificationQuestions("A concept that establishes a Parent-child relationship", "Inheritance", difficulty.EASY, topic.OOP, 1));
        quizBank.add(new IdentificationQuestions("A method that resolves at compile-time.", "Overloading", difficulty.EASY, topic.OOP, 1));
        quizBank.add(new IdentificationQuestions("The process of hiding unecessary implementation details and showing only the essential features or functionalities of an object.", "Abstraction", difficulty.EASY, topic.OOP, 1));

        quizBank.add(new CodeOutputQuestions("class Low { Low() { System.out.println(1); }}\n class High extends Low { High() { System.out.println(2); } }\n Low obj = new High();", "12", difficulty.EASY, topic.OOP, 1)); //Inheritance
        quizBank.add(new CodeOutputQuestions("class Parent { String name =  P;\n void show() { System.out.println(Parent); } class Child extends Parent { String name = C;\n void show() { System.out.println(\"Child\"); } }\n Parent p = new Child();\n System.out.println(\"p.name\");\n p.show();", "PChild", difficulty.EASY, topic.OOP, 1)); //Polymorphism
        quizBank.add(new CodeOutputQuestions("abstract class CoffeeMachine {\n final void makeCoffee() {\n System.out.println(\"Boil \");\n brew(); }\n abstract void brew(); }\n class Espresso extends CoffeeMachine {\n void brew() { System.out.println(\"Pressurize \"); } }\n class DripCoffee extends CoffeeMachine {\n void brew() { System.out.println(Filter ); } }\n CoffeeMachine m = new Espresso;\n m.makeCoffee();", "Boil Pressurize", difficulty.EASY, topic.OOP, 1)); //Abstraction

        quizBank.add(new CodeCompletionQuestions("Expected Outcome: Start Run.\n class Vehicle {\n void start() { System.out.println(\"Start\"); }\n }\n class Car ____ Vehicle {\n void drive() {\n _____();\n System.out.println(\"Run\");\n}\n }", "extends, super.start", difficulty.EASY, topic.OOP, 1)); //Inheritance
        quizBank.add(new CodeCompletionQuestions("Expected Outcome: Meow.\n class Animal {\n void speak() { System.out.println(\"Sound\"); }\n}\n class Cat extends Animal {\n void speak() { System.out.println(\"Meow\"); }\n}\n _____ pet = new ____();\n pet.speak();", "Animal, Cat", difficulty.EASY, topic.OOP, 1)); //Polymorphism
        quizBank.add(new CodeCompletionQuestions("Expected Outcome: Draw Circle\n _____ class Shape{\n _____ void draw();\n}\n class Circle extends Shape{\n void draw() { System.out.println(\"Draw Circle\"); }\n}", "abstract, abstract", difficulty.EASY, topic.OOP, 1)); //Abstraction
        
        quizBank.add(new DebuggingQuestions("class Parent {\n Parent(String msg) { System.out.println(\"msg\"); }\n}\n class Child extends Parent {\n Child() {\n System.out.println(\"Child code\")\n}\n}", "super(msg);", difficulty.EASY, topic.OOP, 1)); //Inheritance
        quizBank.add(new DebuggingQuestions("class Employee {\n void work() { System.out.println(\"Working\"); }\n}\n class Developer extends Employee {\n code() {\n System.out.println(\"Coding\")\n}\n}\n Employee e = new Developer();\n e.code();", "((Developer)e).code();", difficulty.EASY, topic.OOP, 1)); //Polymorphism
        quizBank.add(new DebuggingQuestions("abstract class Device {\n private abstract void boot();\n }\n class Laptop extends Device {\n void boot()\n }", "protected abstract void boot();", difficulty.EASY, topic.OOP, 1)); //Abstraction
        
        //Medium Questions
        quizBank.add(new CodeOutputQuestions(null, null, difficulty.MEDIUM, topic.OOP, 3));
        quizBank.add(new CodeOutputQuestions(null, null, difficulty.MEDIUM, topic.OOP, 3));
        quizBank.add(new CodeOutputQuestions(null, null, difficulty.MEDIUM, topic.OOP, 3));

        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.MEDIUM, topic.OOP, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.MEDIUM, topic.OOP, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.MEDIUM, topic.OOP, 3));

        quizBank.add(new DebuggingQuestions(null, null, difficulty.MEDIUM, topic.OOP, 3));
        quizBank.add(new DebuggingQuestions(null, null, difficulty.MEDIUM, topic.OOP, 3));
        quizBank.add(new DebuggingQuestions(null, null, difficulty.MEDIUM, topic.OOP, 3));

        //Hard Questions
        quizBank.add(new CodeOutputQuestions(null, null, difficulty.HARD, topic.OOP, 5));
        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.HARD, topic.OOP, 5));
        quizBank.add(new DebuggingQuestions(null, null, difficulty.HARD, topic.OOP, 5));

        //Exception Handling (Easy Questions)
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.EXCEPTION_HANDLING, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.EXCEPTION_HANDLING, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.EXCEPTION_HANDLING, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.EXCEPTION_HANDLING, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, difficulty.EASY, topic.EXCEPTION_HANDLING, 1));

        quizBank.add(new IdentificationQuestions("The block of code that always executes after a try block completes, regardless of whether an exception was thrown or caught.", "finally", difficulty.EASY, topic.EXCEPTION_HANDLING, 1));
        quizBank.add(new IdentificationQuestions("The block of code used to enclose statements that might throw an exception during execution.", "try", difficulty.EASY, topic.EXCEPTION_HANDLING, 1));
        quizBank.add(new IdentificationQuestions("The block of code immediately following try block that handles a specific type of thrown exception.", "catch", difficulty.EASY, topic.EXCEPTION_HANDLING, 1));
        quizBank.add(new IdentificationQuestions("The Throwable method commonly called inside a catch block to print the exception type, message, and sequence of active method calls to the console.", "printStackTrace()", difficulty.EASY, topic.EXCEPTION_HANDLING, 1));
        quizBank.add(new IdentificationQuestions("The keyword used inside a method body to explicitly create and launch a single exception object.", "throw", difficulty.EASY, topic.EXCEPTION_HANDLING, 1));

        quizBank.add(new CodeOutputQuestions(null, null, difficulty.EASY, topic.EXCEPTION_HANDLING, 3));
        quizBank.add(new CodeOutputQuestions(null, null, difficulty.EASY, topic.EXCEPTION_HANDLING, 3));
        quizBank.add(new CodeOutputQuestions(null, null, difficulty.EASY, topic.EXCEPTION_HANDLING, 3));

        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.EASY, topic.EXCEPTION_HANDLING, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.EASY, topic.EXCEPTION_HANDLING, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.EASY, topic.EXCEPTION_HANDLING, 3));

        quizBank.add(new DebuggingQuestions(null, null, difficulty.EASY, topic.EXCEPTION_HANDLING, 3));
        quizBank.add(new DebuggingQuestions(null, null, difficulty.EASY, topic.EXCEPTION_HANDLING, 3));
        quizBank.add(new DebuggingQuestions(null, null, difficulty.EASY, topic.EXCEPTION_HANDLING, 3));

        //Medium Questions
        quizBank.add(new CodeOutputQuestions(null, null, difficulty.MEDIUM, topic.EXCEPTION_HANDLING, 3));
        quizBank.add(new CodeOutputQuestions(null, null, difficulty.MEDIUM, topic.EXCEPTION_HANDLING, 3));
        quizBank.add(new CodeOutputQuestions(null, null, difficulty.MEDIUM, topic.EXCEPTION_HANDLING, 3));

        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.MEDIUM, topic.EXCEPTION_HANDLING, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.MEDIUM, topic.EXCEPTION_HANDLING, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.MEDIUM, topic.EXCEPTION_HANDLING, 3));

        quizBank.add(new DebuggingQuestions(null, null, difficulty.MEDIUM, topic.EXCEPTION_HANDLING, 3));
        quizBank.add(new DebuggingQuestions(null, null, difficulty.MEDIUM, topic.EXCEPTION_HANDLING, 3));
        quizBank.add(new DebuggingQuestions(null, null, difficulty.MEDIUM, topic.EXCEPTION_HANDLING, 3));

        //Hard Questions
        quizBank.add(new CodeOutputQuestions(null, null, difficulty.HARD, topic.EXCEPTION_HANDLING, 5));
        quizBank.add(new CodeCompletionQuestions(null, null, difficulty.HARD, topic.EXCEPTION_HANDLING, 5));
        quizBank.add(new DebuggingQuestions(null, null, difficulty.HARD, topic.EXCEPTION_HANDLING, 5));

        //To count the total score of the user when the quiz is over
        int score = 0;
        for(Questions q: quizBank) {
            if (q.askQuestions(input)) {
                totalscore+=q.getPoints;
            }
        }

        System.out.println("Quiz Over!");
        System.out.println("Your Final Score: " + totalscore + "/" + quizBank.size());
    }
}