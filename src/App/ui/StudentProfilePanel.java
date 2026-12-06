package App.ui;

import App.controller.ApplicationController;
import App.model.QuizHistory;
import App.model.Student;
import App.model.UserSession;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.List;

public class StudentProfilePanel extends BaseScreen {
    private static class ProfileContent extends JPanel implements Scrollable {
        @Override
        public Dimension getPreferredScrollableViewportSize() {
            return getPreferredSize();
        }

        @Override
        public int getScrollableUnitIncrement(
                Rectangle visibleRect, int orientation, int direction) {
            return 16;
        }

        @Override
        public int getScrollableBlockIncrement(
                Rectangle visibleRect, int orientation, int direction) {
            return orientation == SwingConstants.VERTICAL
                    ? visibleRect.height : visibleRect.width;
        }

        @Override
        public boolean getScrollableTracksViewportWidth() {
            return true;
        }

        @Override
        public boolean getScrollableTracksViewportHeight() {
            return false;
        }
    }

    private final JLabel nameLabel = new JLabel();
    private final JLabel usernameLabel = new JLabel();
    private final JLabel identitySectionLabel = new JLabel();
    private final JLabel xpValueLabel = new JLabel();
    private final JLabel quizzesValueLabel = new JLabel();
    private final JLabel accuracyValueLabel = new JLabel();
    private final JLabel streakValueLabel = new JLabel();
    private final JLabel fullNameValueLabel = new JLabel();
    private final JLabel accountUsernameValueLabel = new JLabel();
    private final JLabel sectionValueLabel = new JLabel();
    private final JLabel classroomCodeValueLabel = new JLabel();
    private final JLabel buddyPreferenceValueLabel = new JLabel();
    private JPanel identityCard;
    private JPanel identityDetails;
    private JPanel summaryRow;
    private JPanel accountCard;
    private JTextArea quizHistoryArea;

