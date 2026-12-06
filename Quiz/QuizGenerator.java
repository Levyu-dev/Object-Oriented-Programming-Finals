package Quiz;

import java.util.*;

import Quiz.Questions.Difficulty;
import Quiz.Questions.Topic;

public class QuizGenerator {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        char select;

        System.out.println("[SELECT A QUIZ TOPIC]\n (a)Variables and Data Types\n (b)Operators\n (c)Conditional Statements\n (d)Loops\n (e)Methods\n (f)Arrays\n (g)Object-Oriented Programming (h)Exception Handling\n");
        System.out.println("Enter: ");
        select = Character.toLowerCase(input.next().charAt(0));

        Topic selectedtopic = switch (select) {
            case 'a' -> Topic.VARIABLES_DATA;
            case 'b' -> Topic.OPERATORS;
            case 'c' -> Topic.CONDITIONAL_STATEMENTS;
            case 'd' -> Topic.LOOPS;
            case 'e' -> Topic.METHODS;
            case 'f' -> Topic.ARRAYS;
            case 'g' -> Topic.OOP;
            case 'h' -> Topic.EXCEPTION_HANDLING;
            default -> throw new IllegalArgumentException("User input invalid.");
        };

        System.out.println("[SELECT A QUIZ DIFFCULTY]\n (a)Easy (b)Medium (c)Hard");
        System.out.println("Enter: ");
        select = Character.toLowerCase(input.next().charAt(0));

        Difficulty selectedifficulty = switch (select) {
            case 'a' -> Difficulty.EASY;
            case 'b' -> Difficulty.MEDIUM;
            case 'c' -> Difficulty.HARD;
            default -> throw new IllegalArgumentException("User input invalid.");
        };
        
        //An array list for the predetermined questions
        List<Questions> quizBank = new ArrayList<>();

        //Question filter
        List<Questions> filterQuestions = new ArrayList<>(
            quizBank.stream()
                .filter(q -> q.getTopic() == selectedtopic && q.getDifficulty() == selectedifficulty)
                .toList()
        );

        if (filterQuestions.isEmpty()) {
            System.out.println("No questions found for the selected topic and difficulty.");
        } else {
            System.out.println("Loading " + filterQuestions.size() + " questions.");
        }

        //Variables and Data Types (Easy Questions)
        quizBank.add(new MultipleChoiceQuestions("Which of the following variable names are illegal beause it is a reserved word?", new String[] {"A) value", "B) number", "C) class", "D) total"}, "C", Difficulty.EASY, Topic.VARIABLES_DATA, 1));
        quizBank.add(new MultipleChoiceQuestions("Which of the following literals is a valid boolean value?", new String[] {"A) 1", "B) \"true\"", "C) True", "D) false"}, "D", Difficulty.EASY, Topic.VARIABLES_DATA, 1));
        quizBank.add(new MultipleChoiceQuestions("What happens when you assign an int variable to a double variable (double d = 10)?", new String[] {"A) Compilation error", "B) d becomes 10.0 automatically", "C) Runtime exception", "D) d becomes 10 as an integer"}, "B", Difficulty.EASY, Topic.VARIABLES_DATA, 1));
        quizBank.add(new MultipleChoiceQuestions("If you need to store the population of the entire world, which primitive type should you choose?", new String[] {"A) int", "B) short", "C) long", "D) byte"}, "C", Difficulty.EASY, Topic.VARIABLES_DATA, 1));
        quizBank.add(new MultipleChoiceQuestions("How many bits of memory does a long primitive variable occupy?", new String[] {"A) 64 bits", "B) 16 bits", "C) 32 bits", "D) 128 bits"}, "A", Difficulty.EASY, Topic.VARIABLES_DATA, 1));

        quizBank.add(new IdentificationQuestions("Which data type is used to store true and false values?", "boolean", Difficulty.EASY, Topic.VARIABLES_DATA, 1));
        quizBank.add(new IdentificationQuestions("The 32-bit signed integer data type used as Java's default for whole numbers.", "int", Difficulty.EASY, Topic.VARIABLES_DATA, 1));
        quizBank.add(new IdentificationQuestions("The keyword used to declare a constant variable whose value cannot be changed once assigned.", "final", Difficulty.EASY, Topic.VARIABLES_DATA, 1));
        quizBank.add(new IdentificationQuestions("The default value assigned to any uninitialized object or String instance variable.", "null", Difficulty.EASY, Topic.VARIABLES_DATA, 1));
        quizBank.add(new IdentificationQuestions("The automatic conversion of a smaller primitive data type into a larger primitive dat type without data loss.", "Widening Casting", Difficulty.EASY, Topic.VARIABLES_DATA, 1));

        //Medium Questions
        quizBank.add(new MultipleChoiceQuestions("What is the output of System.out.println(Double.NaN == Double.NaN)?", new String[] {"A) true", "B) false", "C) Compilation Error", "D) ArithmeticException"}, "D", Difficulty.MEDIUM, Topic.VARIABLES_DATA, 3));
        quizBank.add(new MultipleChoiceQuestions("Which of the following is the valid binary literal representation for the decimal number 5?", new String[] {"A) 0x101", "B) b101", "C) 0101", "D) 0b101"}, "D", Difficulty.MEDIUM, Topic.VARIABLES_DATA, 3));
        quizBank.add(new MultipleChoiceQuestions("What is the result of 0.0 / 0.0?", new String[] {"A) NaN", "B) 0.0", "C) ArithmeticException", "D) Infinity"}, "A", Difficulty.MEDIUM, Topic.VARIABLES_DATA, 3));
        quizBank.add(new MultipleChoiceQuestions("What does double.POSITIVE_INFINITY result?", new String[] {"A) 10 / 0", "B) 10.0 / 0.0", "C) Integer.MAX_VALUE + 1", "D) Math.sqrt(-1)"}, "B", Difficulty.MEDIUM, Topic.VARIABLES_DATA, 3));
        quizBank.add(new MultipleChoiceQuestions("Which of the following underscore placements in a numeric literal causes a compilation error?", new String[] {"A) int x = 1_000_000;", "B) double d = 3.14_15;", "C) double d = 3_14;", "D) long l = 99_99L;"}, "C", Difficulty.MEDIUM, Topic.VARIABLES_DATA, 3));

