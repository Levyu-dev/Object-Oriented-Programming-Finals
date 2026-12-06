package Mascot;

import java.util.Locale;

public class StudyBuddy {
    private enum Expression {
        NORMAL("normal", "normal"),
        HAPPY("happy", "Happy"),
        EXCITED("excited", "Excited"),
        CONFUSED("confused", "Confused"),
        THINKING("thinking", "Thinking"),
        SAD("sad", "Sad"),
        BLINK_1("blink1", "Blink 1"),
        BLINK_2("blink2", "Blink 2"),
        BOUNCE_1("bounce1", "Bounce 1"),
        BOUNCE_2("bounce2", "Bounce 2"),
        WAVE_1("wave1", "Wave 1"),
        WAVE_2("wave2", "Wave 2");

        private final String key;
        private final String fileName;

        Expression(String key, String fileName) {
            this.key = key;
            this.fileName = fileName;
        }

        private static Expression fromKey(String key) {
            for (Expression expression : values()) {
                if (expression.key.equals(key)) {
                    return expression;
                }
            }
            throw new IllegalArgumentException("Unsupported mascot expression: " + key);
        }
    }

    private final String name;
    private String characterType;
    private Expression expression;
    private String message;

    public StudyBuddy(String name, String characterType) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Mascot name cannot be empty.");
        }
        this.name = name.trim();
        setCharacterType(characterType);
        expression = Expression.NORMAL;
        message = "Hey! Ready to learn something new?";
    }

    public void setCharacterType(String characterType) {
        if (characterType == null
                || (!"male".equalsIgnoreCase(characterType)
                        && !"female".equalsIgnoreCase(characterType))) {
            throw new IllegalArgumentException("Character type must be male or female.");
        }
        this.characterType = characterType.toLowerCase(Locale.ROOT);
    }

    public void setExpression(String expression) {
        if (expression == null) {
            throw new IllegalArgumentException("Expression cannot be null.");
        }
        this.expression = Expression.fromKey(expression.toLowerCase(Locale.ROOT));
    }

    public void showMessage(String message) {
        if (message == null) {
            throw new IllegalArgumentException("Mascot message cannot be null.");
        }
        this.message = message;
    }

    public void reactToAnswer(boolean correct) {
        setExpression(correct ? "happy" : "confused");
        showMessage(correct
                ? "Nice work! You're getting better!"
                : "Almost there! Let's try again.");
    }

    public void reactToAchievement(String achievementName) {
        if (achievementName == null || achievementName.trim().isEmpty()) {
            throw new IllegalArgumentException("Achievement name cannot be empty.");
        }
        setExpression("excited");
        showMessage("You unlocked " + achievementName.trim() + "! Great job!");
    }

    public String getName() {
        return name;
    }

    public String getCharacterType() {
        return characterType;
    }

    public String getExpression() {
        return expression.key;
    }

    public String getMessage() {
        return message;
    }

    public String getImagePath() {
        String folder = "male".equals(characterType) ? "Male" : "Female";
        String fileName = expression == Expression.SAD && "male".equals(characterType)
                ? "sad" : expression.fileName;
        if ("male".equals(characterType)) {
            fileName += " M";
        }
        return "assets/mascot/" + folder + "/" + fileName + ".png";
    }
}
