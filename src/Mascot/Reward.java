package Mascot;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class Reward {
    private static final List<Reward> ACHIEVEMENTS = Collections.unmodifiableList(Arrays.asList(
            new Reward("first-steps", "First Steps",
                    "Take the first step on your coding journey.",
                    "Complete 1 quiz.", Requirement.QUIZZES, 1),
            new Reward("getting-better", "Getting Better",
                    "Build confidence through consistent practice.",
                    "Complete 10 quizzes.", Requirement.QUIZZES, 10),
            new Reward("perfect-run", "Perfect Run",
                    "Earn a flawless score on a single quiz.",
                    "Answer every quiz question correctly.", Requirement.PERFECT_QUIZ, 1),
            new Reward("dedicated-learner", "Dedicated Learner",
                    "Practice coding several days in a row.",
                    "Complete quizzes on 3 consecutive days.", Requirement.STREAK, 3),
            new Reward("coding-champion", "Coding Champion",
                    "Grow your coding XP and skills.",
                    "Earn 1,000 XP.", Requirement.XP, 1000),
            new Reward("quiz-enthusiast", "Quiz Enthusiast",
                    "Every quiz brings you one step closer to mastery.",
                    "Complete 25 quizzes.", Requirement.QUIZZES, 25),
            new Reward("xp-collector", "XP Collector",
                    "Keep learning and collecting experience points.",
                    "Earn 2,500 total XP.", Requirement.XP, 2500),
            new Reward("week-warrior", "Week Warrior",
                    "A full week of dedication deserves recognition.",
                    "Complete quizzes on 7 consecutive days.", Requirement.STREAK, 7),
            new Reward("accuracy-ace", "Accuracy Ace",
                    "Accuracy comes from careful thinking and consistent practice.",
                    "Average at least 90% accuracy across 10 completed quizzes.",
                    Requirement.ACCURACY, 10),
            new Reward("quiz-veteran", "Quiz Veteran",
                    "Your dedication to coding practice is paying off.",
                    "Complete 50 quizzes.", Requirement.QUIZZES, 50)));

    private final String id;
    private final String name;
    private final String description;
    private final String unlockCondition;
    private final Requirement requirement;
    private final int goal;

    private Reward(
            String id,
            String name,
            String description,
            String unlockCondition,
            Requirement requirement,
            int goal) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.unlockCondition = unlockCondition;
        this.requirement = requirement;
        this.goal = goal;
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

    public String getUnlockCondition() {
        return unlockCondition;
    }

    public int getGoal() {
        return goal;
    }

    public boolean isUnlocked(
            int completedQuizzes,
            boolean hasPerfectQuiz,
            int dayStreak,
            int xp) {
        return isUnlocked(completedQuizzes, hasPerfectQuiz, dayStreak, xp, 0.0);
    }

    public boolean isUnlocked(
            int completedQuizzes,
            boolean hasPerfectQuiz,
            int dayStreak,
            int xp,
            double accuracy) {
        switch (requirement) {
            case QUIZZES:
                return completedQuizzes >= goal;
            case PERFECT_QUIZ:
                return hasPerfectQuiz;
            case STREAK:
                return dayStreak >= goal;
            case XP:
                return xp >= goal;
            case ACCURACY:
                return completedQuizzes >= goal && accuracy >= 90.0;
            default:
                return false;
        }
    }

    public int getProgress(
            int completedQuizzes,
            boolean hasPerfectQuiz,
            int dayStreak,
            int xp) {
        switch (requirement) {
            case QUIZZES:
            case ACCURACY:
                return Math.min(completedQuizzes, goal);
            case PERFECT_QUIZ:
                return hasPerfectQuiz ? 1 : 0;
            case STREAK:
                return Math.min(dayStreak, goal);
            case XP:
                return Math.min(xp, goal);
            default:
                return 0;
        }
    }

    public static List<Reward> getAchievements() {
        return ACHIEVEMENTS;
    }

    private enum Requirement {
        QUIZZES,
        PERFECT_QUIZ,
        STREAK,
        XP,
        ACCURACY
    }
}
