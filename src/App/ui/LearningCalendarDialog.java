package App.ui;

import App.model.UserSession;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.Path2D;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Set;
import java.util.TreeSet;

final class LearningCalendarDialog extends JDialog {
    private static final DateTimeFormatter MONTH_FORMAT =
            DateTimeFormatter.ofPattern("MMMM yyyy");
    private static final String[] WEEKDAYS = {
        "Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"
    };

    private final Set<LocalDate> activityDates;
    private final YearMonth[] displayedMonth = {YearMonth.now()};
    private final JLabel monthLabel = new JLabel("", SwingConstants.CENTER);
    private final JPanel datesGrid = new JPanel(new GridLayout(6, 7, 5, 5));

    LearningCalendarDialog(Window owner, UserSession.StudentRecord student) {
        super(owner, "Your Learning Streak", ModalityType.APPLICATION_MODAL);
        activityDates = student.getActivityDates();
        buildContent(student);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        pack();
        setResizable(false);
        setLocationRelativeTo(owner);
    }

    private void buildContent(UserSession.StudentRecord student) {
        JPanel content = new JPanel();
        content.setBackground(Theme.PALE_LIME);
        content.setBorder(new EmptyBorder(18, 20, 16, 20));
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Your Learning Streak");
        title.setFont(new Font(Theme.UI_FONT, Font.BOLD, 21));
        title.setForeground(Theme.TEXT_DARK);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        content.add(title);
        content.add(Box.createVerticalStrut(12));

        int currentStreak = student.getActiveCurrentStreak();
        JPanel streakCard = Theme.createRoundedCard(Theme.DEEP_TEAL, 12);
        streakCard.setLayout(new FlowLayout(FlowLayout.CENTER, 12, 4));
        JLabel flame = new JLabel(new FlameIcon());
        JLabel streakValue = new JLabel(Integer.toString(currentStreak));
        streakValue.setFont(new Font(Theme.UI_FONT, Font.BOLD, 32));
        streakValue.setForeground(Theme.BRIGHT_LIME);
        JLabel streakCaption = new JLabel("day streak");
        streakCaption.setFont(new Font(Theme.UI_FONT, Font.BOLD, 15));
        streakCaption.setForeground(Theme.PALE_LIME);
        streakCard.add(flame);
        streakCard.add(streakValue);
        streakCard.add(streakCaption);
        streakCard.setPreferredSize(new Dimension(470, 72));
        streakCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 72));
        streakCard.setAlignmentX(Component.CENTER_ALIGNMENT);
        content.add(streakCard);
        content.add(Box.createVerticalStrut(12));

        content.add(buildCalendarCard());
        content.add(Box.createVerticalStrut(8));
        content.add(buildLegend());
        content.add(Box.createVerticalStrut(10));
        content.add(buildActivityStatistics());
        content.add(Box.createVerticalStrut(12));

        JButton closeButton = Theme.createPrimaryButton("Close");
        closeButton.setPreferredSize(new Dimension(110, 36));
        closeButton.setMaximumSize(new Dimension(110, 36));
        closeButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        closeButton.addActionListener(event -> dispose());
        content.add(closeButton);

        setContentPane(content);
        updateCalendar();
    }

    private JPanel buildCalendarCard() {
        JPanel calendarCard = Theme.createRoundedCard(Theme.SOFT_LIME_CARD, 10);
        calendarCard.setLayout(new BoxLayout(calendarCard, BoxLayout.Y_AXIS));

        JPanel monthNavigation = new JPanel(new BorderLayout(8, 0));
        monthNavigation.setOpaque(false);
        JButton previousMonth = monthButton("chevron-left", "Previous month");
        JButton nextMonth = monthButton("chevron-right", "Next month");
        monthLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 15));
        monthLabel.setForeground(Theme.TEXT_DARK);
        previousMonth.addActionListener(event -> {
            displayedMonth[0] = displayedMonth[0].minusMonths(1);
            updateCalendar();
        });
        nextMonth.addActionListener(event -> {
            displayedMonth[0] = displayedMonth[0].plusMonths(1);
            updateCalendar();
        });
        monthNavigation.add(previousMonth, BorderLayout.WEST);
        monthNavigation.add(monthLabel, BorderLayout.CENTER);
        monthNavigation.add(nextMonth, BorderLayout.EAST);
        calendarCard.add(monthNavigation);
        calendarCard.add(Box.createVerticalStrut(8));

        JPanel weekdayRow = new JPanel(new GridLayout(1, 7, 5, 0));
        weekdayRow.setOpaque(false);
        for (String weekday : WEEKDAYS) {
            JLabel label = new JLabel(weekday, SwingConstants.CENTER);
            label.setFont(new Font(Theme.UI_FONT, Font.BOLD, 11));
            label.setForeground(Theme.TEXT_DARK);
            weekdayRow.add(label);
        }
        calendarCard.add(weekdayRow);
        calendarCard.add(Box.createVerticalStrut(5));

        datesGrid.setOpaque(false);
        datesGrid.setPreferredSize(new Dimension(438, 216));
        datesGrid.setMaximumSize(new Dimension(Integer.MAX_VALUE, 216));
        calendarCard.add(datesGrid);
        calendarCard.setPreferredSize(new Dimension(470, 300));
        calendarCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 300));
        calendarCard.setAlignmentX(Component.CENTER_ALIGNMENT);
        return calendarCard;
    }

    private JButton monthButton(String iconName, String tooltip) {
        JButton button = Theme.createWhiteButton("");
        button.setIcon(Theme.loadNamedIcon(iconName, 16, 16, Theme.DEEP_TEAL));
        button.setToolTipText(tooltip);
        button.setPreferredSize(new Dimension(36, 30));
        button.setMinimumSize(new Dimension(36, 30));
        button.setMaximumSize(new Dimension(36, 30));
        return button;
    }

    private void updateCalendar() {
        YearMonth month = displayedMonth[0];
        monthLabel.setText(MONTH_FORMAT.format(month.atDay(1)));
        datesGrid.removeAll();

        LocalDate firstDay = month.atDay(1);
        int leadingBlanks = firstDay.getDayOfWeek().getValue() - DayOfWeek.MONDAY.getValue();
        int daysInMonth = month.lengthOfMonth();
        for (int cell = 0; cell < 42; cell++) {
            int day = cell - leadingBlanks + 1;
            if (day < 1 || day > daysInMonth) {
                datesGrid.add(new JLabel());
                continue;
            }

            LocalDate date = month.atDay(day);
            boolean active = activityDates.contains(date);
            JLabel dateLabel = new JLabel(Integer.toString(day), SwingConstants.CENTER);
            dateLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 12));
            dateLabel.setForeground(Theme.TEXT_DARK);
            dateLabel.setOpaque(true);
            dateLabel.setBackground(active ? Theme.BRIGHT_LIME : Theme.PALE_LIME);
            dateLabel.setPreferredSize(new Dimension(42, 30));
            dateLabel.setToolTipText(active ? "Learning activity completed" : null);
            datesGrid.add(dateLabel);
        }
        datesGrid.revalidate();
        datesGrid.repaint();
    }

    private JPanel buildLegend() {
        JPanel legend = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 0));
        legend.setOpaque(false);
        legend.add(legendItem(Theme.BRIGHT_LIME, "Active day"));
        legend.add(legendItem(Theme.PALE_LIME, "No activity"));
        legend.setAlignmentX(Component.CENTER_ALIGNMENT);
        return legend;
    }

    private JPanel legendItem(Color color, String text) {
        JPanel item = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        item.setOpaque(false);
        JLabel swatch = new JLabel("  ");
        swatch.setOpaque(true);
        swatch.setBackground(color);
        swatch.setBorder(BorderFactory.createLineBorder(Theme.DEEP_TEAL));
        JLabel label = new JLabel(text);
        label.setFont(new Font(Theme.UI_FONT, Font.PLAIN, 11));
        label.setForeground(Theme.TEXT_DARK);
        item.add(swatch);
        item.add(label);
        return item;
    }

    private JPanel buildActivityStatistics() {
        JPanel statistics = new JPanel(new GridLayout(1, 2, 10, 0));
        statistics.setOpaque(false);
        statistics.add(statisticCard("Active Days", activityDates.size()));
        statistics.add(statisticCard("Longest Streak", getLongestStreak()));
        statistics.setPreferredSize(new Dimension(470, 68));
        statistics.setMaximumSize(new Dimension(Integer.MAX_VALUE, 68));
        statistics.setAlignmentX(Component.CENTER_ALIGNMENT);
        return statistics;
    }

    private JPanel statisticCard(String title, int value) {
        JPanel card = Theme.createRoundedCard(Theme.SOFT_LIME_CARD, 8);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font(Theme.UI_FONT, Font.PLAIN, 11));
        titleLabel.setForeground(Theme.TEXT_DARK);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel valueLabel = new JLabel(Integer.toString(value), SwingConstants.CENTER);
        valueLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 20));
        valueLabel.setForeground(Theme.DEEP_TEAL);
        valueLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(titleLabel);
        card.add(valueLabel);
        return card;
    }

    private int getLongestStreak() {
        int longest = 0;
        int current = 0;
        LocalDate previous = null;
        for (LocalDate date : new TreeSet<>(activityDates)) {
            current = previous != null && date.equals(previous.plusDays(1))
                    ? current + 1
                    : 1;
            longest = Math.max(longest, current);
            previous = date;
        }
        return longest;
    }

    private static final class FlameIcon implements Icon {
        @Override
        public int getIconWidth() {
            return 28;
        }

        @Override
        public int getIconHeight() {
            return 32;
        }

        @Override
        public void paintIcon(Component component, Graphics graphics, int x, int y) {
            Graphics2D graphics2D = (Graphics2D) graphics.create();
            graphics2D.translate(x, y);
            graphics2D.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            Path2D flame = new Path2D.Float();
            flame.moveTo(15, 1);
            flame.curveTo(20, 8, 15, 10, 21, 15);
            flame.curveTo(25, 21, 20, 30, 14, 31);
            flame.curveTo(6, 32, 2, 26, 3, 20);
            flame.curveTo(3, 14, 10, 12, 9, 5);
            flame.curveTo(13, 9, 12, 12, 15, 14);
            flame.curveTo(18, 10, 17, 5, 15, 1);
            flame.closePath();
            graphics2D.setColor(Theme.BRIGHT_LIME);
            graphics2D.fill(flame);

            Path2D center = new Path2D.Float();
            center.moveTo(14, 17);
            center.curveTo(18, 21, 17, 25, 14, 28);
            center.curveTo(9, 28, 8, 24, 10, 21);
            center.curveTo(12, 20, 13, 19, 14, 17);
            center.closePath();
            graphics2D.setColor(Theme.DEEP_TEAL);
            graphics2D.fill(center);
            graphics2D.dispose();
        }
    }
}