        quizBank.add(new IdentificationQuestions("The keyword used to declare a class-level variable shared across all instances of a class.", "static", Difficulty.MEDIUM, Topic.VARIABLES_DATA, 3));
        quizBank.add(new IdentificationQuestions("The concept where a local variable inside a method shares the same name as an instance variable, hiding it within that scope.", "Variable Shadowing", Difficulty.MEDIUM, Topic.VARIABLES_DATA, 3));
        quizBank.add(new IdentificationQuestions("The runtime exception thrown when attempting to unbox a wrapper class reference that holds null.", "NullPointerException", Difficulty.MEDIUM, Topic.VARIABLES_DATA, 3));
        quizBank.add(new IdentificationQuestions("The region of memory where local primitive variables and object reference handles are stored.", "Stack Memory", Difficulty.MEDIUM, Topic.VARIABLES_DATA, 3));
        quizBank.add(new IdentificationQuestions("The automatic conversion of a primitive value into an object of its corresponding wrapper class.", "Autoboxing", Difficulty.MEDIUM, Topic.VARIABLES_DATA, 3));

        //Hard Questions
        quizBank.add(new MultipleChoiceQuestions("Which of the following expressions compiles without an explicit cast?", new String[] {"A) short s = 10; char c = s;", "B) char c = 65; short s = c;", "C) final int x = 10; byte b = x", "D) int x = 10; byte b = x;"}, "C", Difficulty.HARD, Topic.VARIABLES_DATA, 5));
        quizBank.add(new MultipleChoiceQuestions("What happens if you pass an uninitialized boolean array (boolean[] flags = new boolean[3];) and read flags [1]?", new String[] {"A) Compilation error: array elements not initialized", "B) ArrayIndexOutOfBoundsException", "C) Prints false", "D) Prints null"}, "C", Difficulty.HARD, Topic.VARIABLES_DATA, 5));
        quizBank.add(new MultipleChoiceQuestions("What does Math.addExact(Inteegr.MAX_VALUE, 1) do at runtime?", new String[] {"A) Throws an ArithmeticException due to integer overflow", "B) Returns Integer.MAX_VALUE", "C) Automatically prommotes return type to long", "D) Silently wraps around to Integer.MIN_VALUE"}, "A", Difficulty.HARD, Topic.VARIABLES_DATA, 5));
        quizBank.add(new MultipleChoiceQuestions("What happens when a static final constant primitive field is referenced in another class?", new String[] {"A) The JVM loads the declaring class every time at runtime to look up MAX", "B) It throws IllegalArgumentException unless a getter is used", "C) It is stored on the stack of the calling method", "D) The Java compiler inlines the literal value 100 directly into the calling class's bytecode at compile time"}, "D", Difficulty.HARD, Topic.VARIABLES_DATA, 5));
        quizBank.add(new MultipleChoiceQuestions("Which of the following is true regarding String literals vs new String(\"abc\" in memory)", new String[] {"A) Both are stored exclusively on the Call Stack", "B) String literals are interned in the String Constant Pool on the Heap, whereas new String(\"abc\") creates an additional distincts Heap object.", "C) Both point to the exact same memory reference when compared with ==", "D) new String(\"abc\") is stored in the Method Area"}, "B", Difficulty.HARD, Topic.VARIABLES_DATA, 5));

        quizBank.add(new IdentificationQuestions("The keyword that ensures a variable's value is always read from and written directly to main memory across multiple threads.", "volatile", Difficulty.HARD, Topic.VARIABLES_DATA, 5));
        quizBank.add(new IdentificationQuestions("The Java class found in java.math recommended for high-precision financial calculations instead of float or double.", "BigDecimal", Difficulty.HARD, Topic.VARIABLES_DATA, 5));
        quizBank.add(new IdentificationQuestions("The region of memory where all dynamically instantiated objects and arrays are allocated.", "Heap memory", Difficulty.HARD, Topic.VARIABLES_DATA, 5));
        quizBank.add(new IdentificationQuestions("The keyword used to prevent an instance variable from being serialized when an object is converted into a byte stream.", "transient", Difficulty.HARD, Topic.VARIABLES_DATA, 5));
        quizBank.add(new IdentificationQuestions("The binary encoding system used to represent negative signed integers in Java(byte, short, int, long).", "Two's complement", Difficulty.HARD, Topic.VARIABLES_DATA, 5));



        //Operators (Easy Questions)
        quizBank.add(new MultipleChoiceQuestions("Which expression properly checks whether an integer variable age is between 18 nd 65 (inclusive)?", new String[] {"A) 18 <= age <= 65", "B) age >= 18 && age <= 65", "C) age >= 18 || age <= 65", "D) age > 18 & age < 65"}, "B", Difficulty.EASY, Topic.OPERATORS, 1));
        quizBank.add(new MultipleChoiceQuestions("Which expression properly checks whether an integer n is an even number?", new String[] {"A) n / 2 == 0", "B) n % 2 == 0", "C) n * 2 == 0", "D) n ^ 2 == 0"}, "B", Difficulty.EASY, Topic.OPERATORS, 1));
        quizBank.add(new MultipleChoiceQuestions("Which of the following is NOT a valid operator?", new String[] {"A) >=", "B) <=", "C) <>", "D) !="}, "C", Difficulty.EASY, Topic.OPERATORS, 1));
        quizBank.add(new MultipleChoiceQuestions("Which arithmetic operator has the highest precedence?", new String[] {"A) Addition", "B) Subtraction", "C) Assignment", "D) Multiplication"}, "D", Difficulty.EASY, Topic.OPERATORS, 1));
        quizBank.add(new MultipleChoiceQuestions("What happens when you divide an integer by zero using the / operator?", new String[] {"A) It throws an ArithmeticException at runtime", "B) It returns infinity", "C) It returns 0", "D) It causes a compilation error"}, "A", Difficulty.EASY, Topic.OPERATORS, 1));

