
package Quiz;

import java.util.List;
import java.util.Scanner;

public class TimedQuiz extends Quiz {

    private int timeLimitSeconds;
    private long startTime;
    private long endTime;
    private boolean timeExpired;

    public TimedQuiz(String title, int timeLimitSeconds) {
        super(title);

        if (timeLimitSeconds <= 0) {
            throw new IllegalArgumentException(
                    "Time limit must be greater than zero."
            );
        }

        this.timeLimitSeconds = timeLimitSeconds;
        this.timeExpired = false;
    }

    @Override
    protected void onSessionStarted() {
        startTime = System.currentTimeMillis();
        endTime = 0;
        timeExpired = false;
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

        startTime = System.currentTimeMillis();
        timeExpired = false;

        List<Questions> quizQuestions = getShuffledQuestions();

        System.out.println("\nTime Limit: " + timeLimitSeconds + " seconds!");
        System.out.println("Answer as many questions as you can.");

        for (Questions question : quizQuestions) {
            if (getElapsedSeconds() >= timeLimitSeconds) {
                timeExpired = true;
                System.out.println("\nTime is up!");
                break;
            }

            question.showQuestions();
            System.out.print("Enter your answer: ");
            String answer = input.nextLine().trim();
            if (getElapsedSeconds() >= timeLimitSeconds) {
                timeExpired = true;
                System.out.println("\nTime is up! That answer was too late to count.");
                break;
            }
            boolean correct = question.isCorrectAnswer(answer);
            if (correct) {
                System.out.println("Correct!");
            } else {
                System.out.println("Incorrect!");
                System.out.println("Correct answer: " + question.getCorrectAnswer());
            }
            recordResult(correct);
        }

        endTime = System.currentTimeMillis();

        showSummary();
        System.out.println("Time Used: " + getElapsedSeconds() + " seconds");
    }

    private long getElapsedSeconds() {
        long currentTime = (endTime == 0)
                ? System.currentTimeMillis()
                : endTime;

        return (currentTime - startTime) / 1000;
    }

    @Override
    public int getXpEarned() {
        int baseXP = super.getXpEarned();

        if (!timeExpired && answeredQuestions == questions.size()) {
            return baseXP + 20;
        }

        return baseXP;
    }

    public int getTimeLimitSeconds() {
        return timeLimitSeconds;
    }

    public boolean isTimeExpired() {
        return timeExpired;
    }

    public void markTimeExpired() {
        timeExpired = true;
        endTime = System.currentTimeMillis();
    }
}
