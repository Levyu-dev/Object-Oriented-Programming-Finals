package Quiz;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import java.util.Set;

public class PartyMode implements GameMode {
    private final List<Questions> questionBank = new ArrayList<>();
    private final List<Player> players = new ArrayList<>();
    private List<Questions> questions = new ArrayList<>();
    private int questionIndex;
    private int currentPlayerIndex;
    private boolean sessionStarted;
    private boolean resultClaimed;

    public PartyMode(List<Questions> questionBank) {
        if (questionBank == null) {
            return;
        }
        Set<String> seenQuestions = new HashSet<>();
        for (Questions question : questionBank) {
            if (question != null
                    && question.getQuestionText() != null
                    && seenQuestions.add(
                            question.getQuestionText().toLowerCase(Locale.ROOT))) {
                this.questionBank.add(question);
            }
        }
    }

    public void addPlayer(String playerName) {
        if (playerName == null || playerName.trim().isEmpty()) {
            System.out.println("Player name cannot be empty.");
            return;
        }
        if (players.size() >= 4) {
            System.out.println("Party Mode supports up to 4 players.");
            return;
        }
        if (findPlayer(playerName) != null) {
            System.out.println("Player names must be unique.");
            return;
        }
        players.add(new Player(playerName.trim()));
    }

    public void startSession(List<String> playerNames, int questionCount) {
        if (playerNames == null || playerNames.size() < 2 || playerNames.size() > 4) {
            throw new IllegalArgumentException("Party Mode requires 2 to 4 players.");
        }
        if (questionCount < 1 || questionCount > questionBank.size()) {
            throw new IllegalArgumentException(
                    "Choose between 1 and " + questionBank.size() + " questions.");
        }

        players.clear();
        Set<String> uniqueNames = new HashSet<>();
        for (String playerName : playerNames) {
            if (playerName == null || playerName.trim().isEmpty()) {
                throw new IllegalArgumentException("Player names cannot be empty.");
            }
            String normalizedName = playerName.trim().toLowerCase(Locale.ROOT);
            if (!uniqueNames.add(normalizedName)) {
                throw new IllegalArgumentException("Player names must be unique.");
            }
            players.add(new Player(playerName.trim()));
        }

        List<Questions> shuffled = new ArrayList<>(questionBank);
        Collections.shuffle(shuffled);
        questions = new ArrayList<>(shuffled.subList(0, questionCount));
        questionIndex = 0;
        currentPlayerIndex = 0;
        sessionStarted = true;
        resultClaimed = false;
    }

    public String getCurrentPlayerName() {
        requireActiveSession();
        return players.get(currentPlayerIndex).getName();
    }

    public Questions getCurrentQuestion() {
        requireActiveSession();
        return questions.get(questionIndex);
    }

    public int getCurrentQuestionNumber() {
        return questionIndex + 1;
    }

    public int getTotalQuestions() {
        return questions.size();
    }

    public boolean submitAnswer(String answer) {
        requireActiveSession();
        Player player = players.get(currentPlayerIndex);
        boolean correct = questions.get(questionIndex).isCorrectAnswer(answer);
        recordAnswer(player, correct);
        advanceTurn();
        return correct;
    }

    private void recordAnswer(Player player, boolean correct) {
        player.answered++;
        if (correct) {
            player.score++;
            player.correct++;
        } else {
            player.alive = false;
        }
    }

    private void advanceTurn() {
        if (countAlivePlayers() <= 1) {
            return;
        }
        for (int index = currentPlayerIndex + 1; index < players.size(); index++) {
            if (players.get(index).isAlive()) {
                currentPlayerIndex = index;
                return;
            }
        }

        questionIndex++;
        currentPlayerIndex = firstAlivePlayerIndex();
    }

    private int firstAlivePlayerIndex() {
        for (int index = 0; index < players.size(); index++) {
            if (players.get(index).isAlive()) {
                return index;
            }
        }
        return 0;
    }

    private int countAlivePlayers() {
        int aliveCount = 0;
        for (Player player : players) {
            if (player.isAlive()) {
                aliveCount++;
            }
        }
        return aliveCount;
    }

    public boolean isFinished() {
        return sessionStarted
                && (questionIndex >= questions.size() || countAlivePlayers() <= 1);
    }

    public int getScore(String playerName) {
        Player player = findPlayer(playerName);
        return player == null ? 0 : player.getScore();
    }

    public int getXpEarned(String playerName) {
        return getScore(playerName) * 10;
    }

    public QuizResult getResult(String playerName) {
        Player player = findPlayer(playerName);
        if (player == null || !sessionStarted) {
            return null;
        }
        return new QuizResult(
                getModeName(),
                questions.size(),
                player.answered,
                player.correct,
                getXpEarned(playerName),
                0);
    }

    public boolean claimResult() {
        if (!isFinished() || resultClaimed) {
            return false;
        }
        resultClaimed = true;
        return true;
    }

    public List<PlayerResult> getResults() {
        List<PlayerResult> results = new ArrayList<>();
        for (Player player : players) {
            results.add(new PlayerResult(
                    player.getName(), player.getScore(), player.isAlive()));
        }
        return Collections.unmodifiableList(results);
    }

    public String getResultsSummary() {
        StringBuilder summary = new StringBuilder("Party Mode Results");
        Player winner = null;
        for (Player player : players) {
            summary.append("\n").append(player.getName())
                    .append(" | Score: ").append(player.getScore())
                    .append(" | ").append(player.isAlive() ? "Still in" : "Eliminated");
            if (winner == null
                    || (player.isAlive() && !winner.isAlive())
                    || (player.isAlive() == winner.isAlive()
                            && player.getScore() > winner.getScore())) {
                winner = player;
            }
        }
        if (winner != null) {
            summary.append("\nWinner: ").append(winner.getName());
        }
        return summary.toString();
    }

    private Player findPlayer(String playerName) {
        if (playerName == null) {
            return null;
        }
        for (Player player : players) {
            if (player.getName().equalsIgnoreCase(playerName.trim())) {
                return player;
            }
        }
        return null;
    }

    private void requireActiveSession() {
        if (!sessionStarted || isFinished()) {
            throw new IllegalStateException("Party Mode is not accepting answers.");
        }
    }

    @Override
    public void play(Scanner input) {
        if (input == null) {
            throw new IllegalArgumentException("Scanner cannot be null.");
        }
        if (players.size() < 2) {
            throw new IllegalStateException("Party Mode requires at least 2 players.");
        }
        if (questionBank.isEmpty()) {
            throw new IllegalStateException("No questions are available.");
        }
        List<String> playerNames = new ArrayList<>();
        for (Player player : players) {
            playerNames.add(player.getName());
        }
        startSession(playerNames, questionBank.size());

        while (!isFinished()) {
            Questions question = getCurrentQuestion();
            String playerName = getCurrentPlayerName();
            System.out.println("\nPlayer: " + playerName);
            boolean correct = question.askQuestions(input);
            recordAnswer(players.get(currentPlayerIndex), correct);
            advanceTurn();
        }
        System.out.println(getResultsSummary());
    }

    @Override
    public String getModeName() {
        return "Party Mode";
    }

    public static final class PlayerResult {
        private final String name;
        private final int score;
        private final boolean alive;

        private PlayerResult(String name, int score, boolean alive) {
            this.name = name;
            this.score = score;
            this.alive = alive;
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

    private static class Player {
        private final String name;
        private int score;
        private int answered;
        private int correct;
        private boolean alive = true;

        private Player(String name) {
            this.name = name;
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
