package Mascot;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class Reward {
    private static final List<Reward> ACHIEVEMENTS = Collections.unmodifiableList(Arrays.asList(
            new Reward("first-steps", "First Steps", "Complete your first quiz.",
                    Requirement.QUIZZES, 1),
            new Reward("getting-better", "Getting Better", "Complete 10 quizzes.",
                    Requirement.QUIZZES, 10),
            new Reward("perfect-run", "Perfect Run", "Get every answer correct in a quiz.",
                    Requirement.PERFECT_QUIZ, 1),
            new Reward("dedicated-learner", "Dedicated Learner", "Reach a 3-day streak.",
                    Requirement.STREAK, 3),
            new Reward("coding-champion", "Coding Champion", "Earn 1,000 XP.",
                    Requirement.XP, 1000)));

    private final String id;
    private final String name;
    private final String description;
    private final Requirement requirement;
    private final int target;

    private Reward(String id, String name, String description, Requirement requirement, int target) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.requirement = requirement;
        this.target = target;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public boolean isUnlocked(int completedQuizzes, boolean hasPerfectQuiz, int dayStreak, int xp) {
        switch (requirement) {
            case QUIZZES:
                return completedQuizzes >= target;
            case PERFECT_QUIZ:
                return hasPerfectQuiz;
            case STREAK:
                return dayStreak >= target;
            case XP:
                return xp >= target;
            default:
                return false;
        }
    }

    public static List<Reward> getAchievements() {
        return ACHIEVEMENTS;
    }

    private enum Requirement {
        QUIZZES,
        PERFECT_QUIZ,
        STREAK,
        XP
    }
}
