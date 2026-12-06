
package App.model;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Student implements Serializable {

    private static final long serialVersionUID = 1L;

    private String name;
    private String username;

    private int xp;
    private int level;
    private int completedQuizzes;

    private int dayStreak;
    private int bestStreak;
    private LocalDate lastActiveDate;

    private ArrayList<String> completedChallenges;
    private ArrayList<PerformanceRecord> performanceRecords;
    private ArrayList<QuizHistory> quizHistory;
    private ArrayList<AssignmentRecord> assignments;
    private ArrayList<String> recentActivity;

    // Constructor
    public Student(String name, String username) {

        if (name == null || name.trim().isEmpty()
                || username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Name and username cannot be empty.");
        }

        this.name = name;
        this.username = username;

        this.xp = 0;
        this.level = 1;
        this.completedQuizzes = 0;

        this.dayStreak = 0;
        this.bestStreak = 0;
        this.lastActiveDate = null;

        this.completedChallenges = new ArrayList<>();
        this.performanceRecords = new ArrayList<>();
        this.quizHistory = new ArrayList<>();
        this.assignments = new ArrayList<>();
        this.recentActivity = new ArrayList<>();
    }

    // Add XP and update level
    public void addXP(int earnedXP) {

        if (earnedXP <= 0) {
            return;
        }

        xp += earnedXP;
        level = (xp / 100) + 1;
    }

    // Track student activity and day streak
    private void updateStreak() {

        LocalDate today = LocalDate.now();

        if (lastActiveDate == null) {
            dayStreak = 1;
        }
        else if (lastActiveDate.equals(today)) {
            return;
        }
        else if (lastActiveDate.equals(today.minusDays(1))) {
            dayStreak++;
        }
        else {
            dayStreak = 1;
        }

        lastActiveDate = today;

        if (dayStreak > bestStreak) {
            bestStreak = dayStreak;
        }
    }

    // Complete a challenge
    public void completeChallenge(String challengeName) {

        if (challengeName != null
                && !challengeName.trim().isEmpty()
                && !completedChallenges.contains(challengeName)) {

            completedChallenges.add(challengeName);
        }
    }

    // Record an individual quiz result
    public void recordQuizResult(String topic,
                                 int correctAnswers,
                                 int totalQuestions) {
        recordQuizResult(topic, correctAnswers, totalQuestions, correctAnswers * 10);
    }

    public void recordQuizResult(
            String topic, int correctAnswers, int totalQuestions, int earnedXP) {
        if (topic == null || topic.trim().isEmpty()
                || totalQuestions <= 0
                || correctAnswers < 0
                || correctAnswers > totalQuestions
                || earnedXP < 0) {
            throw new IllegalArgumentException("Invalid quiz result.");
        }

        PerformanceRecord record = null;
        for (PerformanceRecord p : performanceRecords) {
            if (p.getTopic().equalsIgnoreCase(topic)) {
                record = p;
                break;
            }
        }

        if (record == null) {
            record = new PerformanceRecord(topic);
            performanceRecords.add(record);
        }

        record.addResult(correctAnswers, totalQuestions);
        quizHistory.add(new QuizHistory(topic, correctAnswers, totalQuestions));
        completedQuizzes++;
        addXP(earnedXP);
        updateStreak();
        addRecentActivity("Quiz completed - " + topic + " (" + correctAnswers
                + "/" + totalQuestions + ")");
    }

    public void recordQuizCompletion(String title, int earnedXP) {
        if (title == null || title.trim().isEmpty() || earnedXP < 0) {
            throw new IllegalArgumentException("Invalid quiz completion.");
        }
        completedQuizzes++;
        addXP(earnedXP);
        updateStreak();
        addRecentActivity("Completed " + title + " - +" + earnedXP + " XP");
    }

    void restoreProgress(
            int savedXP,
            int savedQuizzes,
            int totalCorrect,
            int totalQuestions,
            int savedStreak,
            LocalDate savedLastActiveDate) {
        if (savedXP < 0 || savedQuizzes < 0 || totalCorrect < 0
                || totalQuestions < totalCorrect || savedStreak < 0) {
            throw new IllegalArgumentException("Saved student progress is invalid.");
        }
        xp = savedXP;
        level = xp / 100 + 1;
        completedQuizzes = savedQuizzes;
        performanceRecords.clear();
        quizHistory.clear();
        if (totalQuestions > 0) {
            PerformanceRecord savedRecord = new PerformanceRecord("Previous activity");
            savedRecord.addResult(totalCorrect, totalQuestions);
            performanceRecords.add(savedRecord);
        }
        dayStreak = savedStreak;
        bestStreak = Math.max(bestStreak, savedStreak);
        lastActiveDate = savedLastActiveDate;
    }

    // Get total correct answers
    public int getTotalCorrect() {

        int total = 0;

        for (PerformanceRecord p : performanceRecords) {
            total += p.getTotalCorrect();
        }

        return total;
    }

    // Get total incorrect answers
    public int getTotalIncorrect() {

        int total = 0;

        for (PerformanceRecord p : performanceRecords) {
            total += p.getTotalIncorrect();
        }

        return total;
    }

    // Get total questions answered
    public int getTotalQuestions() {

        return getTotalCorrect() + getTotalIncorrect();
    }

    // Get overall accuracy
    public double getOverallAccuracy() {

        int total = getTotalQuestions();

        if (total == 0) {
            return 0;
        }

        return (double) getTotalCorrect() / total * 100;
    }

    // Get quizzes completed
    public int getQuizzesCompleted() {
        return completedQuizzes;
    }

    public boolean hasPerfectQuiz() {
        for (QuizHistory history : quizHistory) {
            if (history.getTotalQuestions() > 0
                    && history.getCorrectAnswers() == history.getTotalQuestions()) {
                return true;
            }
        }
        return false;
    }

    public int getActiveDayStreak() {
        LocalDate today = LocalDate.now();
        return lastActiveDate != null
                && !lastActiveDate.isBefore(today.minusDays(1))
                && !lastActiveDate.isAfter(today)
                ? dayStreak
                : 0;
    }

    // Add an assignment
    public void addAssignment(AssignmentRecord assignment) {

        if (assignment != null) {
            assignments.add(assignment);
        }
    }

    // Count completed assignments
    public int getCompletedAssignments() {

        int count = 0;

        for (AssignmentRecord a : assignments) {
            if (a.getStatus().equals("COMPLETED")) {
                count++;
            }
        }

        return count;
    }

    // Count pending assignments
    public int getPendingAssignments() {

        int count = 0;

        for (AssignmentRecord a : assignments) {
            if (a.getStatus().equals("PENDING")) {
                count++;
            }
        }

        return count;
    }

    // Count overdue assignments
    public int getOverdueAssignments() {

        int count = 0;

        for (AssignmentRecord a : assignments) {
            if (a.getStatus().equals("OVERDUE")) {
                count++;
            }
        }

        return count;
    }

    // Check if student has low quiz performance
    public boolean hasLowPerformance(double threshold) {

        return getQuizzesCompleted() > 0
                && getOverallAccuracy() < threshold;
    }

    // Save student progress
    public void saveProgress() {

        File directory = new File("student_data");

        if (!directory.exists() && !directory.mkdirs()) {
            throw new IllegalStateException("Unable to create the student data directory.");
        }

        // Prevent unsafe filenames
        String safeUsername = username.replaceAll(
                "[^a-zA-Z0-9_-]", "_");

        File file = new File(
                directory, safeUsername + ".dat");

        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             new FileOutputStream(file))) {

            output.writeObject(this);

        } catch (IOException exception) {
            throw new IllegalStateException("Unable to save student progress.", exception);
        }
    }

    // Load existing student progress
    public static Student loadProgress(String username) {

        if (username == null || username.trim().isEmpty()) {
            return null;
        }

        String safeUsername = username.replaceAll(
                "[^a-zA-Z0-9_-]", "_");

        File file = new File(
                "student_data", safeUsername + ".dat");

        if (!file.exists()) {
            return null;
        }

        try (ObjectInputStream input =
                     new ObjectInputStream(
                             new FileInputStream(file))) {

            Student student = (Student) input.readObject();

            // Ensure the loaded record belongs to the requested user
            if (!student.getUsername().equals(username)) {
                return null;
            }

            return student;

        } catch (IOException | ClassNotFoundException | ClassCastException exception) {
            throw new IllegalStateException("Unable to load student progress.", exception);
        }
    }

    // Display student progress
    public void displayProgress() {

        System.out.println("\n===== STUDENT PROGRESS =====");

        System.out.println("Name: " + name);
        System.out.println("Username: " + username);
        System.out.println("Level: " + level);
        System.out.println("XP: " + xp);

        System.out.println("Accuracy: "
                + String.format("%.2f%%", getOverallAccuracy()));

        System.out.println("Quizzes Completed: "
                + getQuizzesCompleted());

        System.out.println("Day Streak: " + dayStreak);
        System.out.println("Best Streak: " + bestStreak);

        System.out.println("\n===== QUIZ HISTORY =====");

        for (QuizHistory q : quizHistory) {

            System.out.println(q.getTopic()
                    + " | " + q.getCorrectAnswers()
                    + "/" + q.getTotalQuestions()
                    + " | " + String.format("%.2f%%",
                    q.getAccuracy())
                    + " | " + q.getDate());
        }

        System.out.println("\n===== TOPIC PERFORMANCE =====");

        for (PerformanceRecord p : performanceRecords) {
            p.displayRecord();
        }

        System.out.println("\n===== ASSIGNMENTS =====");

        for (AssignmentRecord a : assignments) {

            System.out.println(a.getAssignmentName()
                    + " | " + a.getStatus());
        }

        System.out.println("\n===== ASSIGNMENT SUMMARY =====");

        System.out.println("Completed: " + getCompletedAssignments());
        System.out.println("Pending: " + getPendingAssignments());
        System.out.println("Overdue: " + getOverdueAssignments());
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public int getXP() {
        return xp;
    }

    public int getLevel() {
        return level;
    }

    public int getDayStreak() {
        return dayStreak;
    }

    public int getBestStreak() {
        return bestStreak;
    }

    public LocalDate getLastActiveDate() {
        return lastActiveDate;
    }

    public void setDayStreak(int streak, LocalDate lastActiveDate) {
        if (streak < 0) {
            throw new IllegalArgumentException("Day streak cannot be negative.");
        }
        dayStreak = streak;
        bestStreak = Math.max(bestStreak, streak);
        this.lastActiveDate = lastActiveDate;
    }

    public void addRecentActivity(String activity) {
        if (activity == null || activity.trim().isEmpty()) {
            return;
        }
        recentActivity.add(0, activity);
        while (recentActivity.size() > 8) {
            recentActivity.remove(recentActivity.size() - 1);
        }
    }

    public List<String> getRecentActivity() {
        return Collections.unmodifiableList(new ArrayList<>(recentActivity));
    }

    public List<String> getCompletedChallenges() {
        return Collections.unmodifiableList(
                new ArrayList<>(completedChallenges));
    }

    public List<PerformanceRecord> getPerformanceRecords() {
        return Collections.unmodifiableList(
                new ArrayList<>(performanceRecords));
    }

    public List<QuizHistory> getQuizHistory() {
        return Collections.unmodifiableList(
                new ArrayList<>(quizHistory));
    }

    public List<AssignmentRecord> getAssignments() {
        return Collections.unmodifiableList(
                new ArrayList<>(assignments));
    }
}
