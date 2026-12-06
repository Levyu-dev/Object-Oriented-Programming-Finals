package App.ui;

import App.controller.ApplicationController;
import App.model.UserSession;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StudentMonitoringPanel extends BaseScreen {
    private DefaultTableModel model;
    private JComboBox<String> sortBox;
    private JTextArea detailArea;

    public StudentMonitoringPanel(ApplicationController controller) {
        super(controller);
        setLayout(new BorderLayout(10, 10));
        setBackground(Theme.PALE_LIME);
        setBorder(new EmptyBorder(14, 16, 14, 16));
        JLabel title = new JLabel("Student Monitoring");
        title.setFont(new Font(Theme.UI_FONT, Font.BOLD, 20));
        title.setForeground(Theme.TEXT_DARK);
        sortBox = new JComboBox<>(new String[]{"XP", "Accuracy", "Completed Quizzes", "Name"});
        Theme.styleComboBox(sortBox);
        sortBox.addActionListener(event -> refresh());
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(title, BorderLayout.WEST);
        header.add(sortBox, BorderLayout.EAST);

        model = new DefaultTableModel(new Object[]{"Student", "Level", "XP", "Accuracy", "Quizzes", "Streak"}, 0) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };
        JTable table = new JTable(model);
        table.setRowHeight(26);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getSelectionModel().addListSelectionListener(event -> showSelected(table));

        detailArea = new JTextArea("Select a student to view their record.");
        detailArea.setEditable(false);
        detailArea.setBackground(Theme.INPUT_BACKGROUND);
        detailArea.setForeground(Theme.TEXT_DARK);
        detailArea.setBorder(new EmptyBorder(10, 10, 10, 10));
        JPanel detail = Theme.createRoundedCard(Theme.SOFT_LIME_CARD, 12);
        detail.setLayout(new BorderLayout());
        detail.add(detailArea, BorderLayout.CENTER);
        detail.setPreferredSize(new Dimension(0, 120));

        add(header, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        detail.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));
        detail.setPreferredSize(new Dimension(0, 150));
        add(detail, BorderLayout.SOUTH);
    }

    private void showSelected(JTable table) {
        int row = table.getSelectedRow();
        if (row < 0) return;
        String name = model.getValueAt(row, 0).toString();
        List<UserSession.StudentRecord> students =
                controller.getSession().getStudentsInSection(controller.getSession().getCurrentSection());
        for (UserSession.StudentRecord student : students) {
            if (name.equals("@" + student.getName())) {
                detailArea.setText("Student: @" + student.getName()
                        + "\nSection: " + student.getSection()
                        + "\nLevel " + student.getLevel() + " | " + student.getXp() + " XP"
                        + "\nAccuracy: " + String.format("%.1f%%", student.getAccuracy())
                        + " | Quizzes: " + student.getCompletedQuizzes()
                        + " | Streak: " + student.getDayStreak() + " days");
                return;
            }
        }
    }

    @Override
    public void refresh() {
        model.setRowCount(0);
        List<UserSession.StudentRecord> students =
                controller.getSession().getStudentsInSection(controller.getSession().getCurrentSection());
        String sort = (String) sortBox.getSelectedItem();
        if ("Accuracy".equals(sort)) students.sort((a,b) -> Double.compare(b.getAccuracy(), a.getAccuracy()));
        else if ("Completed Quizzes".equals(sort)) students.sort((a,b) -> Integer.compare(b.getCompletedQuizzes(), a.getCompletedQuizzes()));
        else if ("Name".equals(sort)) students.sort((a,b) -> a.getName().compareToIgnoreCase(b.getName()));
        else students.sort((a,b) -> Integer.compare(b.getXp(), a.getXp()));
        for (UserSession.StudentRecord student : students) {
            model.addRow(new Object[]{"@" + student.getName(), "L" + student.getLevel(),
                    student.getXp(), String.format("%.1f%%", student.getAccuracy()),
                    student.getCompletedQuizzes(), student.getDayStreak()});
        }
    }
}