        quizBank.add(new IdentificationQuestions("The basic operator used to store a value ito a variable.", "Assignment operator", Difficulty.EASY, Topic.OPERATORS, 1));
        quizBank.add(new IdentificationQuestions("The arithmetic operator that returns the remainder of a division operation.", "Modulus", Difficulty.EASY, Topic.OPERATORS, 1));
        quizBank.add(new IdentificationQuestions("The unary operator that decreases a numeric variable's value by 1", "Decrement operator", Difficulty.EASY, Topic.OPERATORS, 1));
        quizBank.add(new IdentificationQuestions("The logical operator that reverses the boolean state of an expression.", "Logical NOT operator", Difficulty.EASY, Topic.OPERATORS, 1));
        quizBank.add(new IdentificationQuestions("The relatioal operator used to check if two primitive values are equal.", "Equality operator", Difficulty.EASY, Topic.OPERATORS, 1));

        //Medium Questions
        quizBank.add(new MultipleChoiceQuestions("Why does int x = ++5; fail to compile?", new String[] {"A) 5 is too small to increment", "B) Pre-increment cannot be used in variable declarations", "C) Unary ++ and -- operators require a variable, not a constant literal", "D) It requires a long data type"}, "C", Difficulty.MEDIUM, Topic.OPERATORS, 3));
        quizBank.add(new MultipleChoiceQuestions("What does null instance of String evaluate to?", new String[] {"A) true", "B) false", "C) Throws NullPointerException", "D) Compilation error"}, "B", Difficulty.MEDIUM, Topic.OPERATORS, 3));
        quizBank.add(new MultipleChoiceQuestions("Which group of operators shares exact same precedence level and evaluates left-to-right?", new String[] {"A) *, / and %", "B) +, -, and %", "C) &&, ||, and !", "D) =, ==, and !="}, "A", Difficulty.MEDIUM, Topic.OPERATORS, 3));
        quizBank.add(new MultipleChoiceQuestions("Which of the following is true about bitwise operators(&, |, ^, ~)?", new String[] {"A) They can only be used on boolean variables", "B) They work on float and double values", "C) They always perform short-circuit evaluation", "D) They can be applied to integer types, and &, |, ^ also work on boolean"}, "D", Difficulty.MEDIUM, Topic.OPERATORS, 3));
        quizBank.add(new MultipleChoiceQuestions("Which operator has higher precedence between logical AND(&&) and logical OR(||)?", new String[] {"A) They have the exact same precedence", "B) || has higher precedence than &&", "C) Neither has precedence; parenthesis are mandatory", "D) && has higher precedence than ||"}, "D", Difficulty.MEDIUM, Topic.OPERATORS, 3));

        quizBank.add(new IdentificationQuestions("Operators like +=, -=, *=, and /= that combine an arithmetic operation with an assignment and include an implicit cast.", "Compound Assignment Operators", Difficulty.MEDIUM, Topic.OPERATORS, 3));
        quizBank.add(new IdentificationQuestions("The behavior of && and || where the second operand is skipped if the overall result is already determined by the first operand.", "Short-circuit evaluation", Difficulty.MEDIUM, Topic.OPERATORS, 3));
        quizBank.add(new IdentificationQuestions("The unary bit-wise operator that inverts every bit of its integer operand (0 becomes 1 and 1 becomes 0).", "Bitwise complement operator", Difficulty.MEDIUM, Topic.OPERATORS, 3));
        quizBank.add(new IdentificationQuestions("The form of the increment operator(x++) that returns the variable's current value before incrementing it.", "Post-increment operator", Difficulty.MEDIUM, Topic.OPERATORS, 3));
        quizBank.add(new IdentificationQuestions("The bitwise operator that sets each result bit to 1 only if both corresnponding bits are 1", "Bitwise AND operator", Difficulty.MEDIUM, Topic.OPERATORS, 3));

        //Hard Questions
        quizBank.add(new MultipleChoiceQuestions("In two's complement arithmetic, what mathematical identity is always equivalent to the bitwise complement expression ~n for any integer n?", new String[] {"A) -n", "B) -(n + 1)", "C) n - 1", "D) -(n - 1)"}, "B", Difficulty.HARD, Topic.OPERATORS, 5));
        quizBank.add(new MultipleChoiceQuestions("Which expression swaps two integer variables a and b in-place without using a temporary third variable?", new String[] {"A) a = a & b; b = a & b; a = a & b;", "B) a = a | b; b = a | b; a = a | b;", "C) a = a ^ b; b = a ^ b; a = a ^ b;", "D) a = ~b; b = ~a;"}, "C", Difficulty.HARD, Topic.OPERATORS, 5));
        quizBank.add(new MultipleChoiceQuestions("Which operator is the ONLY ternary operator, and what is its associativty?", new String[] {"A) ?: with left-to-right associativity", "B) ?: with right-to-left associativity", "C) :: with right-to-left associativity", "D) -> with left-to-right associativity"}, "B", Difficulty.HARD, Topic.OPERATORS, 5));
        quizBank.add(new MultipleChoiceQuestions("Which bitwise expression efficiently checks if a positive integer n is an exact power of 2?", new String[] {"A) (n & (n - 1)) == 0", "B) (n | (n - 1)) == 0", "C) (n ^ (n + 1)) == 0", "D) (~n & n) == 1"}, "A", Difficulty.HARD, Topic.OPERATORS, 5));
        quizBank.add(new MultipleChoiceQuestions("What is the precedence relationship between the bitwise operators &, ^, and | from highest to lowest?", new String[] {"A) | > ^ > &", "B) & > ^ > |", "C) ^ > & > |", "D) All three share the exact same precedence level"}, "B", Difficulty.HARD, Topic.OPERATORS, 5));

