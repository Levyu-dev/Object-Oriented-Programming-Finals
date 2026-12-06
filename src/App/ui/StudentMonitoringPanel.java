package App.ui;

import App.controller.ApplicationController;
import App.model.Student;
import App.model.UserSession;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Locale;

public class StudentMonitoringPanel extends BaseScreen {
    private static final String EMPTY_DETAIL_TEXT =
            "Select a student to view their record.";

    private DefaultTableModel model;
    private JComboBox<String> sortBox;
    private JTable studentTable;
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
        studentTable = new JTable(model);
        studentTable.setRowHeight(26);
        studentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        studentTable.getSelectionModel().addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting()) {
                showSelected();
            }
        });

        detailArea = new JTextArea(EMPTY_DETAIL_TEXT);
        detailArea.setEditable(false);
        detailArea.setBackground(Theme.INPUT_BACKGROUND);
        detailArea.setForeground(Theme.TEXT_DARK);
        detailArea.setBorder(new EmptyBorder(10, 10, 10, 10));
        JPanel detail = Theme.createRoundedCard(Theme.SOFT_LIME_CARD, 12);
        detail.setLayout(new BorderLayout());
        detail.add(detailArea, BorderLayout.CENTER);
        detail.setPreferredSize(new Dimension(0, 120));

        add(header, BorderLayout.NORTH);
        add(new JScrollPane(studentTable), BorderLayout.CENTER);
        detail.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));
        detail.setPreferredSize(new Dimension(0, 150));
        add(detail, BorderLayout.SOUTH);
    }

    private void showSelected() {
        int row = studentTable.getSelectedRow();
        if (row < 0) {
            detailArea.setText(EMPTY_DETAIL_TEXT);
            return;
        }

        String name = model.getValueAt(row, 0).toString();
        List<UserSession.StudentRecord> students =
                controller.getSession().getStudentsInSection(controller.getSession().getCurrentSection());
        for (UserSession.StudentRecord student : students) {
            if (name.equals("@" + student.getName())) {
                Student progress = student.getProgress();
                detailArea.setText("Student: @" + student.getName()
                        + "\nSection: " + student.getSection()
                        + "\nLevel " + progress.getLevel() + " | " + progress.getXP() + " XP"
                        + "\nAccuracy: " + String.format(
                                Locale.ROOT, "%.1f%%", progress.getOverallAccuracy())
                        + " | Quizzes: " + progress.getQuizzesCompleted()
                        + " | Streak: " + progress.getActiveDayStreak() + " days");
                return;
            }
        }
        detailArea.setText(EMPTY_DETAIL_TEXT);
    }

    @Override
    public void refresh() {
        String selectedStudent = null;
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow >= 0) {
            selectedStudent = model.getValueAt(selectedRow, 0).toString();
        }

        model.setRowCount(0);
        detailArea.setText(EMPTY_DETAIL_TEXT);
        List<UserSession.StudentRecord> students =
                controller.getSession().getStudentsInSection(controller.getSession().getCurrentSection());
        String sort = (String) sortBox.getSelectedItem();
        sortStudents(students, sort);
        for (UserSession.StudentRecord student : students) {
            Student progress = student.getProgress();
            model.addRow(new Object[]{"@" + student.getName(), "L" + student.getLevel(),
                    progress.getXP(), String.format(
                            Locale.ROOT, "%.1f%%", progress.getOverallAccuracy()),
                    progress.getQuizzesCompleted(), progress.getActiveDayStreak()});
        }

        if (selectedStudent != null) {
            for (int row = 0; row < model.getRowCount(); row++) {
                if (selectedStudent.equals(model.getValueAt(row, 0))) {
                    studentTable.setRowSelectionInterval(row, row);
                    break;
                }
            }
        }
    }

    private void sortStudents(List<UserSession.StudentRecord> students, String sort) {
        for (int firstIndex = 0; firstIndex < students.size(); firstIndex++) {
            int bestIndex = firstIndex;
            for (int nextIndex = firstIndex + 1; nextIndex < students.size(); nextIndex++) {
                if (compareStudents(
                        students.get(nextIndex), students.get(bestIndex), sort) < 0) {
                    bestIndex = nextIndex;
                }
            }
            if (bestIndex != firstIndex) {
                UserSession.StudentRecord student = students.get(firstIndex);
                students.set(firstIndex, students.get(bestIndex));
                students.set(bestIndex, student);
            }
        }
    }

    private int compareStudents(
            UserSession.StudentRecord first,
            UserSession.StudentRecord second,
            String sort) {
        if ("Accuracy".equals(sort)) {
            return Double.compare(
                    second.getProgress().getOverallAccuracy(),
                    first.getProgress().getOverallAccuracy());
        }
        if ("Completed Quizzes".equals(sort)) {
            return Integer.compare(
                    second.getProgress().getQuizzesCompleted(),
                    first.getProgress().getQuizzesCompleted());
        }
        if ("Name".equals(sort)) {
            return first.getName().compareToIgnoreCase(second.getName());
        }
        return Integer.compare(
                second.getProgress().getXP(), first.getProgress().getXP());
    }
}
