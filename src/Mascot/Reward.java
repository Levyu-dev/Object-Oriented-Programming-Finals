package Mascot;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public final class Reward {
    public enum Achievement {
        FIRST_STEPS(
                "First Steps",
                "Take the first step on your coding journey.",
                "Complete 1 quiz.",
                1),
        GETTING_BETTER(
                "Getting Better",
                "Build confidence through consistent practice.",
                "Complete 10 quizzes.",
                10),
        PERFECT_RUN(
                "Perfect Run",
                "Earn a flawless score on a single quiz.",
                "Answer every quiz question correctly.",
                1),
        DEDICATED_LEARNER(
                "Dedicated Learner",
                "Practice coding several days in a row.",
                "Complete quizzes on 3 consecutive days.",
                3),
        CODING_CHAMPION(
                "Coding Champion",
                "Grow your coding XP and skills.",
                "Earn 1,000 XP.",
                1000),
        QUIZ_ENTHUSIAST(
                "Quiz Enthusiast",
                "Every quiz brings you one step closer to mastery.",
                "Complete 25 quizzes.",
                25),
        XP_COLLECTOR(
                "XP Collector",
                "Keep learning and collecting experience points.",
                "Earn 2,500 total XP.",
                2500),
        WEEK_WARRIOR(
                "Week Warrior",
                "A full week of dedication deserves recognition.",
                "Complete quizzes on 7 consecutive days.",
                7),
        ACCURACY_ACE(
                "Accuracy Ace",
                "Accuracy comes from careful thinking and consistent practice.",
                "Average at least 90% accuracy across 10 completed quizzes.",
                10),
        QUIZ_VETERAN(
                "Quiz Veteran",
                "Your dedication to coding practice is paying off.",
                "Complete 50 quizzes.",
                50);

        private final String name;
        private final String description;
        private final String unlockCondition;
        private final int goal;

        Achievement(String name, String description, String unlockCondition, int goal) {
            this.name = name;
            this.description = description;
            this.unlockCondition = unlockCondition;
            this.goal = goal;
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
    }

    private static final List<Achievement> ACHIEVEMENTS;

    static {
        List<Achievement> achievements = new ArrayList<>();
        Collections.addAll(achievements, Achievement.values());
        ACHIEVEMENTS = Collections.unmodifiableList(achievements);
    }

    private Reward() {
    }

    public static List<Achievement> getAchievements() {
        return ACHIEVEMENTS;
    }

    public static List<Achievement> getNewlyUnlocked(
            int completedQuizzes,
            int xp,
            int currentStreak,
            Set<Achievement> alreadyUnlocked,
            boolean perfectRun) {
        return getNewlyUnlocked(
                completedQuizzes, xp, currentStreak, alreadyUnlocked, perfectRun, 0, 0, 0);
    }

    public static List<Achievement> getNewlyUnlocked(
            int completedQuizzes,
            int xp,
            int currentStreak,
            Set<Achievement> alreadyUnlocked,
            boolean perfectRun,
            int completedAccuracyQuizzes,
            long completedAccuracyCorrectAnswers,
            long completedAccuracyQuestions) {
        List<Achievement> unlocked = new ArrayList<>();
        for (Achievement achievement : ACHIEVEMENTS) {
            if (alreadyUnlocked.contains(achievement)) {
                continue;
            }
            boolean conditionMet;
            switch (achievement) {
                case FIRST_STEPS:
                    conditionMet = completedQuizzes >= achievement.goal;
                    break;
                case GETTING_BETTER:
                    conditionMet = completedQuizzes >= achievement.goal;
                    break;
                case PERFECT_RUN:
                    conditionMet = perfectRun;
                    break;
                case DEDICATED_LEARNER:
                    conditionMet = currentStreak >= achievement.goal;
                    break;
                case CODING_CHAMPION:
                    conditionMet = xp >= achievement.goal;
                    break;
                case QUIZ_ENTHUSIAST:
                case QUIZ_VETERAN:
                    conditionMet = completedQuizzes >= achievement.goal;
                    break;
                case XP_COLLECTOR:
                    conditionMet = xp >= achievement.goal;
                    break;
                case WEEK_WARRIOR:
                    conditionMet = currentStreak >= achievement.goal;
                    break;
                case ACCURACY_ACE:
                    conditionMet = completedAccuracyQuizzes >= achievement.goal
                            && completedAccuracyQuestions > 0
                            && completedAccuracyCorrectAnswers * 100
                                    >= completedAccuracyQuestions * 90;
                    break;
                default:
                    conditionMet = false;
            }
            if (conditionMet) {
                unlocked.add(achievement);
            }
        }
        return Collections.unmodifiableList(unlocked);
    }

    public static int getProgress(
            Achievement achievement,
            int completedQuizzes,
            int xp,
            int currentStreak,
            Set<Achievement> earnedAchievements) {
        return getProgress(
                achievement,
                completedQuizzes,
                xp,
                currentStreak,
                earnedAchievements,
                0);
    }

    public static int getProgress(
            Achievement achievement,
            int completedQuizzes,
            int xp,
            int currentStreak,
            Set<Achievement> earnedAchievements,
            int completedAccuracyQuizzes) {
        switch (achievement) {
            case FIRST_STEPS:
            case GETTING_BETTER:
            case QUIZ_ENTHUSIAST:
            case QUIZ_VETERAN:
                return Math.min(completedQuizzes, achievement.goal);
            case PERFECT_RUN:
                return earnedAchievements.contains(achievement) ? 1 : 0;
            case DEDICATED_LEARNER:
            case WEEK_WARRIOR:
                return Math.min(currentStreak, achievement.goal);
            case CODING_CHAMPION:
            case XP_COLLECTOR:
                return Math.min(xp, achievement.goal);
            case ACCURACY_ACE:
                return Math.min(completedAccuracyQuizzes, achievement.goal);
            default:
                return 0;
        }
    }
}
