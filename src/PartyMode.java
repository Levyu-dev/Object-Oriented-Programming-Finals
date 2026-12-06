
package Quiz;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class PartyMode implements GameMode {

    private final List<Questions> questions;
    private final List<Player> players;

    public PartyMode(List<Questions> questionBank) {
        questions = new ArrayList<>();
        players = new ArrayList<>();

        if (questionBank != null) {
            questions.addAll(questionBank);
        }
    }

    public void addPlayer(String playerName) {
        if (playerName == null || playerName.trim().isEmpty()) {
            System.out.println("Player name cannot be empty.");
            return;
        }

        players.add(new Player(playerName.trim()));
        System.out.println(playerName + " joined Party Mode!");
    }

    @Override
    public void play(Scanner input) {
        if (input == null) {
            System.out.println("Scanner cannot be null.");
            return;
        }

        if (players.size() < 2) {
            System.out.println("Party Mode requires at least 2 players.");
            return;
        }

        if (questions.isEmpty()) {
            System.out.println("No questions are available.");
            return;
        }

        List<Questions> gameQuestions = new ArrayList<>(questions);
        Collections.shuffle(gameQuestions);

        System.out.println("\n===== PARTY MODE =====");
        System.out.println("Players: " + players.size());

        for (Questions question : gameQuestions) {
            int aliveCount = 0;

            for (Player player : players) {
                if (player.isAlive()) {
                    aliveCount++;
                }
            }

            if (aliveCount <= 1) {
                break;
            }

            System.out.println("\n Next Question ");

            for (Player player : players) {
                if (!player.isAlive()) {
                    continue;
                }

                System.out.println("\nPlayer: " + player.getName());

                boolean correct = question.askQuestions(input);

                if (correct) {
                    player.addScore(1);
                    System.out.println("Correct! You gained 1 point.");
                } else {
                    player.eliminate();
                    System.out.println(
                            player.getName() + " has been eliminated!"
                    );
                }
            }
        }

        showResults();
    }

    private void showResults() {
        System.out.println("\nPARTY MODE RESULTS ");

        Player winner = null;

        for (Player player : players) {
            System.out.println(
                    player.getName()
                    + " | Score: " + player.getScore()
                    + " | Alive: " + player.isAlive()
            );

            if (player.isAlive()) {
                winner = player;
            }
        }

        if (winner != null) {
            System.out.println("\nWinner: " + winner.getName());
        } else {
            System.out.println("\nNo player survived!");
        }

    
    }

    @Override
    public String getModeName() {
        return "Party Mode";
    }

    private static class Player {

        private final String name;
        private int score;
        private boolean alive;

        public Player(String name) {
            this.name = name;
            this.score = 0;
            this.alive = true;
        }

        public void addScore(int points) {
            score += points;
        }

        public void eliminate() {
            alive = false;
        }

        public String getName() {
            return name;
        }

        public int getScore() {
            return score;
        }

        public boolean isAlive() {
            return alive;
        }
    }
}
