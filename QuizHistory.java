
package student;

import java.io.Serializable;
import java.time.LocalDate;

public class QuizHistory implements Serializable {

    private static final long serialVersionUID = 1L;

    private String topic;
    private int correctAnswers;
    private int totalQuestions;
    private LocalDate date;

    public QuizHistory(String topic, int correctAnswers,
                       int totalQuestions) {

        this.topic = topic;
        this.correctAnswers = correctAnswers;
        this.totalQuestions = totalQuestions;
        this.date = LocalDate.now();
    }

    public double getAccuracy() {
        if (totalQuestions == 0) {
            return 0;
        }

        return (double) correctAnswers / totalQuestions * 100;
    }

    public String getTopic() {
        return topic;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public int getIncorrectAnswers() {
        return totalQuestions - correctAnswers;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public LocalDate getDate() {
        return date;
    }
}
