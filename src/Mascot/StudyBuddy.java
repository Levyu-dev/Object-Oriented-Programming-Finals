package Mascot;

import App.ui.Theme;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudyBuddy extends JPanel {
    public enum MascotType {
        MALE("Male"),
        FEMALE("Female");

        private final String folderName;

        MascotType(String folderName) {
            this.folderName = folderName;
        }

        @Override
        public String toString() {
            return folderName;
        }
    }

    public enum Expression {
        NORMAL,
        HAPPY,
        EXCITED,
        SAD,
        THINKING,
        CONFUSED
    }

    public enum Reaction {
        QUESTION_PRESENTED,
        CHALLENGING_QUESTION,
        CORRECT_ANSWER,
        INCORRECT_ANSWER,
        QUIZ_COMPLETED,
        TIME_EXPIRED
    }

    private enum Animation {
        NONE,
        BLINK,
        WAVE,
        BOUNCE,
        THINKING,
        BREATHING
    }

    private static final int DEFAULT_IMAGE_SIZE = 116;
    private static final int ANIMATION_INTERVAL_MS = 180;
    private static final int BREATHING_INTERVAL_MS = 360;

    private final JLabel mascotImage = new JLabel();
    private final JLabel messageLabel = new JLabel();
    private final JPanel controlsPanel = new JPanel();
    private final JPanel messagePanel = new JPanel(new BorderLayout(0, 8)) {
        @Override
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            if (!messageBubbleVisible) {
                return;
            }
            Graphics2D graphics2D = (Graphics2D) graphics.create();
            graphics2D.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            graphics2D.setColor(messageBubbleColor);
            graphics2D.fillRoundRect(7, 0, getWidth() - 7, getHeight(), 14, 14);
            int middleY = getHeight() / 2;
            graphics2D.fillPolygon(
                    new int[]{8, 0, 8},
                    new int[]{middleY, middleY - 5, middleY + 5},
                    3);
            graphics2D.dispose();
        }
    };
    private final JPanel messageColumn = new JPanel();
    private final JPanel mascotColumn = new JPanel(new GridBagLayout());
    private final JPanel selectorButtons = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
    private final Map<MascotType, JToggleButton> mascotTypeButtons =
            new EnumMap<>(MascotType.class);
    private final JLabel selectorPrompt = new JLabel("CHOOSE YOUR BUDDY");
    private final Timer animationTimer;
    private final Map<String, ImageIcon> imageCache = new HashMap<>();
    private final List<String> greetings = Arrays.asList(
            "Welcome back! Ready to learn something new?",
            "Let's make today's session a good one!",
            "Ready to level up your coding skills?");
    private final List<String> encouragingMessages = Arrays.asList(
            "Nice job! You're getting better!",
            "You're doing great! Keep going!",
            "Great answer! Keep it up!");
    private final List<String> retryMessages = Arrays.asList(
            "Oops! Don't worry, let's try again.",
            "Mistakes are part of learning. Give it another try.",
            "That's okay—every bug you fix makes you better.");
    private final List<String> completionMessages = Arrays.asList(
            "Another quiz completed! Amazing work!",
            "You finished strong! Take a moment to celebrate.",
            "Great work completing that quiz!");
    private final List<String> timeMessages = Arrays.asList(
            "Time ran out. Take a breath and try another round.",
            "The clock got you this time—your practice still counts!");
    private final List<String> thinkingMessages = Arrays.asList(
            "Take your time and think it through.",
            "Read the question carefully—you've got this!",
            "Every coding challenge is a chance to learn.");
    private final List<String> challengingMessages = Arrays.asList(
            "This one's a puzzle—work through it one step at a time.",
            "Think carefully about the answer before you choose.",
            "Take your time with this challenge. You can solve it!");

    private MascotType mascotType = MascotType.MALE;
    private Expression expression = Expression.NORMAL;
    private Animation animation = Animation.NONE;
    private String[] animationFrames = new String[0];
    private int animationFrameIndex;
    private long nextBlinkTime;
    private long nextIdleMovementTime;
    private String previousMessage;
    private boolean active;
    private long expressionUntil;
    private int imageSize = DEFAULT_IMAGE_SIZE;
    private int messageWidth = 210;
    private String imagePosition = BorderLayout.WEST;
    private boolean stackedLayout;
    private boolean balancedColumns;
    private boolean selectorInMessageColumn = true;
    private double mascotColumnRatio = 0.4;
    private boolean messageBubbleVisible;
    private Color messageBubbleColor = Theme.PALE_LIME;
    private boolean pendingCelebration;
    private ActionListener mascotTypeChangeListener;

    public StudyBuddy() {
        setOpaque(false);
        setLayout(new BorderLayout(12, 0));
        setBorder(new EmptyBorder(6, 8, 6, 8));

        mascotImage.setPreferredSize(new Dimension(imageSize, imageSize));
        mascotImage.setHorizontalAlignment(SwingConstants.CENTER);
        mascotColumn.setOpaque(false);
        mascotColumn.add(mascotImage);

        messagePanel.setOpaque(false);
        messageLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 14));
        messageLabel.setForeground(Theme.TEXT_DARK);
        messagePanel.add(messageLabel, BorderLayout.CENTER);

        messageColumn.setOpaque(false);
        messageColumn.setLayout(new BoxLayout(messageColumn, BoxLayout.Y_AXIS));
        messageColumn.setAlignmentX(Component.LEFT_ALIGNMENT);
        messagePanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        selectorButtons.setOpaque(false);
        ButtonGroup mascotTypeGroup = new ButtonGroup();
        for (MascotType type : MascotType.values()) {
            JToggleButton button = new JToggleButton(type.toString());
            button.setFont(new Font(Theme.UI_FONT, Font.BOLD, 11));
            button.setPreferredSize(new Dimension(64, 26));
            button.setMargin(new Insets(3, 7, 3, 7));
            button.setFocusPainted(false);
            button.setCursor(new Cursor(Cursor.HAND_CURSOR));
            button.setBorder(BorderFactory.createLineBorder(Theme.DEEP_TEAL));
            button.addActionListener(event -> {
                if (button.isSelected() && type != mascotType) {
                    mascotType = type;
                    animation = Animation.NONE;
                    animationFrames = new String[0];
                    updateImage();
                    updateMascotTypeButtons();
                    if (mascotTypeChangeListener != null) {
                        mascotTypeChangeListener.actionPerformed(event);
                    }
                }
            });
            mascotTypeButtons.put(type, button);
            mascotTypeGroup.add(button);
            selectorButtons.add(button);
        }
        updateMascotTypeButtons();
        controlsPanel.setOpaque(false);
        controlsPanel.setLayout(new BoxLayout(controlsPanel, BoxLayout.Y_AXIS));
        selectorPrompt.setFont(new Font(Theme.UI_FONT, Font.BOLD, 10));
        selectorPrompt.setForeground(Theme.BRIGHT_LIME);
        selectorPrompt.setAlignmentX(Component.CENTER_ALIGNMENT);
        selectorButtons.setAlignmentX(Component.CENTER_ALIGNMENT);
        controlsPanel.add(selectorPrompt);
        controlsPanel.add(Box.createVerticalStrut(3));
        controlsPanel.add(selectorButtons);
        controlsPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        messageColumn.add(messagePanel);
        messageColumn.add(Box.createVerticalStrut(8));
        messageColumn.add(controlsPanel);
        rebuildHorizontalLayout();

        animationTimer = new Timer(ANIMATION_INTERVAL_MS, event -> advanceAnimation());
        animationTimer.setCoalesce(true);
        setMessage(greetings.get(0));
        updateImage();
    }

    public void setMascotType(MascotType selectedType) {
        if (selectedType == null) {
            throw new IllegalArgumentException("Mascot type cannot be null.");
        }
        if (selectedType == mascotType) {
            return;
        }
        mascotType = selectedType;
        updateMascotTypeButtons();
        animation = Animation.NONE;
        animationFrames = new String[0];
        animationTimer.setDelay(ANIMATION_INTERVAL_MS);
        updateImage();
    }

    public MascotType getMascotType() {
        return mascotType;
    }

    public void setImageSize(int size) {
        if (size < 64 || size > 320) {
            throw new IllegalArgumentException("Mascot image size must be from 64 to 320 pixels.");
        }
        if (imageSize == size) {
            return;
        }
        imageSize = size;
        mascotImage.setPreferredSize(new Dimension(size, size));
        updateImage();
        revalidate();
    }

    public void setImageOnRight(boolean imageOnRight) {
        String nextPosition = imageOnRight ? BorderLayout.EAST : BorderLayout.WEST;
        if (imagePosition.equals(nextPosition)) {
            return;
        }
        if (stackedLayout) {
            imagePosition = nextPosition;
            return;
        }
        imagePosition = nextPosition;
        rebuildHorizontalLayout();
        revalidate();
        repaint();
    }

    public void setBalancedColumns(boolean balanced) {
        if (balancedColumns == balanced) {
            return;
        }
        balancedColumns = balanced;
        if (!stackedLayout) {
            rebuildHorizontalLayout();
            revalidate();
            repaint();
        }
    }

    public void setMascotColumnRatio(double ratio) {
        if (ratio <= 0.0 || ratio >= 1.0) {
            throw new IllegalArgumentException("Mascot column ratio must be between 0 and 1.");
        }
        if (mascotColumnRatio == ratio) {
            return;
        }
        mascotColumnRatio = ratio;
        if (balancedColumns && !stackedLayout) {
            rebuildHorizontalLayout();
            revalidate();
            repaint();
        }
    }

    public JPanel getMascotTypeControls() {
        return controlsPanel;
    }

    public void setSelectorInMessageColumn(boolean inMessageColumn) {
        if (selectorInMessageColumn == inMessageColumn) {
            return;
        }
        selectorInMessageColumn = inMessageColumn;
        if (stackedLayout) {
            removeAll();
            buildStackedLayoutComponents();
        } else {
            rebuildHorizontalLayout();
        }
        revalidate();
        repaint();
    }

    public void setStackedLayout(boolean stacked) {
        if (stackedLayout == stacked) {
            return;
        }
        stackedLayout = stacked;
        removeAll();
        if (stackedLayout) {
            messageColumn.removeAll();
            messagePanel.removeAll();
            messagePanel.setLayout(new BorderLayout());
            messagePanel.add(messageLabel, BorderLayout.CENTER);
            messageLabel.setHorizontalAlignment(SwingConstants.CENTER);
            buildStackedLayoutComponents();
        } else {
            messagePanel.removeAll();
            messagePanel.setLayout(new BorderLayout(0, 8));
            messageLabel.setHorizontalAlignment(SwingConstants.LEADING);
            messagePanel.add(messageLabel, BorderLayout.CENTER);
            rebuildHorizontalLayout();
        }
        revalidate();
        repaint();
    }

    public void setMessageWidth(int width) {
        if (width < 80 || width > 420) {
            throw new IllegalArgumentException("Mascot message width must be from 80 to 420 pixels.");
        }
        if (messageWidth == width) {
            return;
        }
        messageWidth = width;
        refreshMessage();
        if (balancedColumns && !stackedLayout) {
            rebuildHorizontalLayout();
        }
        revalidate();
    }

    public void setMessageForeground(Color color) {
        if (color == null) {
            throw new IllegalArgumentException("Mascot message color cannot be null.");
        }
        messageLabel.setForeground(color);
    }

    public void setMessageBubble(boolean visible) {
        messageBubbleVisible = visible;
        messagePanel.setBorder(visible
                ? new EmptyBorder(8, 11, 8, 11)
                : new EmptyBorder(0, 0, 0, 0));
        refreshMessage();
        messagePanel.repaint();
    }

    public void setMessageBubbleColor(Color color) {
        if (color == null) {
            throw new IllegalArgumentException("Message bubble color cannot be null.");
        }
        messageBubbleColor = color;
        messagePanel.repaint();
    }

    public void setSelectorPromptVisible(boolean visible) {
        selectorPrompt.setVisible(visible);
        controlsPanel.revalidate();
    }

    public void setMascotTypeSelectorVisible(boolean visible) {
        controlsPanel.setVisible(visible);
        if (stackedLayout) {
            removeAll();
            buildStackedLayoutComponents();
        } else {
            rebuildHorizontalLayout();
        }
        revalidate();
    }

    public void setMascotTypeChangeListener(ActionListener listener) {
        mascotTypeChangeListener = listener;
    }

    public void setActive(boolean isActive) {
        if (active == isActive) {
            return;
        }
        active = isActive;
        if (active) {
            boolean preserveReaction = expression != Expression.NORMAL
                    && (pendingCelebration
                    || System.currentTimeMillis() < expressionUntil);
            if (!preserveReaction) {
                expression = Expression.NORMAL;
                updateImage();
                setMessage(nextMessage(greetings));
            }
            if (pendingCelebration && animation == Animation.NONE) {
                startAnimation(Animation.BOUNCE);
            } else if (pendingCelebration) {
                animationTimer.setDelay(ANIMATION_INTERVAL_MS);
            } else if (preserveReaction && animation != Animation.NONE) {
                animationTimer.setDelay(ANIMATION_INTERVAL_MS);
            } else {
                startAnimation(Animation.WAVE);
            }
            nextIdleMovementTime = System.currentTimeMillis() + 5000;
            nextBlinkTime = System.currentTimeMillis() + 4500;
            animationTimer.start();
        } else {
            animationTimer.stop();
            animation = Animation.NONE;
            animationTimer.setDelay(ANIMATION_INTERVAL_MS);
            updateImage();
        }
    }

    public void react(Reaction reaction) {
        if (reaction == null) {
            throw new IllegalArgumentException("Reaction cannot be null.");
        }
        pendingCelebration = false;
        switch (reaction) {
            case QUESTION_PRESENTED:
                setExpression(Expression.THINKING);
                setMessage(nextMessage(thinkingMessages));
                break;
            case CHALLENGING_QUESTION:
                setExpression(Expression.CONFUSED);
                setMessage(nextMessage(challengingMessages));
                break;
            case CORRECT_ANSWER:
                setExpression(Expression.HAPPY);
                setMessage(nextMessage(encouragingMessages));
                startAnimation(Animation.BOUNCE);
                break;
            case INCORRECT_ANSWER:
                setExpression(Expression.THINKING);
                setMessage(nextMessage(retryMessages));
                startAnimation(Animation.THINKING);
                break;
            case QUIZ_COMPLETED:
                setExpression(Expression.EXCITED);
                setMessage(nextMessage(completionMessages));
                startAnimation(Animation.BOUNCE);
                break;
            case TIME_EXPIRED:
                setExpression(Expression.SAD);
                setMessage(nextMessage(timeMessages));
                break;
            default:
                throw new IllegalArgumentException("Unsupported mascot reaction: " + reaction);
        }
    }

    public void showAchievementCelebration(String achievementName) {
        if (achievementName == null || achievementName.trim().isEmpty()) {
            throw new IllegalArgumentException("Achievement name cannot be empty.");
        }
        pendingCelebration = true;
        setExpression(Expression.EXCITED);
        setMessage("Congratulations! You unlocked " + achievementName + "!");
        startAnimation(Animation.BOUNCE);
    }

    public void setMotivationalMessage(String message) {
        if (message == null || message.trim().isEmpty()) {
            throw new IllegalArgumentException("Mascot message cannot be empty.");
        }
        setMessage(message);
    }

    private void setExpression(Expression nextExpression) {
        expression = nextExpression;
        expressionUntil = System.currentTimeMillis() + 3000;
        if (animation == Animation.NONE) {
            updateImage();
        }
    }

    private void setMessage(String message) {
        previousMessage = message;
        refreshMessage();
    }

    private void refreshMessage() {
        String message = previousMessage == null ? "" : previousMessage;
        messageLabel.setText("<html><div style='width:" + messageWidth + "px;'>"
                + message + "</div></html>");
        if (messageBubbleVisible) {
            Dimension preferredSize = messagePanel.getPreferredSize();
            Dimension labelSize = messageLabel.getPreferredSize();
            messageLabel.setPreferredSize(new Dimension(messageWidth, labelSize.height));
            int bubbleWidth = messageWidth + 22;
            int bubbleHeight = labelSize.height + 16;
            messagePanel.setPreferredSize(new Dimension(bubbleWidth, bubbleHeight));
            messagePanel.setMaximumSize(new Dimension(bubbleWidth, bubbleHeight));
            messagePanel.setMinimumSize(new Dimension(
                    Math.min(bubbleWidth, preferredSize.width),
                    Math.min(bubbleHeight, preferredSize.height)));
        } else {
            messageLabel.setPreferredSize(null);
            messagePanel.setPreferredSize(null);
            messagePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
            messagePanel.setMinimumSize(new Dimension(0, 0));
        }
        messageColumn.revalidate();
        messageColumn.repaint();
    }

    private void buildStackedLayoutComponents() {
        messagePanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        controlsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        mascotImage.setAlignmentX(Component.CENTER_ALIGNMENT);
        messageColumn.setAlignmentX(Component.CENTER_ALIGNMENT);
        messageColumn.setLayout(new BoxLayout(messageColumn, BoxLayout.Y_AXIS));
        messageColumn.add(messagePanel);
        if (controlsPanel.isVisible() && selectorInMessageColumn) {
            messageColumn.add(Box.createVerticalStrut(8));
            messageColumn.add(controlsPanel);
        }
        add(Box.createVerticalGlue());
        add(mascotImage);
        add(Box.createVerticalStrut(8));
        add(messageColumn);
        add(Box.createVerticalGlue());
    }

    private void rebuildHorizontalLayout() {
        removeAll();
        messageColumn.removeAll();
        messageColumn.setLayout(new BoxLayout(messageColumn, BoxLayout.Y_AXIS));
        messageColumn.setAlignmentX(Component.LEFT_ALIGNMENT);
        messagePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        messageColumn.add(messagePanel);
        if (controlsPanel.isVisible() && selectorInMessageColumn) {
            messageColumn.add(Box.createVerticalStrut(8));
            messageColumn.add(controlsPanel);
        }

        if (balancedColumns) {
            setLayout(new GridBagLayout());
            mascotColumn.removeAll();
            mascotColumn.add(mascotImage);
            GridBagConstraints mascotConstraints = new GridBagConstraints();
            mascotConstraints.gridx = imagePosition.equals(BorderLayout.EAST) ? 1 : 0;
            mascotConstraints.gridy = 0;
            mascotConstraints.weightx = mascotColumnRatio;
            mascotConstraints.weighty = 1.0;
            mascotConstraints.fill = GridBagConstraints.BOTH;
            mascotConstraints.anchor = GridBagConstraints.CENTER;
            mascotConstraints.insets = new Insets(0, 0, 0, 8);

            GridBagConstraints messageConstraints = new GridBagConstraints();
            messageConstraints.gridx = imagePosition.equals(BorderLayout.EAST) ? 0 : 1;
            messageConstraints.gridy = 0;
            messageConstraints.weightx = 1.0 - mascotColumnRatio;
            messageConstraints.weighty = 1.0;
            messageConstraints.fill = GridBagConstraints.HORIZONTAL;
            messageConstraints.anchor = GridBagConstraints.WEST;
            messageConstraints.insets = new Insets(0, 4, 0, 4);

            add(mascotColumn, mascotConstraints);
            add(messageColumn, messageConstraints);
        } else {
            setLayout(new BorderLayout(12, 0));
            mascotColumn.remove(mascotImage);
            add(mascotImage, imagePosition);
            add(messageColumn, BorderLayout.CENTER);
        }
    }

    private void updateMascotTypeButtons() {
        for (Map.Entry<MascotType, JToggleButton> entry : mascotTypeButtons.entrySet()) {
            boolean selected = entry.getKey() == mascotType;
            JToggleButton button = entry.getValue();
            button.setSelected(selected);
            button.setBackground(selected ? Theme.BRIGHT_LIME : Theme.PALE_LIME);
            button.setForeground(Theme.TEXT_DARK);
            button.setOpaque(true);
        }
    }

    private String nextMessage(List<String> messages) {
        int firstIndex = (int) (Math.random() * messages.size());
        for (int offset = 0; offset < messages.size(); offset++) {
            String candidate = messages.get((firstIndex + offset) % messages.size());
            if (!candidate.equals(previousMessage)) {
                return candidate;
            }
        }
        return messages.get(firstIndex);
    }

    private void startAnimation(Animation nextAnimation) {
        animation = nextAnimation;
        animationFrameIndex = 0;
        animationTimer.setDelay(nextAnimation == Animation.BREATHING
                ? BREATHING_INTERVAL_MS : ANIMATION_INTERVAL_MS);
        switch (nextAnimation) {
            case BLINK:
                animationFrames = getFramePaths("Blink 1", "Blink 2");
                break;
            case WAVE:
                animationFrames = getFramePaths("Wave 1", "Wave 2");
                break;
            case BOUNCE:
            case BREATHING:
                animationFrames = getFramePaths("Bounce 1", "Bounce 2");
                break;
            case THINKING:
                animationFrames = new String[]{
                        getImagePath("Thinking"),
                        getImagePath("Confused"),
                        getImagePath("Thinking")
                };
                break;
            default:
                animationFrames = new String[0];
                animation = Animation.NONE;
                animationTimer.setDelay(ANIMATION_INTERVAL_MS);
                break;
        }
        if (animationFrames.length == 0) {
            updateImage();
        } else {
            updateImage(animationFrames[0]);
        }
    }

    private String[] getFramePaths(String firstFrame, String secondFrame) {
        return new String[]{
                getImagePath(firstFrame),
                getImagePath(secondFrame),
                getImagePath(firstFrame)
        };
    }

    private void advanceAnimation() {
        if (!active) {
            animationTimer.stop();
            return;
        }
        if (animation != Animation.NONE) {
            animationFrameIndex++;
            if (animationFrameIndex >= animationFrames.length) {
                boolean completedCelebration = pendingCelebration;
                animation = Animation.NONE;
                animationFrames = new String[0];
                pendingCelebration = false;
                animationTimer.setDelay(ANIMATION_INTERVAL_MS);
                updateImage();
                long now = System.currentTimeMillis();
                nextBlinkTime = now + 4500;
                nextIdleMovementTime = now + (completedCelebration ? 5000 : 6500);
            } else {
                updateImage(animationFrames[animationFrameIndex]);
            }
            return;
        }
        if (expression != Expression.NORMAL
                && System.currentTimeMillis() >= expressionUntil) {
            expression = Expression.NORMAL;
            updateImage();
        }
        long now = System.currentTimeMillis();
        if (now >= nextBlinkTime) {
            startAnimation(Animation.BLINK);
        } else if (now >= nextIdleMovementTime) {
            startAnimation(Animation.BREATHING);
        }
    }

    private void updateImage() {
        updateImage(getImagePath(getExpressionFileName()));
    }

    private void updateImage(String imagePath) {
        String cacheKey = imagePath + "|" + imageSize;
        ImageIcon icon = imageCache.get(cacheKey);
        if (icon == null) {
            icon = Theme.loadAssetIcon(imagePath, imageSize, imageSize);
            if (icon != null) {
                imageCache.put(cacheKey, icon);
            }
        }
        mascotImage.setIcon(icon);
        mascotImage.setText(icon == null ? "Mascot unavailable" : "");
    }

    private String getImagePath(String frameName) {
        String expressionFileName = frameName;
        if (mascotType == MascotType.FEMALE && "sad".equals(frameName)) {
            expressionFileName = "Sad";
        }
        String fileName = expressionFileName
                + (mascotType == MascotType.MALE ? " M.png" : ".png");
        return new File("assets")
                .toPath()
                .resolve("mascot")
                .resolve(mascotType.folderName)
                .resolve(fileName)
                .toString();
    }

    private String getExpressionFileName() {
        switch (expression) {
            case HAPPY:
                return "Happy";
            case EXCITED:
                return "Excited";
            case SAD:
                return "sad";
            case THINKING:
                return "Thinking";
            case CONFUSED:
                return "Confused";
            case NORMAL:
            default:
                return "normal";
        }
    }
}