    public StudentProfilePanel(ApplicationController controller) {
        super(controller);
        setLayout(new BorderLayout());
        setBackground(Theme.PALE_LIME);
        setBorder(new EmptyBorder(16, 18, 18, 18));

        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        JLabel title = new JLabel("Student Profile");
        title.setIcon(Theme.loadNamedIcon("badge-check", 22, 22, Theme.DEEP_TEAL));
        title.setIconTextGap(8);
        title.setFont(new Font(Theme.UI_FONT, Font.BOLD, 22));
        title.setForeground(Theme.TEXT_DARK);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel subtitle = new JLabel("Your identity and account information.");
        subtitle.setFont(new Font(Theme.UI_FONT, Font.PLAIN, 13));
        subtitle.setForeground(Theme.TEXT_DARK);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        subtitle.setBorder(new EmptyBorder(3, 0, 12, 0));
        header.add(title);
        header.add(subtitle);
        add(header, BorderLayout.NORTH);

        JPanel content = new ProfileContent();
        content.setOpaque(false);
        content.setLayout(new GridBagLayout());

        identityCard = Theme.createRoundedCard(Theme.DEEP_TEAL, 16);
        identityCard.setLayout(new BorderLayout());

        identityDetails = new JPanel();
        identityDetails.setOpaque(false);
        identityDetails.setLayout(new BoxLayout(identityDetails, BoxLayout.Y_AXIS));
        nameLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 22));
        nameLabel.setForeground(Theme.WHITE);
        usernameLabel.setFont(new Font(Theme.UI_FONT, Font.PLAIN, 13));
        usernameLabel.setForeground(Theme.PALE_LIME);
        identitySectionLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 12));
        identitySectionLabel.setForeground(Theme.BRIGHT_LIME);
        identityDetails.add(nameLabel);
        identityDetails.add(Box.createVerticalStrut(3));
        identityDetails.add(usernameLabel);
        identityDetails.add(Box.createVerticalStrut(5));
        identityDetails.add(identitySectionLabel);
        identityCard.add(identityDetails, BorderLayout.CENTER);
        identityDetails.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent event) {
                refreshWrappedLabels(identityDetails);
                updateMinimumHeight(identityCard);
            }
        });
        identityCard.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent event) {
                SwingUtilities.invokeLater(() -> {
                    refreshWrappedLabels(identityDetails);
                    updateMinimumHeight(identityCard);
                });
            }
        });
        identityCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        addContentComponent(content, identityCard, 0, 14, true);

        JLabel learningHeading = sectionHeading(
                "Learning Summary", "chart-no-axes-column-increasing");
        addContentComponent(content, learningHeading, 1, 0, true);
        summaryRow = new JPanel(new GridLayout(1, 4, 10, 0));
        summaryRow.setOpaque(false);
        summaryRow.add(summaryCard("zap", "Total XP", xpValueLabel));
        summaryRow.add(summaryCard("badge-check", "Completed Quizzes", quizzesValueLabel));
        summaryRow.add(summaryCard("target", "Accuracy", accuracyValueLabel));
        summaryRow.add(summaryCard("calendar-check", "Day Streak", streakValueLabel));
        summaryRow.setPreferredSize(new Dimension(0, 128));
        summaryRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 128));
        addContentComponent(content, summaryRow, 2, 14, true);

        JLabel historyHeading = sectionHeading("Quiz History", "calendar-check");
        addContentComponent(content, historyHeading, 3, 0, true);
        quizHistoryArea = new JTextArea();
        quizHistoryArea.setEditable(false);
        quizHistoryArea.setLineWrap(true);
        quizHistoryArea.setWrapStyleWord(true);
        quizHistoryArea.setFont(new Font(Theme.UI_FONT, Font.PLAIN, 12));
        quizHistoryArea.setForeground(Theme.TEXT_DARK);
        quizHistoryArea.setBackground(Theme.INPUT_BACKGROUND);
        quizHistoryArea.setBorder(new EmptyBorder(8, 10, 8, 10));
        JScrollPane historyScroll = new JScrollPane(quizHistoryArea);
        historyScroll.setBorder(null);
        historyScroll.setPreferredSize(new Dimension(0, 130));
        historyScroll.setHorizontalScrollBarPolicy(
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        JPanel historyCard = Theme.createRoundedCard(Theme.SOFT_LIME_CARD, 12);
        historyCard.setLayout(new BorderLayout());
        historyCard.add(historyScroll, BorderLayout.CENTER);
        historyCard.setPreferredSize(new Dimension(0, 146));
        addContentComponent(content, historyCard, 4, 14, true);

        JLabel accountHeading = sectionHeading("Account Information", "classroom");
        addContentComponent(content, accountHeading, 5, 0, true);
        accountCard = Theme.createRoundedCard(Theme.SOFT_LIME_CARD, 12);
        accountCard.setLayout(new BoxLayout(accountCard, BoxLayout.Y_AXIS));
        accountCard.add(accountRow(
                "badge-check", "Full Name", fullNameValueLabel, null));
        accountCard.add(accountRow(
                "badge-check", "Username", accountUsernameValueLabel, null));
        accountCard.add(accountRow(
                "classroom", "Section", sectionValueLabel, null));
        JButton copyCodeButton = Theme.createWhiteButton("Copy");
        copyCodeButton.setPreferredSize(new Dimension(70, 30));
        copyCodeButton.addActionListener(event -> {
            String code = controller.getSession().getCurrentSection();
            if (!code.trim().isEmpty()) {
                Toolkit.getDefaultToolkit().getSystemClipboard()
                        .setContents(new StringSelection(code), null);
                copyCodeButton.setText("Copied");
                Timer resetLabel = new Timer(1200, timerEvent -> copyCodeButton.setText("Copy"));
                resetLabel.setRepeats(false);
                resetLabel.start();
            }
        });
        accountCard.add(accountRow(
                "classroom", "Classroom Code", classroomCodeValueLabel, copyCodeButton));
        accountCard.add(accountRow(
                "sparkles", "StudyBuddy Preference", buddyPreferenceValueLabel, null));
        accountCard.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent event) {
                SwingUtilities.invokeLater(() -> {
                    refreshWrappedLabelsRecursively(accountCard);
                    updateMinimumHeight(accountCard);
                });
            }
        });
        accountCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        addContentComponent(content, accountCard, 6, 16, true);

        GridBagConstraints bottomFiller = new GridBagConstraints();
        bottomFiller.gridx = 0;
        bottomFiller.gridy = 7;
        bottomFiller.weighty = 1;
        bottomFiller.fill = GridBagConstraints.VERTICAL;
        content.add(Box.createGlue(), bottomFiller);
        content.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent event) {
                updateSummaryLayout(content, summaryRow);
            }
        });

        JScrollPane contentScroll = new JScrollPane(content);
        contentScroll.setBorder(null);
        contentScroll.setHorizontalScrollBarPolicy(
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        contentScroll.getVerticalScrollBar().setUnitIncrement(16);
        contentScroll.getViewport().setOpaque(false);
        add(contentScroll, BorderLayout.CENTER);
    }

    @Override
    public void refresh() {
        UserSession session = controller.getSession();
        UserSession.StudentRecord student = session.getCurrentStudent();
        Student progress = student.getProgress();
        String fullName = student.getName();
        String username = "@" + session.getCurrentUserName();
        String section = student.getSection();

        setResponsiveText(nameLabel, fullName, false);
        setResponsiveText(usernameLabel, username, false);
        setResponsiveText(identitySectionLabel, "Section " + section, false);
        xpValueLabel.setText(progress.getXP() + " XP - Level " + progress.getLevel());
        quizzesValueLabel.setText(Integer.toString(progress.getQuizzesCompleted()));
        accuracyValueLabel.setText(
                String.format(java.util.Locale.ROOT, "%.0f%%", progress.getOverallAccuracy()));
        streakValueLabel.setText(Integer.toString(progress.getActiveDayStreak()));
        updateQuizHistory(progress.getQuizHistory());
        setResponsiveText(fullNameValueLabel, fullName, false);
        setResponsiveText(accountUsernameValueLabel, username, false);
        setResponsiveText(sectionValueLabel, section, false);
        setResponsiveText(
                classroomCodeValueLabel, section.isEmpty() ? "Not linked" : section, false);
        String buddyType = student.getBuddyCharacterType();
        setResponsiveText(buddyPreferenceValueLabel,
                buddyType.substring(0, 1).toUpperCase(java.util.Locale.ROOT)
                        + buddyType.substring(1).toLowerCase(java.util.Locale.ROOT)
                        + " StudyBuddy",
                false);
        refreshWrappedLabels(nameLabel.getParent());
        updateMinimumHeight(identityCard);
        updateMinimumHeight(accountCard);
    }

    private void updateQuizHistory(List<QuizHistory> history) {
        if (history.isEmpty()) {
            quizHistoryArea.setText("No quizzes completed yet.");
            return;
        }

        StringBuilder text = new StringBuilder();
        int firstIndex = Math.max(0, history.size() - 5);
        for (int index = history.size() - 1; index >= firstIndex; index--) {
            QuizHistory result = history.get(index);
            text.append(result.getDate())
                    .append("  |  ")
                    .append(result.getTopic())
                    .append("  |  ")
                    .append(result.getCorrectAnswers())
                    .append("/")
                    .append(result.getTotalQuestions())
                    .append(" correct (")
                    .append(String.format(
                            java.util.Locale.ROOT, "%.0f%%", result.getAccuracy()))
                    .append(")\n");
        }
        quizHistoryArea.setText(text.toString().trim());
        quizHistoryArea.setCaretPosition(0);
    }

    private JLabel sectionHeading(String text, String iconName) {
        JLabel heading = new JLabel(text);
        heading.setIcon(Theme.loadNamedIcon(iconName, 18, 18, Theme.DEEP_TEAL));
        heading.setIconTextGap(6);
        heading.setFont(new Font(Theme.UI_FONT, Font.BOLD, 16));
        heading.setForeground(Theme.TEXT_DARK);
        heading.setBorder(new EmptyBorder(0, 0, 8, 0));
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);
        heading.setMinimumSize(new Dimension(0, heading.getPreferredSize().height));
        heading.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, heading.getPreferredSize().height));
        return heading;
    }

    private JPanel summaryCard(String iconName, String title, JLabel valueLabel) {
        JPanel card = Theme.createRoundedCard(Theme.SOFT_LIME_CARD, 10);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        JLabel icon = new JLabel(Theme.loadNamedIcon(iconName, 18, 18, Theme.DEEP_TEAL));
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);
        String displayTitle = "Completed Quizzes".equals(title)
                ? "Completed<br>Quizzes"
                : title;
        JLabel titleLabel = new JLabel(
                "<html><div style='text-align:center;'>" + displayTitle + "</div></html>",
                SwingConstants.CENTER);
        titleLabel.setFont(new Font(Theme.UI_FONT, Font.PLAIN, 11));
        titleLabel.setForeground(Theme.TEXT_DARK);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        valueLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 18));
        valueLabel.setForeground(Theme.DEEP_TEAL);
        valueLabel.setHorizontalAlignment(SwingConstants.CENTER);
        valueLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        valueLabel.setBorder(new EmptyBorder(1, 0, 1, 0));
        titleLabel.setMinimumSize(new Dimension(0, 0));
        titleLabel.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        valueLabel.setMinimumSize(new Dimension(0, 0));
        valueLabel.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        card.add(icon);
        card.add(Box.createVerticalStrut(2));
        card.add(titleLabel);
        card.add(valueLabel);
        return card;
    }

    private JPanel accountRow(
            String iconName,
            String title,
            JLabel valueLabel,
            JButton actionButton) {
        JPanel row = new JPanel(new BorderLayout(10, 0));
        row.setOpaque(false);
        row.setBorder(new EmptyBorder(7, 0, 7, 0));
        JLabel icon = new JLabel(Theme.loadNamedIcon(iconName, 18, 18, Theme.DEEP_TEAL));
        icon.setPreferredSize(new Dimension(24, 24));

        JPanel details = new JPanel();
        details.setOpaque(false);
        details.setLayout(new BoxLayout(details, BoxLayout.Y_AXIS));
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 11));
        titleLabel.setForeground(Theme.TEXT_DARK);
        setResponsiveText(titleLabel, title, false);
        valueLabel.setFont(new Font(Theme.UI_FONT, Font.PLAIN, 13));
        valueLabel.setForeground(Theme.TEXT_DARK);
        details.add(titleLabel);
        details.add(valueLabel);
        details.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent event) {
                refreshWrappedLabels(details);
                updateMinimumHeight(accountCard);
            }
        });

        row.add(icon, BorderLayout.WEST);
        row.add(details, BorderLayout.CENTER);
        if (actionButton != null) {
            row.add(actionButton, BorderLayout.EAST);
        }
        return row;
    }

    private void updateSummaryLayout(JPanel content, JPanel summaryRow) {
        boolean stacked = content.getWidth() < 600;
        Object previous = summaryRow.getClientProperty("profile.stacked");
        if (previous instanceof Boolean && ((Boolean) previous) == stacked) {
            return;
        }

        summaryRow.putClientProperty("profile.stacked", stacked);
        summaryRow.setLayout(stacked
                ? new GridLayout(2, 2, 8, 8)
                : new GridLayout(1, 4, 10, 0));
        int height = stacked ? 264 : 128;
        summaryRow.setPreferredSize(new Dimension(0, height));
        summaryRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, height));
        summaryRow.setMinimumSize(new Dimension(0, height));
        summaryRow.revalidate();
        content.revalidate();
    }

    private void addContentComponent(
            JPanel content,
            Component component,
            int row,
            int bottomInset,
            boolean fill) {
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = 0;
        constraints.gridy = row;
        constraints.weightx = 1;
        constraints.anchor = fill ? GridBagConstraints.WEST : GridBagConstraints.EAST;
        constraints.fill = fill
                ? GridBagConstraints.HORIZONTAL
                : GridBagConstraints.NONE;
        constraints.insets = new Insets(0, 0, bottomInset, 0);
        content.add(component, constraints);
    }

    private void updateMinimumHeight(JPanel card) {
        if (card == null) {
            return;
        }
        Dimension preferred = card.getPreferredSize();
        int minimumHeight = preferred.height + 2;
        if (card.getMinimumSize().height != minimumHeight) {
            card.setMinimumSize(new Dimension(0, minimumHeight));
            card.revalidate();
        }
    }

    private void refreshWrappedLabelsRecursively(Container container) {
        refreshWrappedLabels(container);
        for (Component child : container.getComponents()) {
            if (child instanceof Container) {
                refreshWrappedLabelsRecursively((Container) child);
            }
        }
    }

    private void refreshWrappedLabels(Container container) {
        if (container == null) {
            return;
        }
        int width = Math.max(80, container.getWidth() - 2);
        for (Component child : container.getComponents()) {
            if (child instanceof JLabel
                    && ((JLabel) child).getClientProperty("profile.rawText") != null) {
                JLabel label = (JLabel) child;
                setResponsiveText(
                        label,
                        (String) label.getClientProperty("profile.rawText"),
                        Boolean.TRUE.equals(label.getClientProperty("profile.centered")),
                        width);
            }
        }
    }

    private void setResponsiveText(JLabel label, String text, boolean centered) {
        Container parent = label.getParent();
        int width = parent == null ? 180 : parent.getWidth() - 2;
        setResponsiveText(label, text, centered, Math.max(80, width));
    }

    private void setResponsiveText(
            JLabel label,
            String text,
            boolean centered,
            int width) {
        if (label.getBorder() == null) {
            label.setBorder(new EmptyBorder(1, 0, 1, 0));
        }
        label.putClientProperty("profile.rawText", text);
        label.putClientProperty("profile.centered", centered);
        int availableWidth = Math.max(80, width);
        String alignment = centered ? "center" : "left";
        String escapedText = text.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;");
        String wrappedText = "<html><div style='width:" + availableWidth
                + "px;text-align:" + alignment + ";'>" + escapedText + "</div></html>";
        if (!wrappedText.equals(label.getText())) {
            label.setText(wrappedText);
            label.setPreferredSize(null);
            label.setMinimumSize(new Dimension(0, label.getPreferredSize().height));
            label.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        }
    }
}
