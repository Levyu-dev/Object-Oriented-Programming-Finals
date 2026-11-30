
package student;

import java.io.Serializable;

public class PerformanceRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    private String topic;
    private int attempts;
    private int totalCorrect;
    private int totalIncorrect;
    private int totalQuestions;

    public PerformanceRecord(String topic) {
        this.topic = topic;
        this.attempts = 0;
        this.totalCorrect = 0;
        this.totalIncorrect = 0;
        this.totalQuestions = 0;
    }

    public boolean addResult(int correctAnswers, int questions) {

        if (questions <= 0 || correctAnswers < 0
                || correctAnswers > questions) {
            return false;
        }

        attempts++;
        totalCorrect += correctAnswers;
        totalIncorrect += questions - correctAnswers;
        totalQuestions += questions;

        return true;
    }

    public double getAccuracy() {
        if (totalQuestions == 0) {
            return 0;
        }

        return (double) totalCorrect / totalQuestions * 100;
    }

    public String getTopic() {
        return topic;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getTotalCorrect() {
        return totalCorrect;
    }

    public int getTotalIncorrect() {
        return totalIncorrect;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public void displayRecord() {
        System.out.println("\nTopic: " + topic);
        System.out.println("Attempts: " + attempts);
        System.out.println("Correct: " + totalCorrect);
        System.out.println("Incorrect: " + totalIncorrect);
        System.out.println("Total Questions: " + totalQuestions);
        System.out.printf("Accuracy: %.2f%%\n", getAccuracy());
    }
}
