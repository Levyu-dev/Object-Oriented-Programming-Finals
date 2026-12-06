package App.ui;

import App.controller.ApplicationController;
import App.model.UserSession;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class QuizReportsPanel extends BaseScreen {
    private DefaultTableModel model;

    public QuizReportsPanel(ApplicationController controller) {
        super(controller);
        setLayout(new BorderLayout(10, 10));
        setBackground(Theme.PALE_LIME);
        setBorder(new EmptyBorder(14, 16, 14, 16));
        JLabel title = new JLabel("Quiz Reports");
        title.setFont(new Font(Theme.UI_FONT, Font.BOLD, 20));
        title.setForeground(Theme.TEXT_DARK);
        model = new DefaultTableModel(new Object[]{"Quiz", "Status", "Questions", "Attempts", "Average", "Highest", "Lowest"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        JTable table = new JTable(model);
        table.setRowHeight(28);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        for (int column = 0; column < table.getColumnCount(); column++) {
            table.getColumnModel().getColumn(column).setPreferredWidth(
                    column == 0 ? 180 : 110);
        }
        JPanel tableCard = Theme.createRoundedCard(Theme.WHITE, 12);
        tableCard.setLayout(new BorderLayout());
        tableCard.add(new JScrollPane(table), BorderLayout.CENTER);
        add(title, BorderLayout.NORTH);
        add(tableCard, BorderLayout.CENTER);
        JButton refreshButton = Theme.createPrimaryButton("Refresh Report");
        refreshButton.addActionListener(event -> refresh());
        add(refreshButton, BorderLayout.SOUTH);
    }

    @Override
    public void refresh() {
        model.setRowCount(0);
        List<UserSession.TeacherQuiz> quizzes =
                controller.getSession().getTeacherQuizzes(controller.getSession().getCurrentSection());
        for (UserSession.TeacherQuiz quiz : quizzes) {
            model.addRow(new Object[]{quiz.getTitle(), quiz.getStatus(),
                    quiz.getQuestions().size(), quiz.getAttempts(),
                    quiz.getAverageScore() + "%",
                    quiz.getAttempts() == 0 ? "-" : quiz.getHighestScore() + "%",
                    quiz.getAttempts() == 0 ? "-" : quiz.getLowestScore() + "%"});
        }
        if (quizzes.isEmpty()) {
            model.addRow(new Object[]{"No quizzes", "-", "-", "-", "-", "-", "-"});
        }
    }
}
