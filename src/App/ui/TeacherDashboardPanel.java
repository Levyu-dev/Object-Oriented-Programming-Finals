package App.ui;

import App.controller.ApplicationController;
import App.model.UserSession;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TeacherDashboardPanel extends BaseScreen {
    private JLabel welcomeLabel;
    private JLabel studentCountLabel;
    private DefaultTableModel tableModel;
    private JLabel quizCountLabel;
    private JLabel averageLabel;

    public TeacherDashboardPanel(ApplicationController controller) {
        super(controller);
        setLayout(new BorderLayout(10, 10));
        setBackground(Theme.PALE_LIME);
        setBorder(new EmptyBorder(14, 16, 14, 16));

        JPanel topBox = new JPanel();
        topBox.setLayout(new BoxLayout(topBox, BoxLayout.Y_AXIS));
        topBox.setBackground(Theme.PALE_LIME);

        welcomeLabel = new JLabel("Instructor Portal");
        welcomeLabel.setIcon(Theme.loadNamedIcon("dashboard", 20, 20, Theme.DEEP_TEAL));
        welcomeLabel.setIconTextGap(8);
        welcomeLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 18));
        welcomeLabel.setForeground(Theme.TEXT_DARK);
        welcomeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel statsGrid = new JPanel(new GridLayout(1, 4, 8, 8));
        statsGrid.setBackground(Theme.PALE_LIME);
        statsGrid.setAlignmentX(Component.LEFT_ALIGNMENT);
        statsGrid.setPreferredSize(new Dimension(0, 74));
        statsGrid.setMaximumSize(new Dimension(Integer.MAX_VALUE, 74));
        statsGrid.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentResized(java.awt.event.ComponentEvent event) {
                GridLayout layout = (GridLayout) statsGrid.getLayout();
                boolean narrow = statsGrid.getWidth() < 520;
                layout.setRows(narrow ? 2 : 1);
                layout.setColumns(narrow ? 2 : 4);
                int height = narrow ? 148 : 74;
                statsGrid.setPreferredSize(new Dimension(0, height));
                statsGrid.setMaximumSize(new Dimension(Integer.MAX_VALUE, height));
            }
        });

        JPanel countCard = createStatBox("0 Students", "Enrolled");
        studentCountLabel = (JLabel) countCard.getComponent(0);
        statsGrid.add(countCard);
        statsGrid.add(createStatBox("Active", "Gradebook"));
        JPanel quizCard = createStatBox("0 Quizzes", "Created");
        quizCountLabel = (JLabel) quizCard.getComponent(0);
        statsGrid.add(quizCard);
        JPanel averageCard = createStatBox("0% Average", "Class accuracy");
        averageLabel = (JLabel) averageCard.getComponent(0);
        statsGrid.add(averageCard);

        topBox.add(welcomeLabel);
        topBox.add(Box.createVerticalStrut(10));
        topBox.add(statsGrid);

        JPanel gradebookPanel = Theme.createRoundedCard(Theme.SOFT_LIME_CARD, 12);
        gradebookPanel.setLayout(new BorderLayout(6, 6));

        JLabel tableTitle = new JLabel("Student Roster & XP");
        tableTitle.setIcon(Theme.loadNamedIcon("medal", 18, 18, Theme.DEEP_TEAL));
        tableTitle.setIconTextGap(6);
        tableTitle.setFont(new Font(Theme.UI_FONT, Font.BOLD, 14));
        tableTitle.setForeground(Theme.TEXT_DARK);

        tableModel = new DefaultTableModel(0, 5);
        tableModel.setColumnIdentifiers(new Object[]{"Student", "Lvl", "XP", "Done", "Accuracy"});
        JTable studentTable = new JTable(tableModel);
        studentTable.setRowHeight(26);
        studentTable.setFont(new Font(Theme.UI_FONT, Font.PLAIN, 13));
        studentTable.setBackground(Theme.INPUT_BACKGROUND);
        studentTable.setForeground(Theme.TEXT_DARK);
        studentTable.setGridColor(Theme.INPUT_BORDER);
        studentTable.setSelectionBackground(Theme.BRIGHT_LIME);
        studentTable.setSelectionForeground(Theme.TEXT_DARK);
        studentTable.getTableHeader().setFont(new Font(Theme.UI_FONT, Font.BOLD, 12));
        studentTable.getTableHeader().setBackground(Theme.DEEP_TEAL);
        studentTable.getTableHeader().setForeground(Theme.WHITE);
        studentTable.setEnabled(false);

        gradebookPanel.add(tableTitle, BorderLayout.NORTH);
        gradebookPanel.add(new JScrollPane(studentTable), BorderLayout.CENTER);

        JButton manageClassButton = Theme.createPrimaryButton("Create Quiz for Students ->");
        manageClassButton.setPreferredSize(new Dimension(0, 42));
        manageClassButton.addActionListener(
                event -> controller.showTeacherScreen("TEACHER_CLASS"));

        add(topBox, BorderLayout.NORTH);
        add(gradebookPanel, BorderLayout.CENTER);
        add(manageClassButton, BorderLayout.SOUTH);
    }

    @Override
    public void refresh() {
        UserSession session = controller.getSession();
        String sectionName = session.getCurrentSection();
        welcomeLabel.setText("Prof. " + session.getCurrentUserName() + " (" + sectionName + ")");

        List<UserSession.StudentRecord> students = session.getStudentsInSection(sectionName);
        studentCountLabel.setText(students.size() + " Students");

        tableModel.setRowCount(0);
        double totalAccuracy = 0;
        int accuracyCount = 0;
        for (UserSession.StudentRecord student : students) {
            int level = student.getLevel();
            tableModel.addRow(new Object[]{
                    "@" + student.getName(),
                    "L" + level,
                    student.getXp(),
                    student.getCompletedQuizzes(),
                    String.format("%.0f%%", student.getAccuracy())});
            totalAccuracy += student.getAccuracy();
            accuracyCount++;
        }
        quizCountLabel.setText(session.getTeacherQuizzes(sectionName).size() + " Quizzes");
        averageLabel.setText((accuracyCount == 0 ? 0 : (int) Math.round(totalAccuracy / accuracyCount))
                + "% Average");
    }

    private JPanel createStatBox(String primaryText, String secondaryText) {
        JPanel statCard = Theme.createRoundedCard(Theme.DEEP_TEAL, 12);
        statCard.setLayout(new BoxLayout(statCard, BoxLayout.Y_AXIS));

        JLabel primaryLabel = new JLabel(primaryText);
        primaryLabel.setFont(new Font(Theme.UI_FONT, Font.BOLD, 16));
        primaryLabel.setForeground(Theme.WHITE);
        primaryLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel secondaryLabel = new JLabel(secondaryText);
        secondaryLabel.setFont(new Font(Theme.UI_FONT, Font.PLAIN, 11));
        secondaryLabel.setForeground(Theme.WHITE);
        secondaryLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        statCard.add(primaryLabel);
        statCard.add(secondaryLabel);
        return statCard;
    }
}

