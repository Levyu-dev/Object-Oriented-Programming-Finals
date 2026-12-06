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
    private JTextField deadlineField;
    private JTextField timeLimitField;
    private JTextField passingScoreField;
    private JTextField retakesField;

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
        quizList.addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting()) {
                previewSelected();
            }
        });
        previewArea = new JTextArea();
        previewArea.setText("Select a quiz to preview");
        previewArea.setEditable(false);
        previewArea.setLineWrap(true);
        previewArea.setWrapStyleWord(true);
        previewArea.setBackground(Theme.INPUT_BACKGROUND);
        previewArea.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel left = Theme.createRoundedCard(Theme.SOFT_LIME_CARD, 12);
        left.setLayout(new BorderLayout(6, 6));
        left.setMinimumSize(new Dimension(210, 200));
        JLabel quizListTitle = new JLabel("Created Quizzes");
        quizListTitle.setFont(new Font(Theme.UI_FONT, Font.BOLD, 13));
        quizListTitle.setBorder(new EmptyBorder(2, 4, 6, 4));
        left.add(quizListTitle, BorderLayout.NORTH);
        left.add(new JScrollPane(quizList), BorderLayout.CENTER);
        JPanel right = Theme.createRoundedCard(Theme.WHITE, 12);
        right.setLayout(new BorderLayout(6, 6));
        right.setMinimumSize(new Dimension(360, 240));
        JLabel previewTitle = new JLabel("Quiz Preview");
        previewTitle.setFont(new Font(Theme.UI_FONT, Font.BOLD, 13));
        previewTitle.setBorder(new EmptyBorder(2, 4, 6, 4));
        right.add(previewTitle, BorderLayout.NORTH);
        right.add(new JScrollPane(previewArea), BorderLayout.CENTER);
        right.add(buildSettingsPanel(), BorderLayout.SOUTH);
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, left, right);
        split.setDividerLocation(280);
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
            String expectedLabel = quiz.getTitle() + " (" + quiz.getQuestions().size()
                    + " Questions) [" + getDisplayStatus(quiz) + "]";
            if (label.equals(expectedLabel)) return quiz;
        }
        return null;
    }

    private void previewSelected() {
        UserSession.TeacherQuiz quiz = getSelected();
        if (quiz == null) {
            previewArea.setText("Select a quiz to preview");
            setSettingsFieldsEnabled(false);
            return;
        }
        setSettingsFieldsEnabled(true);
        deadlineField.setText(quiz.getDeadline());
        timeLimitField.setText(Integer.toString(quiz.getTimeLimitMinutes()));
        passingScoreField.setText(Integer.toString(quiz.getPassingScore()));
        retakesField.setText(Integer.toString(quiz.getRetakes()));
        StringBuilder text = new StringBuilder();
        text.append("Title: ").append(quiz.getTitle())
            .append("\nStatus: ").append(getDisplayStatus(quiz))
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

    private JPanel buildSettingsPanel() {
        JPanel settingsPanel = new JPanel(new BorderLayout(6, 4));
        settingsPanel.setBorder(new EmptyBorder(8, 4, 2, 4));
        JLabel settingsTitle = new JLabel("Quiz Settings");
        settingsTitle.setFont(new Font(Theme.UI_FONT, Font.BOLD, 13));
        settingsPanel.add(settingsTitle, BorderLayout.NORTH);

        deadlineField = new JTextField();
        timeLimitField = new JTextField();
        passingScoreField = new JTextField();
        retakesField = new JTextField();
        deadlineField.setToolTipText(
                "Optional: YYYY-MM-DD or YYYY-MM-DDTHH:MM. Leave blank for no deadline.");
        JPanel fields = new JPanel(new GridLayout(4, 2, 6, 3));
        fields.add(new JLabel("Deadline"));
        fields.add(deadlineField);
        fields.add(new JLabel("Time Limit (minutes)"));
        fields.add(timeLimitField);
        fields.add(new JLabel("Passing Score (%)"));
        fields.add(passingScoreField);
        fields.add(new JLabel("Allowed Retakes"));
        fields.add(retakesField);
        settingsPanel.add(fields, BorderLayout.CENTER);

        JButton saveButton = Theme.createPrimaryButton("Save Settings");
        saveButton.addActionListener(event -> saveSettings());
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 4));
        buttonPanel.setOpaque(false);
        buttonPanel.add(saveButton);
        settingsPanel.add(buttonPanel, BorderLayout.SOUTH);
        setSettingsFieldsEnabled(false);
        return settingsPanel;
    }

    private void setSettingsFieldsEnabled(boolean enabled) {
        deadlineField.setEnabled(enabled);
        timeLimitField.setEnabled(enabled);
        passingScoreField.setEnabled(enabled);
        retakesField.setEnabled(enabled);
    }

    private void saveSettings() {
        UserSession.TeacherQuiz quiz = getSelected();
        if (quiz == null) {
            controller.showError("Select a quiz first.");
            return;
        }

        try {
            int timeLimit = Integer.parseInt(timeLimitField.getText().trim());
            int passingScore = Integer.parseInt(passingScoreField.getText().trim());
            int retakes = Integer.parseInt(retakesField.getText().trim());
            if (timeLimit < 1 || passingScore < 0 || passingScore > 100 || retakes < 0) {
                controller.showError(
                        "Time limit must be positive, passing score must be 0-100, and retakes cannot be negative.");
                return;
            }
            quiz.setSettings(deadlineField.getText(), timeLimit, passingScore, retakes);
            previewSelected();
            controller.showAlert("Quiz settings saved.");
        } catch (NumberFormatException exception) {
            controller.showError("Time limit, passing score, and retakes must be numbers.");
        } catch (IllegalArgumentException exception) {
            controller.showError(exception.getMessage());
        }
    }

    private void editSelected() {
        UserSession.TeacherQuiz quiz = getSelected();
        if (quiz == null) {
            controller.showError("Select a quiz to edit.");
            return;
        }
        String title = JOptionPane.showInputDialog(
                this, "Quiz title:", quiz.getTitle());
        if (title == null) {
            return;
        }
        if (title.trim().isEmpty()) {
            controller.showError("Quiz title cannot be empty.");
            return;
        }
        if (controller.getSession().editTeacherQuiz(
                controller.getSession().getCurrentSection(), quiz,
                title, quiz.getQuestions())) {
            refresh();
            controller.showAlert("Quiz title updated.");
        } else {
            controller.showError(
                    "Could not update the quiz. Another quiz may already use that title and question count.");
        }
    }

    private void setStatus(UserSession.TeacherQuiz.Status status) {
        UserSession.TeacherQuiz quiz = getSelected();
        if (quiz == null) {
            controller.showError("Select a quiz first.");
            return;
        }
        if (controller.getSession().setTeacherQuizStatus(
                controller.getSession().getCurrentSection(), quiz, status)) {
            refresh();
            controller.showAlert("Quiz status changed to " + getDisplayStatus(quiz) + ".");
        }
    }

    private String getDisplayStatus(UserSession.TeacherQuiz quiz) {
        if (quiz.getStatus() == UserSession.TeacherQuiz.Status.PUBLISHED) {
            return "Published";
        }
        if (quiz.getStatus() == UserSession.TeacherQuiz.Status.ARCHIVED) {
            return "Archived";
        }
        return "Draft";
    }

    @Override
    public void refresh() {
        UserSession.TeacherQuiz selectedQuiz = getSelected();
        quizLabels.clear();
        List<UserSession.TeacherQuiz> quizzes =
                controller.getSession().getTeacherQuizzes(controller.getSession().getCurrentSection());
        for (UserSession.TeacherQuiz quiz : quizzes) {
            quizLabels.addElement(quiz.getTitle() + " (" + quiz.getQuestions().size()
                    + " Questions) [" + getDisplayStatus(quiz) + "]");
        }
        if (selectedQuiz != null) {
            for (int index = 0; index < quizzes.size(); index++) {
                if (quizzes.get(index) == selectedQuiz) {
                    quizList.setSelectedIndex(index);
                    break;
                }
            }
        }
        previewSelected();
    }
}
