package App.ui;

import App.controller.ApplicationController;
import App.model.UserSession;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class QuizManagementPanel extends BaseScreen {
    private JList<String> quizList;
    private DefaultListModel<String> quizLabels;
    private JTextArea previewArea;

    public QuizManagementPanel(ApplicationController controller) {
        super(controller);
        setLayout(new BorderLayout(10, 10));
        setBackground(Theme.PALE_LIME);
        setBorder(new EmptyBorder(14, 16, 14, 16));
        JLabel title = new JLabel("Quiz Management");
        title.setFont(new Font(Theme.UI_FONT, Font.BOLD, 20));
        title.setForeground(Theme.TEXT_DARK);
        quizLabels = new DefaultListModel<>();
        quizList = new JList<>(quizLabels);
        quizList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        quizList.setFont(new Font(Theme.UI_FONT, Font.PLAIN, 13));
        quizList.addListSelectionListener(event -> previewSelected());
        previewArea = new JTextArea();
        previewArea.setEditable(false);
        previewArea.setLineWrap(true);
        previewArea.setWrapStyleWord(true);
        previewArea.setBackground(Theme.INPUT_BACKGROUND);
        previewArea.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel left = Theme.createRoundedCard(Theme.SOFT_LIME_CARD, 12);
        left.setLayout(new BorderLayout(6, 6));
        JLabel quizListTitle = new JLabel("Created Quizzes");
        quizListTitle.setFont(new Font(Theme.UI_FONT, Font.BOLD, 13));
        quizListTitle.setBorder(new EmptyBorder(2, 4, 6, 4));
        left.add(quizListTitle, BorderLayout.NORTH);
        left.add(new JScrollPane(quizList), BorderLayout.CENTER);
        JPanel right = Theme.createRoundedCard(Theme.WHITE, 12);
        right.setLayout(new BorderLayout(6, 6));
        JLabel previewTitle = new JLabel("Quiz Preview");
        previewTitle.setFont(new Font(Theme.UI_FONT, Font.BOLD, 13));
        previewTitle.setBorder(new EmptyBorder(2, 4, 6, 4));
        right.add(previewTitle, BorderLayout.NORTH);
        right.add(new JScrollPane(previewArea), BorderLayout.CENTER);
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, left, right);
        split.setDividerLocation(260);
        split.setResizeWeight(0.45);

        JPanel actions = new JPanel(new GridLayout(1, 5, 6, 0));
        actions.setOpaque(false);
        actions.setPreferredSize(new Dimension(0, 44));
        addAction(actions, "Preview", event -> previewSelected());
        addAction(actions, "Edit", event -> editSelected());
        addAction(actions, "Publish", event -> setStatus(UserSession.TeacherQuiz.Status.PUBLISHED));
        addAction(actions, "Unpublish", event -> setStatus(UserSession.TeacherQuiz.Status.UNPUBLISHED));
        addAction(actions, "Archive", event -> setStatus(UserSession.TeacherQuiz.Status.ARCHIVED));
        add(title, BorderLayout.NORTH);
        add(split, BorderLayout.CENTER);
        add(actions, BorderLayout.SOUTH);
    }

    private void addAction(JPanel actions, String text, java.awt.event.ActionListener listener) {
        JButton button = text.equals("Publish")
                ? Theme.createPrimaryButton(text) : Theme.createWhiteButton(text);
        button.addActionListener(listener);
        actions.add(button);
    }

    private UserSession.TeacherQuiz getSelected() {
        String label = quizList.getSelectedValue();
        if (label == null) return null;
        for (UserSession.TeacherQuiz quiz :
                controller.getSession().getTeacherQuizzes(controller.getSession().getCurrentSection())) {
            if (label.startsWith(quiz.getTitle() + " (")) return quiz;
        }
        return null;
    }

    private void previewSelected() {
        UserSession.TeacherQuiz quiz = getSelected();
        if (quiz == null) {
            previewArea.setText("Select a quiz.");
            return;
        }
        StringBuilder text = new StringBuilder();
        text.append("Title: ").append(quiz.getTitle())
            .append("\nStatus: ").append(quiz.getStatus())
            .append("\nDeadline: ").append(quiz.getDeadline())
            .append("\nTime limit: ").append(quiz.getTimeLimitMinutes()).append(" minutes")
            .append("\nPassing score: ").append(quiz.getPassingScore()).append("%")
            .append("\nRetakes: ").append(quiz.getRetakes())
            .append("\nAttempts: ").append(quiz.getAttempts())
            .append("\nAverage: ").append(quiz.getAverageScore()).append("%\n\n");
        int number = 1;
        for (UserSession.TeacherQuestion q : quiz.getQuestions()) {
            text.append(number++).append(". ").append(q.getPrompt())
                .append(" (").append(q.getPoints()).append(" pts)\n");
            if (q.getChoices().length > 0) {
                for (String choice : q.getChoices()) text.append("   ").append(choice).append("\n");
            } else text.append("   Answer: ").append(q.getCorrectAnswer()).append("\n");
        }
        previewArea.setText(text.toString());
    }

    private void editSelected() {
        UserSession.TeacherQuiz quiz = getSelected();
        if (quiz == null) { controller.showError("Select a quiz to edit."); return; }
        JTextField titleField = new JTextField(quiz.getTitle());
        JTextField deadlineField = new JTextField(quiz.getDeadline());
        JTextField timeLimitField = new JTextField(Integer.toString(quiz.getTimeLimitMinutes()));
        JTextField passingScoreField = new JTextField(Integer.toString(quiz.getPassingScore()));
        JTextField retakesField = new JTextField(Integer.toString(quiz.getRetakes()));
        JPanel form = new JPanel(new GridLayout(0, 2, 6, 6));
        form.add(new JLabel("Quiz title")); form.add(titleField);
        form.add(new JLabel("Deadline")); form.add(deadlineField);
        form.add(new JLabel("Time limit (minutes)")); form.add(timeLimitField);
        form.add(new JLabel("Passing score (%)")); form.add(passingScoreField);
        form.add(new JLabel("Allowed retakes")); form.add(retakesField);
        int result = JOptionPane.showConfirmDialog(this, form, "Edit Quiz Settings",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result != JOptionPane.OK_OPTION || titleField.getText().trim().isEmpty()) return;
        try {
            int timeLimit = Integer.parseInt(timeLimitField.getText().trim());
            int passingScore = Integer.parseInt(passingScoreField.getText().trim());
            int retakes = Integer.parseInt(retakesField.getText().trim());
            quiz.setSettings(deadlineField.getText(), timeLimit, passingScore, retakes);
        } catch (NumberFormatException exception) {
            controller.showError("Time limit, passing score, and retakes must be numbers.");
            return;
        }
        if (controller.getSession().editTeacherQuiz(
                controller.getSession().getCurrentSection(), quiz,
                titleField.getText(), quiz.getQuestions())) {
            refresh();
            controller.showAlert("Quiz settings saved.");
        }
    }

    private void setStatus(UserSession.TeacherQuiz.Status status) {
        UserSession.TeacherQuiz quiz = getSelected();
        if (quiz == null) { controller.showError("Select a quiz first."); return; }
        if (controller.getSession().setTeacherQuizStatus(
                controller.getSession().getCurrentSection(), quiz, status)) {
            refresh();
            controller.showAlert("Quiz status changed to " + status + ".");
        }
    }

    @Override
    public void refresh() {
        String selected = quizList.getSelectedValue();
        quizLabels.clear();
        List<UserSession.TeacherQuiz> quizzes =
                controller.getSession().getTeacherQuizzes(controller.getSession().getCurrentSection());
        for (UserSession.TeacherQuiz quiz : quizzes) {
            quizLabels.addElement(quiz.getTitle() + " (" + quiz.getQuestions().size()
                    + " Questions) [" + quiz.getStatus() + "]");
        }
        if (selected != null) {
            for (int i = 0; i < quizLabels.size(); i++) {
                if (quizLabels.get(i).startsWith(selected.substring(0, Math.min(selected.indexOf('[') < 0 ? selected.length() : selected.indexOf('['), selected.length())).trim())) {
                    quizList.setSelectedIndex(i); break;
                }
            }
        }
        previewSelected();
    }
}
