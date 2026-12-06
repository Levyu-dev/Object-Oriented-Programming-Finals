package App.ui;

import App.controller.ApplicationController;
import App.model.UserSession;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class ProfilePanel extends BaseScreen {
    private static class AvatarBadge extends JPanel {
        private AvatarBadge() {
            setOpaque(false);
            setPreferredSize(new Dimension(64, 64));
            setMinimumSize(new Dimension(64, 64));
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            Graphics2D graphics2D = (Graphics2D) graphics.create();
            graphics2D.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            graphics2D.setColor(Theme.DEEP_TEAL);
            graphics2D.fillOval(0, 0, getWidth(), getHeight());
            graphics2D.setColor(Theme.BRIGHT_LIME);
            graphics2D.fillOval(getWidth() / 2 - 8, 12, 16, 16);
            graphics2D.fillRoundRect(getWidth() / 2 - 18, 32, 36, 22, 18, 18);
            graphics2D.dispose();
        }
    }

    private final AvatarBadge avatarBadge = new AvatarBadge();
    private final JLabel nameLabel = new JLabel();
    private final JLabel sectionLabel = new JLabel();
    private final JLabel levelLabel = new JLabel();
    private final JProgressBar levelBar =
            Theme.createProgressBar(0, 250, Theme.BRIGHT_LIME, Theme.DEEP_TEAL);
    private final JLabel accuracyValueLabel = new JLabel();
    private final JLabel quizzesValueLabel = new JLabel();
    private final JLabel streakValueLabel = new JLabel();
    private final JLabel activityLabel = new JLabel("", SwingConstants.CENTER);

    public ProfilePanel(ApplicationController controller) {
        super(controller);
        setLayout(new BorderLayout(8, 16));
        setBackground(Theme.PALE_LIME);
        setBorder(new EmptyBorder(12, 16, 12, 16));

        JLabel title = new JLabel("Student Profile");
        title.setFont(new Font(Theme.UI_FONT, Font.BOLD, 20));
        title.setForeground(Theme.TEXT_DARK);
        add(title, BorderLayout.NORTH);

        JPanel profileCard = Theme.createRoundedCard(Theme.SOFT_LIME_CARD, 12);
        profileCard.setLayout(new BorderLayout(14, 0));
        profileCard.setBorder(new EmptyBorder(12, 14, 12, 14));
        profileCard.setPreferredSize(new Dimension(0, 100));
        profileCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
        profileCard.setAlignmentX(Component.CENTER_ALIGNMENT);
        profileCard.add(avatarBadge, BorderLayout.WEST);

        JPanel identityPanel = new JPanel();
        identityPanel.setOpaque(false);
        identityPanel.setLayout(new BoxLayout(identityPanel, BoxLayout.Y_AXIS));
        nameLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 18));
        nameLabel.setForeground(Theme.TEXT_DARK);
        nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        sectionLabel.setFont(new Font(Theme.UI_FONT, Font.PLAIN, 12));
        sectionLabel.setForeground(new Color(91, 112, 103));
        sectionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        identityPanel.add(nameLabel);
        identityPanel.add(Box.createVerticalStrut(3));
        identityPanel.add(sectionLabel);
        profileCard.add(identityPanel, BorderLayout.CENTER);

        JPanel xpPanel = new JPanel();
        xpPanel.setOpaque(false);
        xpPanel.setLayout(new BoxLayout(xpPanel, BoxLayout.Y_AXIS));
        xpPanel.setPreferredSize(new Dimension(190, 48));
        xpPanel.setMinimumSize(new Dimension(150, 48));
        levelLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 12));
        levelLabel.setForeground(Theme.DEEP_TEAL);
        levelBar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 14));
        xpPanel.add(levelLabel);
        xpPanel.add(Box.createVerticalStrut(7));
        xpPanel.add(levelBar);
        profileCard.add(xpPanel, BorderLayout.EAST);

        JPanel statsRow = new JPanel(new GridLayout(1, 3, 10, 0));
        statsRow.setOpaque(false);
        statsRow.setPreferredSize(new Dimension(0, 82));
        statsRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 82));
        statsRow.setAlignmentX(Component.CENTER_ALIGNMENT);
        statsRow.add(createStatCard("Accuracy", accuracyValueLabel));
        statsRow.add(createStatCard("Quizzes Completed", quizzesValueLabel));
        statsRow.add(createStatCard("Day Streak", streakValueLabel));

        JPanel activityCard = Theme.createRoundedCard(Theme.WHITE, 12);
        activityCard.setLayout(new BorderLayout(0, 6));
        activityCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.INPUT_BORDER),
                new EmptyBorder(10, 12, 10, 12)));
        activityCard.setPreferredSize(new Dimension(0, 104));
        activityCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 104));
        activityCard.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel activityTitle = new JLabel("Recent Activity");
        activityTitle.setFont(new Font(Theme.UI_FONT, Font.BOLD, 14));
        activityTitle.setForeground(Theme.TEXT_DARK);
        activityCard.add(activityTitle, BorderLayout.NORTH);
        activityLabel.setFont(new Font(Theme.UI_FONT, Font.PLAIN, 12));
        activityLabel.setForeground(new Color(91, 112, 103));
        activityCard.add(activityLabel, BorderLayout.CENTER);

        JPanel stack = new JPanel();
        stack.setOpaque(false);
        stack.setLayout(new BoxLayout(stack, BoxLayout.Y_AXIS));
        stack.setMaximumSize(new Dimension(720, Integer.MAX_VALUE));
        stack.add(profileCard);
        stack.add(Box.createVerticalStrut(12));
        stack.add(statsRow);
        stack.add(Box.createVerticalStrut(12));
        stack.add(activityCard);

        JPanel centeredContent = new JPanel(new GridBagLayout());
        centeredContent.setOpaque(false);
        GridBagConstraints stackConstraints = new GridBagConstraints();
        stackConstraints.gridx = 0;
        stackConstraints.gridy = 0;
        stackConstraints.weightx = 1;
        stackConstraints.weighty = 1;
        stackConstraints.fill = GridBagConstraints.HORIZONTAL;
        stackConstraints.anchor = GridBagConstraints.NORTH;
        centeredContent.add(stack, stackConstraints);
        add(centeredContent, BorderLayout.CENTER);
    }

    private JPanel createStatCard(String title, JLabel valueLabel) {
        JPanel card = Theme.createRoundedCard(Theme.DEEP_TEAL, 10);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font(Theme.UI_FONT, Font.PLAIN, 10));
        titleLabel.setForeground(Theme.BRIGHT_LIME);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        valueLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 16));
        valueLabel.setForeground(Theme.WHITE);
        valueLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(titleLabel);
        card.add(Box.createVerticalStrut(4));
        card.add(valueLabel);
        return card;
    }

    @Override
    public void refresh() {
        if (!controller.getSession().isStudentSession()) return;
        UserSession.StudentRecord student = controller.getSession().getCurrentStudent();
        nameLabel.setText("@" + student.getName());
        sectionLabel.setText("Section " + student.getSection());
        int xpProgress = student.getXp() % 250;
        levelLabel.setText("Level " + student.getLevel() + " \u2022 "
                + xpProgress + " / 250 XP");
        levelBar.setValue(xpProgress);
        accuracyValueLabel.setText(String.format("%.1f%%", student.getAccuracy()));
        quizzesValueLabel.setText(Integer.toString(student.getCompletedQuizzes()));
        streakValueLabel.setText(Integer.toString(student.getDayStreak()));

        List<String> recentActivity = student.getRecentActivity();
        if (recentActivity.isEmpty()) {
            activityLabel.setText("<html><div style='text-align:center'>"
                    + "No activity yet &mdash; complete a quiz to see your progress!"
                    + "</div></html>");
        } else {
            StringBuilder activityText = new StringBuilder("<html><div style='text-align:center'>");
            int visibleItems = Math.min(3, recentActivity.size());
            for (int index = 0; index < visibleItems; index++) {
                if (index > 0) activityText.append("<br>");
                activityText.append(recentActivity.get(index));
            }
            activityLabel.setText(activityText.append("</div></html>").toString());
        }
    }
}
