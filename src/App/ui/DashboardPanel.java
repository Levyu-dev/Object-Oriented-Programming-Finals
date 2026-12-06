package App.ui;

import Mascot.StudyBuddy;
import App.controller.ApplicationController;
import App.model.QuizEvent;
import App.model.UserSession;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class DashboardPanel extends BaseScreen {
    private JLabel welcomeLabel;
    private JLabel xpLabel;
    private JProgressBar xpBar;
    private JLabel continueTitleLabel;
    private JProgressBar continueProgress;
    private JButton continueCourseButton;
    private JPanel continuePanel;
    private StudyBuddy studyBuddy;
    private JPanel welcomePanel;
    private String currentWelcomeText = "Welcome!";

    public DashboardPanel(ApplicationController controller) {
        super(controller);
        setLayout(new BorderLayout(10, 10));
        setBackground(Theme.PALE_LIME);
        setBorder(new EmptyBorder(12, 12, 12, 12));

        JPanel topBox = new JPanel();
        topBox.setLayout(new BoxLayout(topBox, BoxLayout.Y_AXIS));
        topBox.setBackground(Theme.PALE_LIME);

        welcomePanel = Theme.createRoundedCard(Theme.DEEP_TEAL, 14);
        welcomePanel.setLayout(new BorderLayout(12, 0));
        welcomePanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel welcomeDetails = new JPanel();
        welcomeDetails.setOpaque(false);
        welcomeDetails.setLayout(new BoxLayout(welcomeDetails, BoxLayout.Y_AXIS));

        welcomeLabel = new JLabel("Welcome!");
        welcomeLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 20));
        welcomeLabel.setForeground(Theme.WHITE);
        welcomeLabel.setVerticalAlignment(SwingConstants.CENTER);
        welcomeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel yourXpLabel = new JLabel("Your XP");
        yourXpLabel.setIcon(Theme.loadNamedIcon("zap", 18, 18, Theme.BRIGHT_LIME));
        yourXpLabel.setIconTextGap(6);
        yourXpLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 15));
        yourXpLabel.setForeground(Theme.BRIGHT_LIME);
        yourXpLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        studyBuddy = new StudyBuddy();
        studyBuddy.setMascotTypeSelectorVisible(false);
        studyBuddy.setImageSize(155);
        studyBuddy.setImageOnRight(true);
        studyBuddy.setMessageWidth(165);
        studyBuddy.setMessageForeground(Theme.BRIGHT_LIME);
        studyBuddy.setPreferredSize(new Dimension(350, 175));

        xpLabel = new JLabel("Level 1 - 0 XP");
        xpLabel.setForeground(Theme.WHITE);
        xpLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 17));
        xpLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel milestoneLabel = new JLabel("Progress toward the 2,000 XP milestone");
        milestoneLabel.setFont(new Font(Theme.UI_FONT, Font.PLAIN, 12));
        milestoneLabel.setForeground(Theme.BRIGHT_LIME);
        milestoneLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        xpBar = Theme.createProgressBar(0, 2000, Theme.BRIGHT_LIME, new Color(0, 50, 58));
        xpBar.setAlignmentX(Component.LEFT_ALIGNMENT);
        xpBar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 16));

        welcomeDetails.add(welcomeLabel);
        welcomeDetails.add(Box.createVerticalStrut(12));
        welcomeDetails.add(yourXpLabel);
        welcomeDetails.add(Box.createVerticalStrut(4));
        welcomeDetails.add(xpLabel);
        welcomeDetails.add(Box.createVerticalStrut(10));
        welcomeDetails.add(milestoneLabel);
        welcomeDetails.add(Box.createVerticalStrut(6));
        welcomeDetails.add(xpBar);

        welcomePanel.add(welcomeDetails, BorderLayout.CENTER);
        welcomePanel.add(studyBuddy, BorderLayout.EAST);
        welcomePanel.setPreferredSize(new Dimension(0, 200));
        welcomePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));
        welcomePanel.addComponentListener(new java.awt.event.ComponentAdapter() {
            private boolean compactLayout;

            @Override
            public void componentResized(java.awt.event.ComponentEvent event) {
                boolean useCompactLayout = welcomePanel.getWidth() < 590;
                if (useCompactLayout != compactLayout) {
                    compactLayout = useCompactLayout;
                    welcomePanel.removeAll();
                    if (compactLayout) {
                        welcomePanel.setLayout(new BoxLayout(welcomePanel, BoxLayout.Y_AXIS));
                        welcomeDetails.setAlignmentX(Component.LEFT_ALIGNMENT);
                        studyBuddy.setStackedLayout(true);
                        studyBuddy.setImageSize(112);
                        studyBuddy.setMessageWidth(205);
                        studyBuddy.setPreferredSize(
                                new Dimension(Math.max(260, welcomePanel.getWidth() - 24), 190));
                        welcomePanel.setPreferredSize(new Dimension(0, 390));
                        welcomePanel.setMaximumSize(
                                new Dimension(Integer.MAX_VALUE, 390));
                        welcomePanel.add(welcomeDetails);
                        welcomePanel.add(studyBuddy);
                    } else {
                        welcomePanel.setLayout(new BorderLayout(12, 0));
                        studyBuddy.setStackedLayout(false);
                        studyBuddy.setImageSize(155);
                        studyBuddy.setMessageWidth(165);
                        studyBuddy.setPreferredSize(new Dimension(350, 175));
                        welcomePanel.setPreferredSize(new Dimension(0, 200));
                        welcomePanel.setMaximumSize(
                                new Dimension(Integer.MAX_VALUE, 200));
                        welcomePanel.add(welcomeDetails, BorderLayout.CENTER);
                        welcomePanel.add(studyBuddy, BorderLayout.EAST);
                    }
                }
                if (compactLayout) {
                    studyBuddy.setPreferredSize(
                            new Dimension(Math.max(260, welcomePanel.getWidth() - 24), 190));
                }
                updateWelcomeLabel(compactLayout);
                welcomePanel.revalidate();
            }
        });

        continuePanel = Theme.createRoundedCard(Theme.SOFT_LIME_CARD, 12);
        continuePanel.setLayout(new BorderLayout(8, 8));
        continuePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        continuePanel.setVisible(false);

        continueTitleLabel = new JLabel("Continue OOP Basics Roadmap");
        continueTitleLabel.setIcon(Theme.loadNamedIcon("roadmap", 18, 18, Theme.DEEP_TEAL));
        continueTitleLabel.setIconTextGap(6);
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

        topBox.add(welcomePanel);
        topBox.add(Box.createVerticalStrut(10));
        topBox.add(continuePanel);

        JPanel activityButtonGrid = new JPanel(new GridLayout(1, 4, 6, 0));
        activityButtonGrid.setBackground(Theme.PALE_LIME);
        activityButtonGrid.setPreferredSize(new Dimension(0, 135));
        activityButtonGrid.setMaximumSize(new Dimension(Integer.MAX_VALUE, 135));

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

        JPanel activityArea = new JPanel();
        activityArea.setLayout(new BoxLayout(activityArea, BoxLayout.Y_AXIS));
        activityArea.setBackground(Theme.PALE_LIME);
        activityArea.add(activityButtonGrid);
        activityArea.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentResized(java.awt.event.ComponentEvent event) {
                int width = activityArea.getWidth();
                int availableHeight = activityArea.getHeight();
                if (width <= 0 || availableHeight <= 0) return;
                int height = Math.min(180, Math.min(
                        (int) Math.round(width * 0.45), availableHeight));
                if (activityButtonGrid.getPreferredSize().height != height) {
                    activityButtonGrid.setPreferredSize(new Dimension(0, height));
                    activityButtonGrid.setMaximumSize(new Dimension(Integer.MAX_VALUE, height));
                    activityArea.revalidate();
                }
            }
        });

        add(topBox, BorderLayout.NORTH);
        add(activityArea, BorderLayout.CENTER);
    }

    @Override
    public void refresh() {
        UserSession.StudentRecord studentRecord = controller.getSession().getCurrentStudent();
        int level = studentRecord.getLevel();
        currentWelcomeText = "Hi, @" + studentRecord.getName()
                + " (" + studentRecord.getSection() + ")";
        updateWelcomeLabel(welcomePanel.getWidth() < 590);
        xpLabel.setText("Level " + level + " - " + studentRecord.getXp() + " XP");
        xpBar.setValue(Math.min(2000, studentRecord.getXp()));
        studyBuddy.setMascotType(StudyBuddy.MascotType.valueOf(
                controller.getSession().getMascotType()));

        UserSession session = controller.getSession();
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
            continueCourseButton.setEnabled(true);
        } else {
            continueTitleLabel.setText("Continue: " + courseName + " (" + completed + "/" + total + " lessons)");
            continueCourseButton.setText("CONTINUE ROADMAP");
            continueCourseButton.setEnabled(true);
        }
        continueProgress.setMaximum(total);
        continueProgress.setValue(completed);
    }

    public void handleQuizEvent(QuizEvent quizEvent) {
        switch (quizEvent) {
            case QUESTION_PRESENTED:
                studyBuddy.react(StudyBuddy.Reaction.QUESTION_PRESENTED);
                break;
            case CHALLENGING_QUESTION:
                studyBuddy.react(StudyBuddy.Reaction.CHALLENGING_QUESTION);
                break;
            case CORRECT_ANSWER:
                studyBuddy.react(StudyBuddy.Reaction.CORRECT_ANSWER);
                break;
            case INCORRECT_ANSWER:
                studyBuddy.react(StudyBuddy.Reaction.INCORRECT_ANSWER);
                break;
            case QUIZ_COMPLETED:
                studyBuddy.react(StudyBuddy.Reaction.QUIZ_COMPLETED);
                break;
            case TIME_EXPIRED:
                studyBuddy.react(StudyBuddy.Reaction.TIME_EXPIRED);
                break;
            default:
                throw new IllegalArgumentException("Unsupported quiz event: " + quizEvent);
        }
    }

    public void setStudyBuddyActive(boolean active) {
        studyBuddy.setActive(active);
    }

    public void celebrateAchievements(java.util.List<Mascot.Reward.Achievement> achievements) {
        if (achievements.isEmpty()) {
            return;
        }
        studyBuddy.showAchievementCelebration(achievements.get(0).getName());
    }

    private void updateWelcomeLabel(boolean compactLayout) {
        int textWidth = compactLayout
                ? Math.max(220, welcomePanel.getWidth() - 48)
                : Math.max(145, Math.min(280, welcomePanel.getWidth() - 390));
        welcomeLabel.setText("<html><div style='width:" + textWidth + "px;'>"
                + currentWelcomeText.replace("&", "&amp;")
                        .replace("<", "&lt;")
                        .replace(">", "&gt;")
                + "</div></html>");
    }
}
