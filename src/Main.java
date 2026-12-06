
package Quiz;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Get the question bank from Gabrielle's QuizGenerator
        List<Questions> bank = QuizGenerator.getQuestionBank();

        boolean running = true;

        while (running) {

            System.out.println("        CODEDIGO QUIZ GAME");
            System.out.println("1. Quick / Standard Quiz");
            System.out.println("2. Timed Quiz");
            System.out.println("3. Final Boss Challenge");
            System.out.println("4. Party Mode");
            System.out.println("5. Exit");
            System.out.print("Choose a game mode: ");

            String choice = input.nextLine();

            switch (choice) {

                case "1": {
                    Quiz quiz = new Quiz("Standard Quiz");
                    quiz.addAll(bank);
                    runQuiz(quiz, input);
                    break;
                }

                case "2": {
                    TimedQuiz timedQuiz =
                            new TimedQuiz("Timed Quiz", 60);

                    timedQuiz.addAll(bank);
                    runQuiz(timedQuiz, input);
                    break;
                }

                case "3": {
                    FinalBossChallenge boss =
                            new FinalBossChallenge(
                                    "Final Boss",
                                    100,
                                    20,
                                    3
                            );

                    boss.addAll(bank);
                    runQuiz(boss, input);
                    break;
                }

                case "4": {
                    PartyMode party = new PartyMode(bank);

                    System.out.print("Enter number of players (2-4): ");

                    int playerCount;

                    try {
                        playerCount = Integer.parseInt(input.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number.");
                        break;
                    }

                    if (playerCount < 2 || playerCount > 4) {
                        System.out.println("Party Mode requires 2-4 players.");
                        break;
                    }

                    for (int i = 1; i <= playerCount; i++) {
                        System.out.print("Enter Player " + i + " name: ");
                        String name = input.nextLine();

                        party.addPlayer(name);
                    }

                    party.play(input);
                    break;
                }

                case "5":
                    running = false;
                    System.out.println("Thank you for playing CodeDigo!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        input.close();
    }

    private static void runQuiz(Quiz quiz, Scanner input) {

        quiz.play(input);

        quiz.claimResult();

        QuizResult result = quiz.getResult();

        if (result != null) {
            result.displayResult();
        }
    }
}