        quizBank.add(new IdentificationQuestions("The shift operator that shifts bits to the left, effectively multiplying an integer by powers of 2.", "Left shift operator", Difficulty.HARD, Topic.OPERATORS, 5));
        quizBank.add(new IdentificationQuestions("The rule set that determines the exact order in which operrators in a complex expressions are evaluated (i.e. * before +).", "Operator precedence", Difficulty.HARD, Topic.OPERATORS, 5));
        quizBank.add(new IdentificationQuestions("The rule that determines the evaluation direction when multiple operators share the exact same precedence level.", "Operator associativity", Difficulty.HARD, Topic.OPERATORS, 5));
        quizBank.add(new IdentificationQuestions("The runtime exception thrown when the integer division or modulus operator has 0 as its right-hand operand.", "ArithmeticException", Difficulty.HARD, Topic.OPERATORS, 5));
        quizBank.add(new IdentificationQuestions("The associativity direction of all assignment and unary operators.", "Right-to-left associativity", Difficulty.HARD, Topic.OPERATORS, 5));



        //Conditional Statement (Easy Questions)
        quizBank.add(new MultipleChoiceQuestions("In a if-else-if ladder, what happens once the first true condition is encountered?", new String[] {"A) Its block executes, and all remaining else if and else blocks are skipped", "B) All remaining else if conditions are still evaluated for safety", "C) Both the if block and the final else execute", "D) A break statement is required to exit the ladder"}, "A", Difficulty.EASY, Topic.CONDITIONAL_STATEMENTS, 1));
        quizBank.add(new MultipleChoiceQuestions("Which data types are permitted in a traditional switch statement's selector expression?", new String[] {"A) Only int and char", "B) All eight primitive data types including boolean and double", "C) byte, short, char, int, their wrapper classes, String, and enum types", "D) Only String and boolean"}, "C", Difficulty.EASY, Topic.CONDITIONAL_STATEMENTS, 1));
        quizBank.add(new MultipleChoiceQuestions("Where can the default label be placed inside a traditional switch block?", new String[] {"A) Strictly as the very last branch only", "B) Strictly as the very first branch only", "C) Outside the switch curly braces", "D) Anywhere inside the switch block , though placing it last is standard convention"}, "D", Difficulty.EASY, Topic.CONDITIONAL_STATEMENTS, 1));
        quizBank.add(new MultipleChoiceQuestions("What happens if you omit curly braces after an if statement?", new String[] {"A) The code will fail to compile", "B) Only the single statement immediately following the if belongs to the conditional branch", "C) All statements until the next else belong to the if branch", "D) Java automatically treats indentation as block boundaries like python"}, "B", Difficulty.EASY, Topic.CONDITIONAL_STATEMENTS, 1));
        quizBank.add(new MultipleChoiceQuestions("Can an else block exist without a preceding if statement?", new String[] {"A) Yes, as a standalone fallback block", "B) Yes, inside a switch statement", "C) No, an else must always be paired with a precrding if or else if", "D) Yes, if placed at the start of a method"}, "C", Difficulty.EASY, Topic.CONDITIONAL_STATEMENTS, 1));

        quizBank.add(new IdentificationQuestions("The ladder-style conditional construct used to test muliple conditions sequentially from top to bottom.", "else if", Difficulty.EASY, Topic.CONDITIONAL_STATEMENTS, 1));
        quizBank.add(new IdentificationQuestions("The multi-way branching statement that selects one of many code blocks to execute based on the exact value of a single variable or expression.", "switch statement", Difficulty.EASY, Topic.CONDITIONAL_STATEMENTS, 1));
        quizBank.add(new IdentificationQuestions("The practice of placing one if or if-else statement completely inside another if or else block.", "Nested if statement", Difficulty.EASY, Topic.CONDITIONAL_STATEMENTS, 1));
        quizBank.add(new IdentificationQuestions("The optional label in a switch statement that runs when none of the specified case values match.", "default", Difficulty.EASY, Topic.CONDITIONAL_STATEMENTS, 1));
        quizBank.add(new IdentificationQuestions("The keyword used inside a switch block to define a specific value match to test against", "case", Difficulty.EASY, Topic.CONDITIONAL_STATEMENTS, 1));

        //Medium Questions
        quizBank.add(new MultipleChoiceQuestions("In De Morgan's Law, which conditional expression is logically equivalent to !(a && b)?", new String[] {"A) !a || !b", "B) !a && !b", "C) a || b", "D) !a == !b"}, "A", Difficulty.MEDIUM, Topic.CONDITIONAL_STATEMENTS, 3));
        quizBank.add(new MultipleChoiceQuestions("What happens if you mix traditional colon labels and arrow labels inside the same switch block?", new String[] {"A) Java executes arrow labels first, then colon labels", "B) Arrow labels fall through into colon labels", "C) It is valid only if a default branch is present", "D) It causes a compilation error"}, "D", Difficulty.MEDIUM, Topic.CONDITIONAL_STATEMENTS, 3));
        quizBank.add(new MultipleChoiceQuestions("Why is intentional fall-through sometimes used in a switch statement?", new String[] {"A) To speed up garbage collection", "B) To let multiple case labels share the same code block", "C) To reset the switch variable", "D) To force the default block to run"}, "B", Difficulty.MEDIUM, Topic.CONDITIONAL_STATEMENTS, 3));
        quizBank.add(new MultipleChoiceQuestions("", new String[] {"A) The entire method", "B) Flow-scoped to wherever the compiler proves the match succeeded ", "C) The entire class", "D) Only inside the else block"}, "B", Difficulty.MEDIUM, Topic.CONDITIONAL_STATEMENTS, 3));
        quizBank.add(new MultipleChoiceQuestions("How does a switch statement compare a String variable against each case label?", new String[] {"A) Using ==", "B) Using equalsIgnoreCase()", "C) Using compareTo()", "D) Using .equals()"}, "D", Difficulty.MEDIUM, Topic.CONDITIONAL_STATEMENTS, 3));
        
