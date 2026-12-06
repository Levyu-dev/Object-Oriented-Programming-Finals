package App.ui;

import App.controller.ApplicationController;
import App.model.UserSession;
import Mascot.Reward;
import Mascot.StudyBuddy;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class RewardsPanel extends BaseScreen {
    private static final int MAX_RECENT_ACHIEVEMENTS = 3;
    private static final ImageIcon XP_ICON =
            Theme.loadNamedIcon("zap", 24, 24, Theme.BRIGHT_LIME);
    private static final ImageIcon LEVEL_ICON =
            Theme.loadNamedIcon("medal", 20, 20, Theme.BRIGHT_LIME);
    private static final ImageIcon REMAINING_XP_ICON =
            Theme.loadNamedIcon("circle-arrow-up", 16, 16, Theme.BRIGHT_LIME);

    private final JLabel xpTotalLabel = new JLabel();
    private final JLabel levelLabel = new JLabel();
    private final JLabel levelProgressLabel = new JLabel();
    private final JLabel levelProgressPercentLabel = new JLabel();
    private final JLabel remainingXpLabel = new JLabel();
    private final JProgressBar levelProgress =
            Theme.createProgressBar(
                    0, UserSession.XP_PER_LEVEL, Theme.BRIGHT_LIME, Theme.DEEP_TEAL);
    private final JPanel recentAchievements = new JPanel(new GridLayout(1, 3, 12, 0));
    private final JPanel achievementGrid = new JPanel(new GridLayout(0, 3, 12, 12));
    private final JPanel mainContent = new JPanel();
    private final JPanel topCards = new JPanel(new GridBagLayout());
    private final JPanel buddyCard = Theme.createRoundedCard(Theme.DEEP_TEAL, 14);
    private final JPanel rewardsContent = new JPanel();
    private final StudyBuddy studyBuddy = new StudyBuddy();
    private boolean compactLayout;
    private int achievementColumns = 3;

    public RewardsPanel(ApplicationController controller) {
        super(controller);
        setLayout(new BorderLayout());
        setBackground(Theme.PALE_LIME);
        setBorder(new EmptyBorder(14, 16, 16, 16));

        JPanel pageHeader = new JPanel();
        pageHeader.setOpaque(false);
        pageHeader.setLayout(new BoxLayout(pageHeader, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Rewards & Achievements");
        title.setIcon(Theme.loadNamedIcon("sparkles", 22, 22, Theme.DEEP_TEAL));
        title.setIconTextGap(8);
        title.setFont(new Font(Theme.UI_FONT, Font.BOLD, 22));
        title.setForeground(Theme.TEXT_DARK);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        title.setBorder(new EmptyBorder(0, 0, 2, 0));
        JLabel subtitle = new JLabel("Your progress, your rewards, your journey.");
        subtitle.setFont(new Font(Theme.UI_FONT, Font.PLAIN, 13));
        subtitle.setForeground(Theme.TEXT_DARK);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        subtitle.setBorder(new EmptyBorder(0, 0, 10, 0));
        pageHeader.add(title);
        pageHeader.add(subtitle);
        add(pageHeader, BorderLayout.NORTH);

        buildBuddyCard(controller);
        buildRewardsContent();

        mainContent.setOpaque(false);
        mainContent.setLayout(new BoxLayout(mainContent, BoxLayout.Y_AXIS));
        mainContent.setAlignmentX(Component.LEFT_ALIGNMENT);
        topCards.setOpaque(false);
        topCards.setAlignmentX(Component.LEFT_ALIGNMENT);
        layoutMainContent(false);
        mainContent.add(topCards);
        mainContent.add(Box.createVerticalStrut(18));
        mainContent.add(sectionTitle("Recently Unlocked", "medal"));
        recentAchievements.setOpaque(false);
        recentAchievements.setAlignmentX(Component.LEFT_ALIGNMENT);
        recentAchievements.setPreferredSize(new Dimension(0, 76));
        recentAchievements.setMaximumSize(new Dimension(Integer.MAX_VALUE, 76));
        mainContent.add(recentAchievements);
        mainContent.add(Box.createVerticalStrut(18));
        mainContent.add(sectionTitle("Achievement Collection", "award"));
        achievementGrid.setOpaque(false);
        achievementGrid.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainContent.add(achievementGrid);
        mainContent.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentResized(java.awt.event.ComponentEvent event) {
                boolean useCompactLayout = mainContent.getWidth() < 650;
                if (useCompactLayout != compactLayout) {
                    compactLayout = useCompactLayout;
                    layoutMainContent(compactLayout);
                }
            }
        });
        add(mainContent, BorderLayout.CENTER);

        buddyCard.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentResized(java.awt.event.ComponentEvent event) {
                updateBuddyLayout();
            }
        });
        achievementGrid.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentResized(java.awt.event.ComponentEvent event) {
                int width = achievementGrid.getWidth();
                int nextColumnCount = 3;
                if (width < 440) {
                    nextColumnCount = 1;
                } else if (width < 680) {
                    nextColumnCount = 2;
                }
                if (nextColumnCount != achievementColumns) {
                    achievementColumns = nextColumnCount;
                    achievementGrid.setLayout(
                            new GridLayout(0, achievementColumns, 12, 12));
                    updateAchievementGridHeight();
                    achievementGrid.revalidate();
                }
            }
        });
    }

    private void buildBuddyCard(ApplicationController controller) {
        buddyCard.setLayout(new BorderLayout(8, 0));
        buddyCard.setPreferredSize(new Dimension(520, 360));

        JPanel buddyHeader = new JPanel(new BorderLayout(12, 0));
        buddyHeader.setOpaque(false);

        JPanel buddyTitles = new JPanel();
        buddyTitles.setOpaque(false);
        buddyTitles.setLayout(new BoxLayout(buddyTitles, BoxLayout.Y_AXIS));
        JLabel buddyTitle = new JLabel("Your StudyBuddy");
        buddyTitle.setFont(new Font(Theme.UI_FONT, Font.BOLD, 17));
        buddyTitle.setForeground(Theme.BRIGHT_LIME);
        buddyTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel buddySubtitle = new JLabel("YOUR CODING COMPANION");
        buddySubtitle.setFont(new Font(Theme.UI_FONT, Font.BOLD, 9));
        buddySubtitle.setForeground(Theme.PALE_LIME);
        buddySubtitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        buddyTitles.add(buddyTitle);
        buddyTitles.add(Box.createVerticalStrut(2));
        buddyTitles.add(buddySubtitle);
        buddyHeader.add(buddyTitles, BorderLayout.WEST);
        buddyHeader.setBorder(new EmptyBorder(0, 0, 5, 0));

        studyBuddy.setStackedLayout(false);
        studyBuddy.setImageOnRight(false);
        studyBuddy.setBalancedColumns(true);
        studyBuddy.setMascotColumnRatio(0.58);
        studyBuddy.setSelectorInMessageColumn(false);
        studyBuddy.setImageSize(280);
        studyBuddy.setMessageWidth(190);
        studyBuddy.setMessageForeground(Theme.TEXT_DARK);
        studyBuddy.setMessageBubble(true);
        studyBuddy.setMessageBubbleColor(Theme.PALE_LIME);
        studyBuddy.setMascotTypeSelectorVisible(true);
        studyBuddy.setSelectorPromptVisible(false);
        studyBuddy.setPreferredSize(new Dimension(480, 290));
        studyBuddy.setAlignmentX(Component.CENTER_ALIGNMENT);
        buddyHeader.add(studyBuddy.getMascotTypeControls(), BorderLayout.EAST);

        JPanel buddyContent = Theme.createRoundedCard(Theme.SOFT_LIME_CARD, 4);
        buddyContent.setLayout(new BorderLayout());
        buddyContent.add(studyBuddy, BorderLayout.CENTER);

        studyBuddy.setMascotTypeChangeListener(event -> {
            try {
                controller.getSession().setCurrentBuddyCharacterType(
                        studyBuddy.getMascotType().name().toLowerCase(java.util.Locale.ROOT));
            } catch (IllegalStateException persistenceException) {
                controller.showError(persistenceException.getMessage());
                studyBuddy.setMascotType(StudyBuddy.MascotType.valueOf(
                        controller.getSession().getCurrentStudent()
                                .getBuddyCharacterType().toUpperCase(java.util.Locale.ROOT)));
            }
        });

        buddyCard.add(buddyHeader, BorderLayout.NORTH);
        buddyCard.add(buddyContent, BorderLayout.CENTER);
    }

    private void buildRewardsContent() {
        rewardsContent.setOpaque(false);
        rewardsContent.setLayout(new BoxLayout(rewardsContent, BoxLayout.Y_AXIS));
        rewardsContent.setPreferredSize(new Dimension(250, 360));

        JPanel xpCard = Theme.createRoundedCard(Theme.DEEP_TEAL, 14);
        xpCard.setLayout(new BoxLayout(xpCard, BoxLayout.Y_AXIS));
        xpCard.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel xpTitle = new JLabel("XP Overview");
        xpTitle.setFont(new Font(Theme.UI_FONT, Font.BOLD, 16));
        xpTitle.setForeground(Theme.BRIGHT_LIME);
        xpTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        xpTotalLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 30));
        xpTotalLabel.setForeground(Theme.WHITE);
        xpTotalLabel.setIcon(XP_ICON);
        xpTotalLabel.setIconTextGap(7);
        xpTotalLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        levelLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 17));
        levelLabel.setForeground(Theme.BRIGHT_LIME);
        levelLabel.setIcon(LEVEL_ICON);
        levelLabel.setIconTextGap(6);
        levelLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        levelProgressLabel.setFont(new Font(Theme.UI_FONT, Font.PLAIN, 12));
        levelProgressLabel.setForeground(Theme.WHITE);
        levelProgressLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        levelProgressPercentLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 12));
        levelProgressPercentLabel.setForeground(Theme.BRIGHT_LIME);
        levelProgressPercentLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        remainingXpLabel.setFont(new Font(Theme.UI_FONT, Font.PLAIN, 12));
        remainingXpLabel.setForeground(Theme.BRIGHT_LIME);
        remainingXpLabel.setIcon(REMAINING_XP_ICON);
        remainingXpLabel.setIconTextGap(5);
        remainingXpLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        levelProgress.setPreferredSize(new Dimension(220, 16));
        levelProgress.setMaximumSize(new Dimension(Integer.MAX_VALUE, 16));
        xpCard.add(Box.createVerticalGlue());
        xpCard.add(xpTitle);
        xpCard.add(Box.createVerticalStrut(4));
        xpCard.add(xpTotalLabel);
        xpCard.add(Box.createVerticalStrut(8));
        xpCard.add(levelLabel);
        xpCard.add(Box.createVerticalStrut(8));
        xpCard.add(levelProgressLabel);
        xpCard.add(Box.createVerticalStrut(4));
        xpCard.add(levelProgressPercentLabel);
        xpCard.add(Box.createVerticalStrut(5));
        xpCard.add(levelProgress);
        xpCard.add(Box.createVerticalStrut(6));
        xpCard.add(remainingXpLabel);
        xpCard.add(Box.createVerticalGlue());
        rewardsContent.add(xpCard);
    }

    private void layoutMainContent(boolean useCompactLayout) {
        topCards.removeAll();
        GridBagConstraints buddyConstraints = new GridBagConstraints();
        buddyConstraints.gridx = 0;
        buddyConstraints.gridy = 0;
        buddyConstraints.weightx = useCompactLayout ? 1.0 : 2.0;
        buddyConstraints.weighty = useCompactLayout ? 0.0 : 1.0;
        buddyConstraints.fill = GridBagConstraints.BOTH;
        buddyConstraints.insets = new Insets(0, 0, useCompactLayout ? 12 : 0,
                useCompactLayout ? 0 : 12);

        GridBagConstraints xpConstraints = new GridBagConstraints();
        xpConstraints.gridx = useCompactLayout ? 0 : 1;
        xpConstraints.gridy = useCompactLayout ? 1 : 0;
        xpConstraints.weightx = 1.0;
        xpConstraints.weighty = useCompactLayout ? 0.0 : 1.0;
        xpConstraints.fill = GridBagConstraints.BOTH;

        buddyCard.setPreferredSize(new Dimension(520, 360));
        rewardsContent.setPreferredSize(new Dimension(250, 360));
        topCards.add(buddyCard, buddyConstraints);
        topCards.add(rewardsContent, xpConstraints);
        int sectionHeight = useCompactLayout ? 732 : 360;
        topCards.setPreferredSize(new Dimension(0, sectionHeight));
        topCards.setMaximumSize(new Dimension(Integer.MAX_VALUE, sectionHeight));
        topCards.revalidate();
        topCards.repaint();
    }

    private void updateBuddyLayout() {
        int width = buddyCard.getWidth();
        if (width <= 0) {
            return;
        }

        int contentWidth = Math.max(220, width - 48);
        boolean useStackedLayout = width < 440;
        studyBuddy.setStackedLayout(useStackedLayout);
        int imageSize;
        int messageWidth;
        if (useStackedLayout) {
            imageSize = Math.max(128, Math.min(180, (int) (contentWidth * 0.42)));
            messageWidth = Math.max(150, Math.min(220, contentWidth - 28));
        } else {
            imageSize = Math.max(128, Math.min(320, (int) (contentWidth * 0.55) - 20));
            messageWidth = Math.max(175, Math.min(220, (int) (contentWidth * 0.46) - 10));
        }
        studyBuddy.setImageSize(imageSize);
        studyBuddy.setMessageWidth(messageWidth);
        double mascotRatio;
        if (width < 440) {
            mascotRatio = 0.50;
        } else if (width < 560) {
            mascotRatio = 0.54;
        } else if (width < 700) {
            mascotRatio = 0.57;
        } else {
            mascotRatio = 0.58;
        }
        studyBuddy.setMascotColumnRatio(mascotRatio);
        studyBuddy.setPreferredSize(new Dimension(Math.max(220, width - 28), 290));
    }

    @Override
    public void refresh() {
        if (!SwingUtilities.isEventDispatchThread()) {
            SwingUtilities.invokeLater(this::refresh);
            return;
        }
        UserSession.StudentRecord student = controller.getSession().getCurrentStudent();
        int xp = student.getXp();
        int level = student.getLevel();
        int progress = student.getXpProgressToNextLevel();
        int remaining = student.getXpToNextLevel();

        xpTotalLabel.setText(xp + " XP");
        levelLabel.setText("Level " + level);
        levelProgressLabel.setText(progress + " / " + UserSession.XP_PER_LEVEL
                + " XP toward your next level");
        int progressPercent = (int) ((long) progress * 100 / UserSession.XP_PER_LEVEL);
        levelProgressPercentLabel.setText(progressPercent + "% to next level");
        remainingXpLabel.setText(remaining + " XP to reach Level " + (level + 1));
        levelProgress.setValue(progress);
        studyBuddy.setMascotType(StudyBuddy.MascotType.valueOf(
                student.getBuddyCharacterType().toUpperCase(java.util.Locale.ROOT)));

        refreshRecentlyUnlocked(student);
        refreshAchievementCollection(student);
        updateAchievementGridHeight();
        revalidate();
        repaint();
    }

    public void setStudyBuddyActive(boolean active) {
        if (!SwingUtilities.isEventDispatchThread()) {
            SwingUtilities.invokeLater(() -> setStudyBuddyActive(active));
            return;
        }
        studyBuddy.setActive(active);
    }

    public void celebrateAchievements(List<Reward> achievements) {
        if (achievements.isEmpty()) {
            return;
        }
        String achievementName = achievements.get(0).getName();
        if (!SwingUtilities.isEventDispatchThread()) {
            SwingUtilities.invokeLater(
                    () -> studyBuddy.showAchievementCelebration(achievementName));
            return;
        }
        studyBuddy.showAchievementCelebration(achievementName);
    }

    private JLabel sectionTitle(String text, String iconName) {
        JLabel label = new JLabel(text);
        label.setIcon(Theme.loadNamedIcon(iconName, 18, 18, Theme.DEEP_TEAL));
        label.setIconTextGap(6);
        label.setFont(new Font(Theme.UI_FONT, Font.BOLD, 17));
        label.setForeground(Theme.TEXT_DARK);
        label.setBorder(new EmptyBorder(0, 0, 8, 0));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private void refreshRecentlyUnlocked(UserSession.StudentRecord student) {
        recentAchievements.removeAll();
        List<Reward> recent = new ArrayList<>();
        for (String activity : student.getRecentActivity()) {
            String prefix = "Achievement unlocked: ";
            if (!activity.startsWith(prefix)) {
                continue;
            }
            String achievementName = activity.substring(prefix.length());
            for (Reward achievement : Reward.getAchievements()) {
                if (achievement.getName().equals(achievementName)
                        && student.hasReward(achievement.getId())
                        && !recent.contains(achievement)) {
                    recent.add(achievement);
                    break;
                }
            }
        }
        if (recent.isEmpty()) {
            for (Reward achievement : Reward.getAchievements()) {
                if (student.hasReward(achievement.getId())) {
                    recent.add(achievement);
                }
            }
        }
        if (recent.isEmpty()) {
            recentAchievements.setLayout(new GridLayout(1, 1));
            JPanel emptyCard = Theme.createRoundedCard(Theme.WHITE, 12);
            emptyCard.setLayout(new BorderLayout());
            JLabel emptyLabel = new JLabel(
                    "No achievements yet. Complete a quiz to unlock your first badge.",
                    SwingConstants.CENTER);
            emptyLabel.setForeground(Theme.TEXT_DARK);
            emptyCard.add(emptyLabel, BorderLayout.CENTER);
            emptyCard.setPreferredSize(new Dimension(220, 82));
            recentAchievements.add(emptyCard);
            recentAchievements.setPreferredSize(new Dimension(0, 76));
            recentAchievements.setMaximumSize(new Dimension(Integer.MAX_VALUE, 76));
            return;
        }

        int displayCount = Math.min(MAX_RECENT_ACHIEVEMENTS, recent.size());
        recentAchievements.setLayout(new GridLayout(1, displayCount, 12, 0));
        for (int index = 0; index < displayCount; index++) {
            Reward achievement = recent.get(index);
            recentAchievements.add(createRecentAchievementCard(achievement, "Achievement unlocked"));
        }
        recentAchievements.setPreferredSize(new Dimension(0, 76));
        recentAchievements.setMaximumSize(new Dimension(Integer.MAX_VALUE, 76));
        recentAchievements.revalidate();
    }

    private JPanel createRecentAchievementCard(
            Reward achievement,
            String dateText) {
        JPanel card = Theme.createRoundedCard(Theme.SOFT_LIME_CARD, 10);
        card.setLayout(new BorderLayout(8, 0));
        JLabel badge = new JLabel(Theme.loadNamedIcon(
                getAchievementIconName(achievement), 22, 22, Theme.DEEP_TEAL));
        badge.setPreferredSize(new Dimension(28, 28));
        badge.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel details = new JPanel();
        details.setOpaque(false);
        details.setLayout(new BoxLayout(details, BoxLayout.Y_AXIS));
        JLabel name = new JLabel(achievement.getName());
        name.setFont(new Font(Theme.UI_FONT, Font.BOLD, 13));
        name.setForeground(Theme.TEXT_DARK);
        JLabel earned = new JLabel(dateText);
        earned.setFont(new Font(Theme.UI_FONT, Font.PLAIN, 10));
        earned.setForeground(Theme.TEXT_DARK);
        details.add(name);
        details.add(earned);
        card.add(badge, BorderLayout.WEST);
        card.add(details, BorderLayout.CENTER);
        card.setPreferredSize(new Dimension(220, 68));
        return card;
    }

    private void refreshAchievementCollection(UserSession.StudentRecord student) {
        achievementGrid.removeAll();
        for (Reward achievement : Reward.getAchievements()) {
            achievementGrid.add(createAchievementCard(student, achievement));
        }
    }

    private void updateAchievementGridHeight() {
        int count = Reward.getAchievements().size();
        int rows = (count + achievementColumns - 1) / achievementColumns;
        int height = rows * 220 + Math.max(0, rows - 1) * 12;
        achievementGrid.setPreferredSize(new Dimension(0, height));
        achievementGrid.setMaximumSize(new Dimension(Integer.MAX_VALUE, height));
    }

    private JPanel createAchievementCard(
            UserSession.StudentRecord student,
            Reward achievement) {
        boolean unlocked = student.hasReward(achievement.getId());
        int progress = achievement.getProgress(
                student.getCompletedQuizzes(),
                student.hasPerfectQuiz(),
                student.getActiveCurrentStreak(),
                student.getXp());
        Color background = unlocked ? Theme.SOFT_LIME_CARD : Theme.WHITE;
        JPanel card = Theme.createRoundedCard(background, 12);
        card.setLayout(new BorderLayout(0, 8));
        card.setPreferredSize(new Dimension(220, 220));

        JPanel titleRow = new JPanel(new BorderLayout(6, 0));
        titleRow.setOpaque(false);
        Color iconTint = Theme.DEEP_TEAL;
        JLabel badge = new JLabel(Theme.loadNamedIcon(
                getAchievementIconName(achievement), 20, 20, iconTint));
        badge.setPreferredSize(new Dimension(32, 32));
        JLabel name = new JLabel(achievement.getName());
        name.setFont(new Font(Theme.UI_FONT, Font.BOLD, 14));
        name.setForeground(Theme.TEXT_DARK);
        JLabel status = new JLabel(unlocked ? "UNLOCKED" : "LOCKED");
        status.setFont(new Font(Theme.UI_FONT, Font.BOLD, 10));
        status.setForeground(Theme.DEEP_TEAL);
        titleRow.add(badge, BorderLayout.WEST);
        titleRow.add(name, BorderLayout.CENTER);
        titleRow.add(status, BorderLayout.EAST);

        JPanel details = new JPanel();
        details.setOpaque(false);
        details.setLayout(new BoxLayout(details, BoxLayout.Y_AXIS));
        JLabel description = new JLabel("<html><div style='width:185px;'>"
                + achievement.getDescription() + "</div></html>");
        description.setForeground(Theme.TEXT_DARK);
        description.setFont(new Font(Theme.UI_FONT, Font.PLAIN, 12));
        details.add(description);
        JLabel unlockCondition = new JLabel("<html><div style='width:185px;'><b>Unlock:</b> "
                + achievement.getUnlockCondition() + "</div></html>");
        unlockCondition.setForeground(Theme.TEXT_DARK);
        unlockCondition.setFont(new Font(Theme.UI_FONT, Font.PLAIN, 11));
        unlockCondition.setBorder(new EmptyBorder(4, 0, 0, 0));
        details.add(unlockCondition);

        if (unlocked) {
            JLabel earned = new JLabel("Unlocked");
            earned.setForeground(Theme.DEEP_TEAL);
            earned.setFont(new Font(Theme.UI_FONT, Font.PLAIN, 11));
            earned.setBorder(new EmptyBorder(5, 0, 0, 0));
            details.add(earned);
        } else {
            String progressText = "Progress: " + progress + " / " + achievement.getGoal();
            if ("accuracy-ace".equals(achievement.getId())) {
                progressText = "Completed quizzes: " + progress + " / "
                        + achievement.getGoal();
            }
            JLabel progressLabel = new JLabel(progressText);
            progressLabel.setForeground(Theme.TEXT_DARK);
            progressLabel.setFont(new Font(Theme.UI_FONT, Font.PLAIN, 11));
            JProgressBar progressBar = Theme.createProgressBar(
                    progress, achievement.getGoal(), Theme.DEEP_TEAL, Theme.WHITE);
            progressBar.setPreferredSize(new Dimension(0, 12));
            progressBar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 12));
            details.add(progressLabel);
            if ("accuracy-ace".equals(achievement.getId())) {
                String accuracyText = student.getCompletedQuizzes() == 0
                        ? "Average accuracy: not yet tracked"
                        : "Average accuracy across " + student.getCompletedQuizzes()
                                + " quizzes: " + Math.round(student.getAccuracy())
                                + "% (need 90%)";
                JLabel accuracyLabel = new JLabel(
                        "<html><div style='width:185px;'>" + accuracyText + "</div></html>");
                accuracyLabel.setForeground(Theme.TEXT_DARK);
                accuracyLabel.setFont(new Font(Theme.UI_FONT, Font.PLAIN, 11));
                details.add(Box.createVerticalStrut(3));
                details.add(accuracyLabel);
            }
            details.add(Box.createVerticalStrut(4));
            details.add(progressBar);
        }

        card.add(titleRow, BorderLayout.NORTH);
        card.add(details, BorderLayout.CENTER);
        return card;
    }

    private String getAchievementIconName(Reward achievement) {
        switch (achievement.getId()) {
            case "first-steps":
                return "footprints";
            case "getting-better":
                return "trending-up";
            case "perfect-run":
                return "target";
            case "dedicated-learner":
                return "calendar-check";
            case "coding-champion":
                return "trophy";
            case "quiz-enthusiast":
                return "award";
            case "xp-collector":
                return "zap";
            case "week-warrior":
                return "calendar-check";
            case "accuracy-ace":
                return "badge-check";
            case "quiz-veteran":
                return "medal";
            default:
                throw new IllegalArgumentException("Unsupported achievement: "
                        + achievement.getId());
        }
    }
}
