
package Quiz;

import java.util.List;
import java.util.Scanner;

public class FinalBossChallenge extends Quiz {

    private final String bossName;
    private final int bossMaxHealth;
    private final int damagePerHit;
    private final int startingLives;

    private int bossHealth;
    private int lives;
    private boolean victory;

    public FinalBossChallenge(
            String bossName,
            int bossMaxHealth,
            int damagePerHit,
            int startingLives
    ) {
        super("Final Boss Challenge");

        if (bossName == null || bossName.trim().isEmpty()) {
            throw new IllegalArgumentException("Boss name cannot be empty.");
        }

        if (bossMaxHealth <= 0 || damagePerHit <= 0 || startingLives <= 0) {
            throw new IllegalArgumentException(
                    "Boss health, damage, and lives must be greater than zero."
            );
        }

        this.bossName = bossName;
        this.bossMaxHealth = bossMaxHealth;
        this.damagePerHit = damagePerHit;
        this.startingLives = startingLives;

        this.bossHealth = bossMaxHealth;
        this.lives = startingLives;
        this.victory = false;
    }

    @Override
    protected void onSessionStarted() {
        bossHealth = bossMaxHealth;
        lives = startingLives;
        victory = false;
    }

    @Override
    protected void onAnswerSubmitted(boolean correct) {
        if (correct) {
            bossHealth = Math.max(0, bossHealth - damagePerHit);
            victory = bossHealth == 0;
        } else {
            lives--;
        }
    }

    @Override
    public void play(Scanner input) {
        if (input == null) {
            System.out.println("Scanner cannot be null.");
            return;
        }

        if (!prepare()) {
            return;
        }

        bossHealth = bossMaxHealth;
        lives = startingLives;
        victory = false;

        System.out.println("\n===== FINAL BOSS =====");
        System.out.println("Boss: " + bossName);
        System.out.println("Boss HP: " + bossHealth);
        System.out.println("Your Lives: " + lives);

        List<Questions> quizQuestions = getShuffledQuestions();

        for (Questions question : quizQuestions) {
            if (bossHealth <= 0 || lives <= 0) {
                break;
            }

            System.out.println("\nBoss HP: " + bossHealth);
            System.out.println("Your Lives: " + lives);

            boolean correct = question.askQuestions(input);
            recordResult(correct);

            if (correct) {
                onAnswerSubmitted(true);
                System.out.println(
                        "Correct! You dealt " + damagePerHit + " damage!"
                );

            } else {
                onAnswerSubmitted(false);
                System.out.println("Wrong answer! You lost one life.");
            }
        }

        if (victory) {
            System.out.println("\nYou defeated " + bossName + "!");
        } else {
            System.out.println("\nYou failed to defeat " + bossName + ".");
        }

        showSummary();
    }

    @Override
    protected void showSummary() {
        System.out.println("\n===== FINAL BOSS RESULTS =====");
        System.out.println("Boss: " + bossName);
        System.out.println("Victory: " + victory);
        System.out.println("Boss HP Remaining: " + bossHealth);
        System.out.println("Lives Remaining: " + lives);
        System.out.println("Questions Answered: " + answeredQuestions);
        System.out.println("Correct Answers: " + correctAnswers);
        System.out.println("Score: " + score);
        System.out.println("XP Earned: " + getXpEarned());
        System.out.println("==============================");
    }

    @Override
    public int getXpEarned() {
        int baseXP = super.getXpEarned();

        if (victory) {
            return baseXP + 50;
        }

        return baseXP;
    }

    public String getBossName() {
        return bossName;
    }

    public int getBossMaxHealth() {
        return bossMaxHealth;
    }

    public int getBossHealth() {
        return bossHealth;
    }

    public int getDamagePerHit() {
        return damagePerHit;
    }

    public int getStartingLives() {
        return startingLives;
    }

    public int getLives() {
        return lives;
    }

    public boolean isVictory() {
        return victory;
    }
}