        quizBank.add(new IdentificationQuestions("The behavior in a tradtional switch statement where execution continues into the next case block when a break statement is omitted.", "Fall-through", Difficulty.MEDIUM, Topic.CONDITIONAL_STATEMENTS, 3));
        quizBank.add(new IdentificationQuestions("The keyword that returns a value from switch expression block.", "yield", Difficulty.MEDIUM, Topic.CONDITIONAL_STATEMENTS, 3));
        quizBank.add(new IdentificationQuestions("The compilation error or logic ambiguity that occurs when an else clause is placed after two unbraced if statements, causing it to attach to the nearest if.", "Dangling else problem", Difficulty.MEDIUM, Topic.CONDITIONAL_STATEMENTS, 3));
        quizBank.add(new IdentificationQuestions("The code cleanup tecnhique of placing an if condition with return at the very start of a method to handle invalid inputs early and avoid deep nesting", "Guard clause", Difficulty.MEDIUM, Topic.CONDITIONAL_STATEMENTS, 3));
        quizBank.add(new IdentificationQuestions("The arrow syntax in switch expressions that automatically prevenets fall-through without needing break.", "Arrow label", Difficulty.MEDIUM, Topic.CONDITIONAL_STATEMENTS, 3));

        //Hard Questions
        quizBank.add(new MultipleChoiceQuestions("When can a switch expression omit the default branch?", new String[] {"A) When all constants of an enum or subtypes of a sealed class are covered", "B) Whenever there are 3 or more cases", "C) Whenever switching on an int", "D) Never"}, "A", Difficulty.HARD, Topic.CONDITIONAL_STATEMENTS, 5));
        quizBank.add(new MultipleChoiceQuestions("What causes a \"pattern dominance\" compile error in switch statements?", new String[] {"A) Placing default at the top", "B) Using more than two when guards", "C) Handling both null and default", "D) Placing general type pattern before a more specific subtype pattern"}, "D", Difficulty.HARD, Topic.CONDITIONAL_STATEMENTS, 5));
        quizBank.add(new MultipleChoiceQuestions("How do you match both bull and default in a single switch branch?", new String[] {"A) case null || default ->", "B) case null, default ->", "C) default (null) ->", "D) They cannot be combined"}, "B", Difficulty.HARD, Topic.CONDITIONAL_STATEMENTS, 5));
        quizBank.add(new MultipleChoiceQuestions("How does the compiler exeute a switch on String values internally?", new String[] {"A) It converts it into an if-else chain", "B) It interns all strings and uses ==", "C) It switches on hashCode() first, then verifies matches with .equals()", "D) It converts strings to byte arrays"}, "C", Difficulty.HARD, Topic.CONDITIONAL_STATEMENTS, 5));
        quizBank.add(new MultipleChoiceQuestions("Why is yield used instead of return inside a switch expression block?", new String[] {"A) return is deprecated in Java 14+", "B) yield is asynchronous", "C) retrun only works in void methods", "D) return exists the whole method, whereas yield returns a value only from the switch"}, "D", Difficulty.HARD, Topic.CONDITIONAL_STATEMENTS, 5));

        quizBank.add(new IdentificationQuestions("The compiler requirement for switch expressions that every possible input value must be handled, usually via a default branch or complete enum/sealed cases.", "Exhaustiveness", Difficulty.HARD, Topic.CONDITIONAL_STATEMENTS, 5));
        quizBank.add(new IdentificationQuestions("The bug caused by accidentally placing a semicolon immediately after an if header, creating an empty statement body.", "Empty statement bug", Difficulty.HARD, Topic.CONDITIONAL_STATEMENTS, 5));
        quizBank.add(new IdentificationQuestions("The capability allowing a single case label in a switch to match multiple comma-separated constants.", "Multi-constant case label", Difficulty.HARD, Topic.CONDITIONAL_STATEMENTS, 5));
        quizBank.add(new IdentificationQuestions("The class modifier that restricts which subclasses can extend it, allowing the compiler to verify switch exhaustiveness without a default case.", "Sealed class", Difficulty.HARD, Topic.CONDITIONAL_STATEMENTS, 5));
        quizBank.add(new IdentificationQuestions("The underlying JVM bytecode instructions that make dense switch statements faster than long if-else-if chains.", "Jump tables", Difficulty.HARD, Topic.CONDITIONAL_STATEMENTS, 5));


        //Loops (Easy Questions)
        quizBank.add(new MultipleChoiceQuestions(null, args, null, Difficulty.EASY, Topic.LOOPS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, Difficulty.EASY, Topic.LOOPS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, Difficulty.EASY, Topic.LOOPS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, Difficulty.EASY, Topic.LOOPS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, Difficulty.EASY, Topic.LOOPS, 1));

