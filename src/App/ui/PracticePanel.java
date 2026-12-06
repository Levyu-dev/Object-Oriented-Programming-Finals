package App.ui;

import App.controller.ApplicationController;
import App.model.QuizQuestionBank;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class PracticePanel extends BaseScreen {
    private final List<JButton> modeButtons = new ArrayList<>();
    private final JTextField countField = new JTextField("3");
    private final JComboBox<String> difficultyBox =
            new JComboBox<>(new String[]{"Easy", "Medium", "Hard"});
    private final JLabel questionCountLabel = new JLabel();
    private final JButton startButton = Theme.createPrimaryButton("START PRACTICE");
    private String selectedTopic;

    public PracticePanel(ApplicationController controller) {
        super(controller);
        setLayout(new BorderLayout(10, 10));
        setBackground(Theme.PALE_LIME);
        setBorder(new EmptyBorder(14, 16, 14, 16));

        JLabel header = new JLabel("Quick Practice");
        header.setIcon(Theme.loadNamedIcon("practice", 22, 22, Theme.DEEP_TEAL));
        header.setIconTextGap(8);
        header.setFont(new Font(Theme.UI_FONT, Font.BOLD, 20));
        header.setForeground(Theme.TEXT_DARK);

        JPanel practiceContent = new JPanel();
        practiceContent.setLayout(new BoxLayout(practiceContent, BoxLayout.Y_AXIS));
        practiceContent.setBackground(Theme.PALE_LIME);
        header.setHorizontalAlignment(SwingConstants.CENTER);
        header.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel topicLabel = new JLabel("Choose a topic:");
        topicLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 13));
        topicLabel.setForeground(Theme.TEXT_DARK);
        topicLabel.setHorizontalAlignment(SwingConstants.CENTER);
        topicLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel topicGrid = new JPanel(new GridLayout(4, 2, 15, 10));
        topicGrid.setBackground(Theme.PALE_LIME);
        topicGrid.setAlignmentX(Component.CENTER_ALIGNMENT);
        topicGrid.setMaximumSize(new Dimension(620, 205));
        topicGrid.setPreferredSize(new Dimension(620, 205));

        List<String> topics = QuizQuestionBank.getQuickPracticeTopics();
        List<JButton> topicButtons = new ArrayList<>();
        selectedTopic = topics.get(0);
        questionCountLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 12));
        questionCountLabel.setForeground(Theme.TEXT_DARK);
        questionCountLabel.setHorizontalAlignment(SwingConstants.CENTER);
        questionCountLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        Theme.styleTextField(countField);
        countField.setHorizontalAlignment(SwingConstants.CENTER);
        Dimension countFieldSize = countField.getPreferredSize();
        countField.setPreferredSize(new Dimension(countFieldSize.width, 40));
        countField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        countField.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel difficultyLabel = new JLabel("Difficulty:");
        difficultyLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 12));
        difficultyLabel.setForeground(Theme.TEXT_DARK);
        difficultyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        Theme.styleComboBox(difficultyBox);
        difficultyBox.setPreferredSize(new Dimension(0, 46));
        difficultyBox.setMinimumSize(new Dimension(0, 46));
        difficultyBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        difficultyBox.setAlignmentX(Component.CENTER_ALIGNMENT);
        Runnable updatePracticeOptions = () -> {
            String difficulty = (String) difficultyBox.getSelectedItem();
            int available = QuizQuestionBank.getQuickPracticeQuestionCount(
                    selectedTopic, difficulty);
            questionCountLabel.setText(formatQuestionCount(selectedTopic, difficulty));
            int suggested = available;
            if ("Easy".equals(difficulty)) {
                suggested = 3;
            } else if ("Medium".equals(difficulty)) {
                suggested = 5;
            }
            countField.setText(Integer.toString(Math.min(suggested, available)));
        };
        difficultyBox.addActionListener(event -> updatePracticeOptions.run());

        for (String topic : topics) {
            JButton topicButton = Theme.createPrimaryButton(topic);
            topicButton.setPreferredSize(new Dimension(0, 42));
            topicButtons.add(topicButton);
            if (topic.equals(selectedTopic)) {
                topicButton.setBackground(Theme.BRIGHT_LIME);
                topicButton.setForeground(Theme.TEXT_DARK);
            }
            topicButton.addActionListener(event -> {
                selectedTopic = topic;
                for (JButton button : topicButtons) {
                    button.setBackground(Theme.DEEP_TEAL);
                    button.setForeground(Theme.WHITE);
                }
                topicButton.setBackground(Theme.BRIGHT_LIME);
                topicButton.setForeground(Theme.TEXT_DARK);
                updatePracticeOptions.run();
            });
            topicGrid.add(topicButton);
        }

        updatePracticeOptions.run();
        int controlHorizontalInset = 12;
        JPanel optionsCard = Theme.createRoundedCard(
                Theme.SOFT_LIME_CARD, 10);
        optionsCard.setLayout(new BoxLayout(optionsCard, BoxLayout.Y_AXIS));
        optionsCard.setAlignmentX(Component.CENTER_ALIGNMENT);
        optionsCard.add(questionCountLabel);
        optionsCard.add(Box.createVerticalStrut(5));
        optionsCard.add(difficultyLabel);
        optionsCard.add(Box.createVerticalStrut(3));
        optionsCard.add(difficultyBox);
        optionsCard.add(Box.createVerticalStrut(6));
        optionsCard.add(countField);
        optionsCard.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, optionsCard.getPreferredSize().height + 16));

        JPanel topicGridContainer = new JPanel(new BorderLayout());
        topicGridContainer.setOpaque(false);
        topicGridContainer.setBorder(
                new EmptyBorder(0, controlHorizontalInset, 0, controlHorizontalInset));
        topicGridContainer.setAlignmentX(Component.CENTER_ALIGNMENT);
        topicGridContainer.add(topicGrid, BorderLayout.CENTER);
        topicGridContainer.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, topicGridContainer.getPreferredSize().height));

        startButton.setPreferredSize(new Dimension(0, 44));
        startButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        startButton.addActionListener(event -> startPractice());

        JPanel startButtonContainer = new JPanel(new BorderLayout());
        startButtonContainer.setOpaque(false);
        startButtonContainer.setBorder(
                new EmptyBorder(0, controlHorizontalInset, 0, controlHorizontalInset));
        startButtonContainer.setAlignmentX(Component.CENTER_ALIGNMENT);
        startButtonContainer.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        startButtonContainer.add(startButton, BorderLayout.CENTER);

        JPanel gameModesSection = new JPanel();
        gameModesSection.setOpaque(false);
        gameModesSection.setLayout(new BoxLayout(gameModesSection, BoxLayout.Y_AXIS));
        gameModesSection.setAlignmentX(Component.CENTER_ALIGNMENT);
        gameModesSection.setMaximumSize(new Dimension(Integer.MAX_VALUE, 270));
        JLabel modesLabel = new JLabel("GAME MODES", SwingConstants.CENTER);
        modesLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 20));
        modesLabel.setForeground(Theme.TEXT_DARK);
        modesLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        JPanel modeButtonsPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        modeButtonsPanel.setBackground(Theme.PALE_LIME);
        modeButtonsPanel.setPreferredSize(new Dimension(0, 240));
        modeButtonsPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 240));
        String[] modes = {"Practice", "Timed Quiz", "Final Boss", "Party Mode"};
        String[] descriptions = {"Own pace", "Beat clock", "Big test", "With friends"};
        for (String mode : modes) {
            int modeIndex = modeButtons.size();
            JButton modeButton = Theme.createPrimaryButton(
                    "<html><center><b>" + mode + "</b><br><small>"
                            + descriptions[modeIndex] + "</small></center></html>");
            modeButton.setFont(new Font(Theme.UI_FONT, Font.BOLD, 15));
            modeButtons.add(modeButton);
            modeButton.addActionListener(event -> startGameMode(mode));
            modeButtonsPanel.add(modeButton);
        }
        highlightMode("Practice");
        gameModesSection.add(modesLabel);
        gameModesSection.add(Box.createVerticalStrut(6));
        gameModesSection.add(modeButtonsPanel);

        practiceContent.add(header);
        practiceContent.add(Box.createVerticalStrut(10));
        practiceContent.add(topicLabel);
        practiceContent.add(Box.createVerticalStrut(8));
        practiceContent.add(topicGridContainer);
        practiceContent.add(Box.createVerticalStrut(8));
        practiceContent.add(optionsCard);
        practiceContent.add(Box.createVerticalStrut(8));
        practiceContent.add(startButtonContainer);
        practiceContent.add(Box.createVerticalStrut(12));
        practiceContent.add(gameModesSection);
        practiceContent.setMaximumSize(new Dimension(700, Integer.MAX_VALUE));
        JPanel centeredContent = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        centeredContent.setOpaque(false);
        centeredContent.add(practiceContent);
        add(centeredContent, BorderLayout.NORTH);
    }

    public void highlightMode(String mode) {
        if (!"Practice".equals(mode)
                && !"Timed Quiz".equals(mode)
                && !"Final Boss".equals(mode)
                && !"Party Mode".equals(mode)) {
            throw new IllegalArgumentException("Unknown game mode: " + mode);
        }
        for (JButton button : modeButtons) {
            button.setBackground(Theme.DEEP_TEAL);
            button.setForeground(Theme.WHITE);
        }
    }

    private void startPractice() {
        int questionCount;
        try {
            questionCount = Integer.parseInt(countField.getText().trim());
        } catch (NumberFormatException exception) {
            controller.showError("Please type a valid number!");
            return;
        }
        if (questionCount < 1) {
            controller.showError("Enter a question count of at least 1.");
            return;
        }

        String difficulty = (String) difficultyBox.getSelectedItem();
        int available = QuizQuestionBank.getQuickPracticeQuestionCount(
                selectedTopic, difficulty);
        if (questionCount > available) {
            controller.showError("Enter a number from 1 to " + available + ".");
            return;
        }
        controller.launchQuickPractice(selectedTopic, questionCount, difficulty);
    }

    private void startGameMode(String mode) {
        if ("Practice".equals(mode)) {
            startPractice();
            return;
        }

        int questionCount;
        try {
            questionCount = Integer.parseInt(countField.getText().trim());
        } catch (NumberFormatException exception) {
            controller.showError("Please type a valid number!");
            return;
        }
        if (questionCount < 1) {
            controller.showError("Enter a question count of at least 1.");
            return;
        }
        int available = QuizQuestionBank.getGameModeQuestionCount();
        if (questionCount > available) {
            controller.showError("Enter a number from 1 to " + available + ".");
            return;
        }

        if ("Timed Quiz".equals(mode)) {
            controller.launchTimedQuiz(questionCount);
        } else if ("Final Boss".equals(mode)) {
            controller.launchFinalBossQuiz(questionCount);
        } else if ("Party Mode".equals(mode)) {
            controller.launchPartyQuiz(questionCount);
        }
    }

    private String formatQuestionCount(String topic, String difficulty) {
        return "Questions (1-"
                + QuizQuestionBank.getQuickPracticeQuestionCount(topic, difficulty)
                + " for " + difficulty + "):";
    }

    @Override
    public void refresh() {
        revalidate();
        repaint();
    }
}
