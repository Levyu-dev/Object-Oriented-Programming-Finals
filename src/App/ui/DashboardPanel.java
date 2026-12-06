package App.ui;

import App.controller.ApplicationController;
import App.model.UserSession;
import Mascot.StudyBuddy;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.List;

public class DashboardPanel extends BaseScreen {
    private JLabel welcomeLabel;
    private JLabel xpLabel;
    private JProgressBar xpBar;
    private JLabel continueTitleLabel;
    private JProgressBar continueProgress;
    private JButton continueCourseButton;
    private JPanel continuePanel;
    private JLabel accuracyLabel;
    private JLabel quizzesLabel;
    private JLabel streakLabel;
    private JButton studyBuddyButton;
    private JLabel recentActivityLabel;
    private final StudyBuddy studyBuddy = new StudyBuddy("StudyBuddy", "female");
    private String buddyBaseExpression = "thinking";

    public DashboardPanel(ApplicationController controller) {
        super(controller);
        setLayout(new BorderLayout(8, 6));
        setBackground(Theme.PALE_LIME);
        setBorder(new EmptyBorder(10, 12, 10, 12));

        JPanel topBox = new JPanel();
        topBox.setLayout(new BoxLayout(topBox, BoxLayout.Y_AXIS));
        topBox.setBackground(Theme.PALE_LIME);

        welcomeLabel = new JLabel("Welcome!");
        welcomeLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 20));
        welcomeLabel.setForeground(Theme.TEXT_DARK);
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        welcomeLabel.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));

        JPanel xpPanel = Theme.createRoundedCard(Theme.DEEP_TEAL, 12);
        xpPanel.setLayout(new BorderLayout(6, 6));
        xpPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        xpPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 62));
        xpPanel.setPreferredSize(new Dimension(0, 62));
        xpPanel.setBorder(new EmptyBorder(8, 0, 8, 0));

        xpLabel = new JLabel("Level 1 - 0 XP");
        xpLabel.setForeground(Theme.BRIGHT_LIME);
        xpLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 13));
        xpBar = Theme.createProgressBar(0, 2000, Theme.BRIGHT_LIME, new Color(0, 50, 58));
        xpPanel.add(xpLabel, BorderLayout.NORTH);
        xpPanel.add(xpBar, BorderLayout.CENTER);

        continuePanel = Theme.createRoundedCard(Theme.SOFT_LIME_CARD, 12);
        continuePanel.setLayout(new BorderLayout(8, 4));
        continuePanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        continuePanel.setVisible(false);
        continuePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 92));
        continuePanel.setPreferredSize(new Dimension(0, 92));
        continuePanel.setBorder(new EmptyBorder(6, 0, 6, 0));

        continueTitleLabel = new JLabel("Continue OOP Basics Roadmap");
        continueTitleLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 13));
        continueTitleLabel.setForeground(Theme.TEXT_DARK);

        continueProgress = Theme.createProgressBar(
                0, 10, Theme.DEEP_TEAL, Theme.WHITE);

        continueCourseButton = Theme.createPrimaryButton("Continue Course");
        continueCourseButton.setPreferredSize(new Dimension(0, 34));
        continueCourseButton.addActionListener(event -> {
            UserSession userSession = controller.getSession();
            String courseName = userSession.getDashboardCourse();
            if (courseName != null) controller.showStudentScreen("COURSES");
        });

        continuePanel.add(continueTitleLabel, BorderLayout.NORTH);
        continuePanel.add(continueProgress, BorderLayout.CENTER);
        continuePanel.add(continueCourseButton, BorderLayout.SOUTH);

        topBox.add(welcomeLabel);
        topBox.add(Box.createVerticalStrut(5));
        topBox.add(xpPanel);
        topBox.add(Box.createVerticalStrut(5));
        topBox.add(continuePanel);
        topBox.add(Box.createVerticalStrut(5));

        JPanel statsGrid = new JPanel(new GridLayout(1, 3, 8, 0));
        statsGrid.setBackground(Theme.PALE_LIME);
        statsGrid.setMaximumSize(new Dimension(Integer.MAX_VALUE, 64));
        statsGrid.setPreferredSize(new Dimension(0, 64));
        statsGrid.setAlignmentX(Component.CENTER_ALIGNMENT);
        accuracyLabel = new JLabel();
        quizzesLabel = new JLabel();
        streakLabel = new JLabel();
        statsGrid.add(createStatCard("Accuracy", accuracyLabel));
        statsGrid.add(createStatCard("Quizzes", quizzesLabel));
        statsGrid.add(createStatCard("Day streak", streakLabel));
        topBox.add(statsGrid);
        topBox.add(Box.createVerticalStrut(4));
        recentActivityLabel = new JLabel();
        recentActivityLabel.setFont(new Font(Theme.UI_FONT, Font.PLAIN, 11));
        recentActivityLabel.setForeground(Theme.TEXT_DARK);
        recentActivityLabel.setHorizontalAlignment(SwingConstants.CENTER);
        recentActivityLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        recentActivityLabel.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        topBox.add(recentActivityLabel);

        GridLayout buttonLayout = new GridLayout(1, 4, 6, 0);
        JPanel activityButtonGrid = new JPanel(buttonLayout);
        activityButtonGrid.setBackground(Theme.PALE_LIME);
        activityButtonGrid.setPreferredSize(new Dimension(0, 100));
        activityButtonGrid.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

        JButton practiceButton = Theme.createPrimaryButton("<html><center><b>Practice</b><br><small>Own pace</small></center></html>");
        practiceButton.addActionListener(event -> controller.showStudentScreen("PRACTICE"));

        JButton timedQuizButton = Theme.createPrimaryButton("<html><center><b>Timed Quiz</b><br><small>Beat clock</small></center></html>");
        timedQuizButton.addActionListener(event -> controller.launchTimedQuiz(5));

        JButton finalBossButton = Theme.createPrimaryButton("<html><center><b>Final Boss</b><br><small>Big test</small></center></html>");
        finalBossButton.addActionListener(event -> controller.launchFinalBossQuiz(10));

        JButton partyModeButton = Theme.createPrimaryButton("<html><center><b>Party Mode</b><br><small>With friends</small></center></html>");
        partyModeButton.addActionListener(event -> controller.launchPartyQuiz(5));

        activityButtonGrid.add(practiceButton);
        activityButtonGrid.add(timedQuizButton);
        activityButtonGrid.add(finalBossButton);
        activityButtonGrid.add(partyModeButton);

        studyBuddyButton = Theme.createWhiteButton("<html><center><b>StudyBuddy:</b> Every bug you fix makes you better!</center></html>");
        studyBuddyButton.setPreferredSize(new Dimension(0, 44));
        studyBuddyButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        studyBuddyButton.setIconTextGap(8);
        studyBuddyButton.setToolTipText("Click to switch StudyBuddy's character");
        studyBuddyButton.addActionListener(event -> toggleBuddyCharacter());

        JPanel studyBuddyPanel = new JPanel(new BorderLayout());
        studyBuddyPanel.setBackground(Theme.PALE_LIME);
        studyBuddyPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        studyBuddyPanel.add(studyBuddyButton, BorderLayout.CENTER);

        JPanel activityArea = new JPanel();
        activityArea.setLayout(new BoxLayout(activityArea, BoxLayout.Y_AXIS));
        activityArea.setBackground(Theme.PALE_LIME);
        activityArea.add(activityButtonGrid);
        activityArea.add(Box.createVerticalStrut(4));
        activityArea.add(studyBuddyPanel);
        activityArea.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent event) {
                int width = activityArea.getWidth();
                if (width <= 0) return;
                boolean narrow = width < 520;
                buttonLayout.setRows(narrow ? 2 : 1);
                buttonLayout.setColumns(narrow ? 2 : 4);
                int height = narrow ? 150 : 96;
                if (activityButtonGrid.getPreferredSize().height != height) {
                    activityButtonGrid.setPreferredSize(new Dimension(0, height));
                    activityButtonGrid.setMaximumSize(new Dimension(Integer.MAX_VALUE, height));
                    activityArea.revalidate();
                }
            }
        });

        add(topBox, BorderLayout.NORTH);
        add(activityArea, BorderLayout.CENTER);

        Timer blinkTimer = new Timer(3600, event -> {
            if (isShowing()) animateBlink();
        });
        blinkTimer.start();
    }

    private JPanel createStatCard(String title, JLabel valueLabel) {
        JPanel card = Theme.createRoundedCard(Theme.DEEP_TEAL, 10);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        valueLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 16));
        valueLabel.setForeground(Theme.WHITE);
        valueLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font(Theme.UI_FONT, Font.PLAIN, 10));
        titleLabel.setForeground(Theme.BRIGHT_LIME);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(valueLabel);
        card.add(titleLabel);
        return card;
    }

    @Override
    public void refresh() {
        UserSession session = controller.getSession();
        UserSession.StudentRecord studentRecord = session.getCurrentStudent();
        int level = (studentRecord.getXp() / 250) + 1;
        welcomeLabel.setText("Hi, @" + studentRecord.getName() + " (" + studentRecord.getSection() + ")");
        xpLabel.setText("Level " + level + " - " + studentRecord.getXp() + " XP");
        xpBar.setValue(Math.min(2000, studentRecord.getXp()));
        accuracyLabel.setText(String.format("%.0f%%", studentRecord.getAccuracy()));
        quizzesLabel.setText(Integer.toString(studentRecord.getCompletedQuizzes()));
        streakLabel.setText(studentRecord.getDayStreak() + " days");

        studyBuddy.setCharacterType(studentRecord.getBuddyCharacterType());
        if (studentRecord.getAccuracy() < 60) {
            buddyBaseExpression = "thinking";
            studyBuddy.showMessage("Practice one topic slowly and review each wrong answer.");
        } else if (studentRecord.getCompletedQuizzes() < 3) {
            buddyBaseExpression = "wave1";
            studyBuddy.showMessage("Try a quick practice set to build confidence.");
        } else if (studentRecord.getDayStreak() > 0) {
            buddyBaseExpression = "excited";
            studyBuddy.showMessage("Keep your streak alive with a 5-question practice.");
        } else {
            buddyBaseExpression = "happy";
            studyBuddy.showMessage("You are improving - complete one lesson today!");
        }
        studyBuddy.setExpression(buddyBaseExpression);
        updateStudyBuddyButton();
        List<String> activity = studentRecord.getRecentActivity();
        recentActivityLabel.setText(activity.isEmpty()
                ? "Recent activity: No activity yet"
                : "<html><b>Recent:</b> " + activity.get(0) + "</html>");

        String courseName = session.getDashboardCourse();
        if (courseName == null) {
            continuePanel.setVisible(false);
            revalidate();
            repaint();
            return;
        }

        int completed = session.getCompletedCourseLessons(courseName);
        int total = session.getCourseCatalog().getLessonCount(courseName);

        continuePanel.setVisible(true);
        continuePanel.getParent().revalidate();

        if (completed >= total) {
            continueTitleLabel.setText("Roadmap Complete: " + courseName + " (" + completed + "/" + total + " lessons)");
            continueCourseButton.setText("VIEW ROADMAP");
        } else {
            continueTitleLabel.setText("Continue: " + courseName + " (" + completed + "/" + total + " lessons)");
            continueCourseButton.setText("CONTINUE ROADMAP");
        }
        continueProgress.setMaximum(total);
        continueProgress.setValue(completed);
    }

    public void reactStudyBuddyToAnswer(boolean correct) {
        studyBuddy.reactToAnswer(correct);
        updateStudyBuddyButton();
    }

    public void reactStudyBuddyToAchievement(String achievementName) {
        studyBuddy.reactToAchievement(achievementName);
        animateFrames("bounce1", "bounce2", "excited");
    }

    private void toggleBuddyCharacter() {
        String characterType = "male".equals(studyBuddy.getCharacterType()) ? "female" : "male";
        controller.getSession().setCurrentBuddyCharacterType(characterType);
        studyBuddy.setCharacterType(characterType);
        studyBuddy.showMessage("Meet your " + characterType + " StudyBuddy!");
        animateFrames("wave1", "wave2", buddyBaseExpression);
    }

    private void updateStudyBuddyButton() {
        studyBuddyButton.setIcon(Theme.loadAssetIcon(studyBuddy.getImagePath(), 32, 32));
        studyBuddyButton.setText("<html><center><b>StudyBuddy:</b> "
                + studyBuddy.getMessage() + "</center></html>");
    }

    private void animateBlink() {
        String expressionToRestore = studyBuddy.getExpression();
        animateFrames("blink1", "blink2", expressionToRestore);
    }

    private void animateFrames(String firstFrame, String secondExpression, String restoreExpression) {
        studyBuddy.setExpression(firstFrame);
        updateStudyBuddyButton();
        Timer secondFrame = new Timer(100, event -> {
            studyBuddy.setExpression(secondExpression);
            updateStudyBuddyButton();
        });
        secondFrame.setRepeats(false);
        secondFrame.start();
        Timer restoreFrame = new Timer(220, event -> {
            studyBuddy.setExpression(restoreExpression);
            updateStudyBuddyButton();
        });
        restoreFrame.setRepeats(false);
        restoreFrame.start();
    }
}