        quizBank.add(new IdentificationQuestions("The exit-controlled loop that always executes its body at least once before checking its boolean condition.", "do-while loop", Difficulty.EASY, Topic.LOOPS, 1));
        quizBank.add(new IdentificationQuestions("The keyword used inside a loop to skip the remaining statements in the current iteration and jump straight to the next iteration.", "continue", Difficulty.EASY, Topic.LOOPS, 1));
        quizBank.add(new IdentificationQuestions("The single pass or execution cycle of a loop's body.", "Iteration", Difficulty.EASY, Topic.LOOPS, 1));
        quizBank.add(new IdentificationQuestions("The variable declared in a for loop header that tracks the current iteration count.", "Loop control variable", Difficulty.EASY, Topic.LOOPS, 1));
        quizBank.add(new IdentificationQuestions("The loop construct best suited when the exact number fo iterations is known beforehand, consisting of an initialization, condition, and update header.", "for loop", Difficulty.EASY, Topic.LOOPS, 1));

        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.EASY, Topic.LOOPS, 3));
        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.EASY, Topic.LOOPS, 3));
        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.EASY, Topic.LOOPS, 3));

        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.EASY, Topic.LOOPS, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.EASY, Topic.LOOPS, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.EASY, Topic.LOOPS, 3));

        quizBank.add(new DebuggingQuestions(null, null, Difficulty.EASY, Topic.LOOPS, 3));
        quizBank.add(new DebuggingQuestions(null, null, Difficulty.EASY, Topic.LOOPS, 3));
        quizBank.add(new DebuggingQuestions(null, null, Difficulty.EASY, Topic.LOOPS, 3));

        //Medium Questions
        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.MEDIUM, Topic.LOOPS, 3));
        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.MEDIUM, Topic.LOOPS, 3));
        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.MEDIUM, Topic.LOOPS, 3));

        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.MEDIUM, Topic.LOOPS, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.MEDIUM, Topic.LOOPS, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.MEDIUM, Topic.LOOPS, 3));

        quizBank.add(new DebuggingQuestions(null, null, Difficulty.MEDIUM, Topic.LOOPS, 3));
        quizBank.add(new DebuggingQuestions(null, null, Difficulty.MEDIUM, Topic.LOOPS, 3));
        quizBank.add(new DebuggingQuestions(null, null, Difficulty.MEDIUM, Topic.LOOPS, 3));

        //Hard Questions
        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.HARD, Topic.LOOPS, 5));
        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.HARD, Topic.LOOPS, 5));
        quizBank.add(new DebuggingQuestions(null, null, Difficulty.HARD, Topic.LOOPS, 5));



        //Methods (Easy Questions)
        quizBank.add(new MultipleChoiceQuestions(null, args, null, Difficulty.EASY, Topic.METHODS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, Difficulty.EASY, Topic.METHODS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, Difficulty.EASY, Topic.METHODS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, Difficulty.EASY, Topic.METHODS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, Difficulty.EASY, Topic.METHODS, 1));

        quizBank.add(new IdentificationQuestions("The keyword used inside a method body to exit the method and send a value back to the caller.", "return", Difficulty.EASY, Topic.METHODS, 1));
        quizBank.add(new IdentificationQuestions("The keyword used as a method's return type when the method does not return any value.", "void", Difficulty.EASY, Topic.METHODS, 1));
        quizBank.add(new IdentificationQuestions("The entry-point method signature where every standalone application begins execution.", "main method", Difficulty.EASY, Topic.METHODS, 1));
        quizBank.add(new IdentificationQuestions("The keyword used in a method declaration to allow calling the method directly on the class name without creating an object instance first", "static", Difficulty.EASY, Topic.METHODS, 1));
        quizBank.add(new IdentificationQuestions("A method that belongs to an object instance and requires creating an object with new before it can be invoked.", "instance method", Difficulty.EASY, Topic.METHODS, 1));

        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.EASY, Topic.METHODS, 3));
        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.EASY, Topic.METHODS, 3));
        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.EASY, Topic.METHODS, 3));

        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.EASY, Topic.METHODS, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.EASY, Topic.METHODS, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.EASY, Topic.METHODS, 3));

        quizBank.add(new DebuggingQuestions(null, null, Difficulty.EASY, Topic.METHODS, 3));
        quizBank.add(new DebuggingQuestions(null, null, Difficulty.EASY, Topic.METHODS, 3));
        quizBank.add(new DebuggingQuestions(null, null, Difficulty.EASY, Topic.METHODS, 3));

        //Medium Questions
        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.MEDIUM, Topic.METHODS, 3));
        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.MEDIUM, Topic.METHODS, 3));
        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.MEDIUM, Topic.METHODS, 3));

        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.MEDIUM, Topic.METHODS, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.MEDIUM, Topic.METHODS, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.MEDIUM, Topic.METHODS, 3));

        quizBank.add(new DebuggingQuestions(null, null, Difficulty.MEDIUM, Topic.METHODS, 3));
        quizBank.add(new DebuggingQuestions(null, null, Difficulty.MEDIUM, Topic.METHODS, 3));
        quizBank.add(new DebuggingQuestions(null, null, Difficulty.MEDIUM, Topic.METHODS, 3));

        //Hard Questions
        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.HARD, Topic.METHODS, 5));
        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.HARD, Topic.METHODS, 5));
        quizBank.add(new DebuggingQuestions(null, null, Difficulty.HARD, Topic.METHODS, 5));



        //Arrays (Easy Questions)
        quizBank.add(new MultipleChoiceQuestions(null, args, null, Difficulty.EASY, Topic.ARRAYS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, Difficulty.EASY, Topic.ARRAYS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, Difficulty.EASY, Topic.ARRAYS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, Difficulty.EASY, Topic.ARRAYS, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, Difficulty.EASY, Topic.ARRAYS, 1));

        quizBank.add(new IdentificationQuestions("The keyword used to dynamically allocate memory for a array of a specified size.", "new", Difficulty.EASY, Topic.ARRAYS, 1));
        quizBank.add(new IdentificationQuestions("The pair of punctuation symbols used to declare an array type and access its elements.", "Square brackets", Difficulty.EASY, Topic.ARRAYS, 1));
        quizBank.add(new IdentificationQuestions("The integer position used access a specific element inside an array starting at 0.", "Index", Difficulty.EASY, Topic.ARRAYS, 1));
        quizBank.add(new IdentificationQuestions("The shorthand syntax using curly braces that declares, allocates, and populates an array in a sinle statement.", "Array initializer", Difficulty.EASY, Topic.ARRAYS, 1));
        quizBank.add(new IdentificationQuestions("The built-in final field used to find the total number of elements an array can hold.", "length", Difficulty.EASY, Topic.ARRAYS, 1));

        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.EASY, Topic.ARRAYS, 3));
        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.EASY, Topic.ARRAYS, 3));
        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.EASY, Topic.ARRAYS, 3));

        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.EASY, Topic.ARRAYS, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.EASY, Topic.ARRAYS, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.EASY, Topic.ARRAYS, 3));

        quizBank.add(new DebuggingQuestions(null, null, Difficulty.EASY, Topic.ARRAYS, 3));
        quizBank.add(new DebuggingQuestions(null, null, Difficulty.EASY, Topic.ARRAYS, 3));
        quizBank.add(new DebuggingQuestions(null, null, Difficulty.EASY, Topic.ARRAYS, 3));

        //Medium Questions
        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.MEDIUM, Topic.ARRAYS, 3));
        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.MEDIUM, Topic.ARRAYS, 3));
        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.MEDIUM, Topic.ARRAYS, 3));

        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.MEDIUM, Topic.ARRAYS, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.MEDIUM, Topic.ARRAYS, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.MEDIUM, Topic.ARRAYS, 3));

        quizBank.add(new DebuggingQuestions(null, null, Difficulty.MEDIUM, Topic.ARRAYS, 3));
        quizBank.add(new DebuggingQuestions(null, null, Difficulty.MEDIUM, Topic.ARRAYS, 3));
        quizBank.add(new DebuggingQuestions(null, null, Difficulty.MEDIUM, Topic.ARRAYS, 3));

        //Hard Questions
        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.HARD, Topic.ARRAYS, 5));
        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.HARD, Topic.ARRAYS, 5));
        quizBank.add(new DebuggingQuestions(null, null, Difficulty.HARD, Topic.ARRAYS, 5));

        //OOP(Easy Questions)
        quizBank.add(new MultipleChoiceQuestions("A method that calculates and returns a value.", new String[] {"A) Void Method", "B) Value-returning method", "C) User-defined Method", "D) Equivalent Method"} , "B", Difficulty.EASY, Topic.OOP, 1));
        quizBank.add(new MultipleChoiceQuestions("A keyword used to make a class inherit from another.", new String[] {"A) super", "B) static", "C) override", "D) extends"}, "D", Difficulty.EASY, Topic.OOP, 1));
        quizBank.add(new MultipleChoiceQuestions("This keyword is used so that variables are only visible to the class, its subclasses, and its package.", new String[] {"A) public", "B) final", "C) protected", "D) private"}, "C", Difficulty.EASY, Topic.OOP, 1));
        quizBank.add(new MultipleChoiceQuestions("How do you connect the child to is parent when making an UML diagram?", new String[] {"A) Dashed line with a hollow triangle arrow", "B) Solid line with a hollow triangle arrow", "C) Solid line with a bold triangle arrow", "D) Dashed line with a bold triangle arrow"}, "B", Difficulty.EASY, Topic.OOP, 1));
        quizBank.add(new MultipleChoiceQuestions("What does the final method do?", new String[] {"A) It cannot be overriden", "B) It cannot be inherited", "C) Hides the parent method", "D) Hides the object"}, "A", Difficulty.EASY, Topic.OOP, 1));

        quizBank.add(new IdentificationQuestions("A method override that resolves at runtime", "dynamic method dispatch", Difficulty.EASY, Topic.OOP, 1));
        quizBank.add(new IdentificationQuestions("What does Polymorphism mean?", "many forms", Difficulty.EASY, Topic.OOP, 1));
        quizBank.add(new IdentificationQuestions("A concept that establishes a Parent-child relationship", "Inheritance", Difficulty.EASY, Topic.OOP, 1));
        quizBank.add(new IdentificationQuestions("A method that resolves at compile-time.", "Overloading", Difficulty.EASY, Topic.OOP, 1));
        quizBank.add(new IdentificationQuestions("The process of hiding unecessary implementation details and showing only the essential features or functionalities of an object.", "Abstraction", Difficulty.EASY, Topic.OOP, 1));

        quizBank.add(new CodeOutputQuestions("class Low { Low() { System.out.println(1); }}\n class High extends Low { High() { System.out.println(2); } }\n Low obj = new High();", "12", Difficulty.EASY, Topic.OOP, 1)); //Inheritance
        quizBank.add(new CodeOutputQuestions("class Parent { String name =  P;\n void show() { System.out.println(Parent); } class Child extends Parent { String name = C;\n void show() { System.out.println(\"Child\"); } }\n Parent p = new Child();\n System.out.println(\"p.name\");\n p.show();", "PChild", Difficulty.EASY, Topic.OOP, 1)); //Polymorphism
        quizBank.add(new CodeOutputQuestions("abstract class CoffeeMachine {\n final void makeCoffee() {\n System.out.println(\"Boil \");\n brew(); }\n abstract void brew(); }\n class Espresso extends CoffeeMachine {\n void brew() { System.out.println(\"Pressurize \"); } }\n class DripCoffee extends CoffeeMachine {\n void brew() { System.out.println(Filter ); } }\n CoffeeMachine m = new Espresso;\n m.makeCoffee();", "Boil Pressurize", Difficulty.EASY, Topic.OOP, 1)); //Abstraction

        quizBank.add(new CodeCompletionQuestions("Expected Outcome: Start Run.\n class Vehicle {\n void start() { System.out.println(\"Start\"); }\n }\n class Car ____ Vehicle {\n void drive() {\n _____();\n System.out.println(\"Run\");\n}\n }", "extends, super.start", Difficulty.EASY, Topic.OOP, 1)); //Inheritance
        quizBank.add(new CodeCompletionQuestions("Expected Outcome: Meow.\n class Animal {\n void speak() { System.out.println(\"Sound\"); }\n}\n class Cat extends Animal {\n void speak() { System.out.println(\"Meow\"); }\n}\n _____ pet = new ____();\n pet.speak();", "Animal, Cat", Difficulty.EASY, Topic.OOP, 1)); //Polymorphism
        quizBank.add(new CodeCompletionQuestions("Expected Outcome: Draw Circle\n _____ class Shape{\n _____ void draw();\n}\n class Circle extends Shape{\n void draw() { System.out.println(\"Draw Circle\"); }\n}", "abstract, abstract", Difficulty.EASY, Topic.OOP, 1)); //Abstraction
        
        quizBank.add(new DebuggingQuestions("class Parent {\n Parent(String msg) { System.out.println(\"msg\"); }\n}\n class Child extends Parent {\n Child() {\n System.out.println(\"Child code\")\n}\n}", "super(msg);", Difficulty.EASY, Topic.OOP, 1)); //Inheritance
        quizBank.add(new DebuggingQuestions("class Employee {\n void work() { System.out.println(\"Working\"); }\n}\n class Developer extends Employee {\n code() {\n System.out.println(\"Coding\")\n}\n}\n Employee e = new Developer();\n e.code();", "((Developer)e).code();", Difficulty.EASY, Topic.OOP, 1)); //Polymorphism
        quizBank.add(new DebuggingQuestions("abstract class Device {\n private abstract void boot();\n }\n class Laptop extends Device {\n void boot()\n }", "protected abstract void boot();", Difficulty.EASY, Topic.OOP, 1)); //Abstraction
        
        //Medium Questions
        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.MEDIUM, Topic.OOP, 3));
        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.MEDIUM, Topic.OOP, 3));
        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.MEDIUM, Topic.OOP, 3));

        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.MEDIUM, Topic.OOP, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.MEDIUM, Topic.OOP, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.MEDIUM, Topic.OOP, 3));

        quizBank.add(new DebuggingQuestions(null, null, Difficulty.MEDIUM, Topic.OOP, 3));
        quizBank.add(new DebuggingQuestions(null, null, Difficulty.MEDIUM, Topic.OOP, 3));
        quizBank.add(new DebuggingQuestions(null, null, Difficulty.MEDIUM, Topic.OOP, 3));

        //Hard Questions
        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.HARD, Topic.OOP, 5));
        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.HARD, Topic.OOP, 5));
        quizBank.add(new DebuggingQuestions(null, null, Difficulty.HARD, Topic.OOP, 5));

        //Exception Handling (Easy Questions)
        quizBank.add(new MultipleChoiceQuestions(null, args, null, Difficulty.EASY, Topic.EXCEPTION_HANDLING, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, Difficulty.EASY, Topic.EXCEPTION_HANDLING, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, Difficulty.EASY, Topic.EXCEPTION_HANDLING, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, Difficulty.EASY, Topic.EXCEPTION_HANDLING, 1));
        quizBank.add(new MultipleChoiceQuestions(null, args, null, Difficulty.EASY, Topic.EXCEPTION_HANDLING, 1));

        quizBank.add(new IdentificationQuestions("The block of code that always executes after a try block completes, regardless of whether an exception was thrown or caught.", "finally", Difficulty.EASY, Topic.EXCEPTION_HANDLING, 1));
        quizBank.add(new IdentificationQuestions("The block of code used to enclose statements that might throw an exception during execution.", "try", Difficulty.EASY, Topic.EXCEPTION_HANDLING, 1));
        quizBank.add(new IdentificationQuestions("The block of code immediately following try block that handles a specific type of thrown exception.", "catch", Difficulty.EASY, Topic.EXCEPTION_HANDLING, 1));
        quizBank.add(new IdentificationQuestions("The Throwable method commonly called inside a catch block to print the exception type, message, and sequence of active method calls to the console.", "printStackTrace()", Difficulty.EASY, Topic.EXCEPTION_HANDLING, 1));
        quizBank.add(new IdentificationQuestions("The keyword used inside a method body to explicitly create and launch a single exception object.", "throw", Difficulty.EASY, Topic.EXCEPTION_HANDLING, 1));

        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.EASY, Topic.EXCEPTION_HANDLING, 3));
        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.EASY, Topic.EXCEPTION_HANDLING, 3));
        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.EASY, Topic.EXCEPTION_HANDLING, 3));

        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.EASY, Topic.EXCEPTION_HANDLING, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.EASY, Topic.EXCEPTION_HANDLING, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.EASY, Topic.EXCEPTION_HANDLING, 3));

        quizBank.add(new DebuggingQuestions(null, null, Difficulty.EASY, Topic.EXCEPTION_HANDLING, 3));
        quizBank.add(new DebuggingQuestions(null, null, Difficulty.EASY, Topic.EXCEPTION_HANDLING, 3));
        quizBank.add(new DebuggingQuestions(null, null, Difficulty.EASY, Topic.EXCEPTION_HANDLING, 3));

        //Medium Questions
        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.MEDIUM, Topic.EXCEPTION_HANDLING, 3));
        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.MEDIUM, Topic.EXCEPTION_HANDLING, 3));
        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.MEDIUM, Topic.EXCEPTION_HANDLING, 3));

        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.MEDIUM, Topic.EXCEPTION_HANDLING, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.MEDIUM, Topic.EXCEPTION_HANDLING, 3));
        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.MEDIUM, Topic.EXCEPTION_HANDLING, 3));

        quizBank.add(new DebuggingQuestions(null, null, Difficulty.MEDIUM, Topic.EXCEPTION_HANDLING, 3));
        quizBank.add(new DebuggingQuestions(null, null, Difficulty.MEDIUM, Topic.EXCEPTION_HANDLING, 3));
        quizBank.add(new DebuggingQuestions(null, null, Difficulty.MEDIUM, Topic.EXCEPTION_HANDLING, 3));

        //Hard Questions
        quizBank.add(new CodeOutputQuestions(null, null, Difficulty.HARD, Topic.EXCEPTION_HANDLING, 5));
        quizBank.add(new CodeCompletionQuestions(null, null, Difficulty.HARD, Topic.EXCEPTION_HANDLING, 5));
        quizBank.add(new DebuggingQuestions(null, null, Difficulty.HARD, Topic.EXCEPTION_HANDLING, 5));

        //To count the total score of the user when the quiz is over
        int score = 0;
        for(Questions q: quizBank) {
            if (q.askQuestions(input)) {
                score+=q.getPoints();
            }
        }

        System.out.println("Quiz Over!");
        System.out.println("Your Final Score: " + score + "/" + quizBank.size());
    }
}