package App.ui;

import App.controller.ApplicationController;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class SidebarNav extends JPanel {
    private enum NavSymbol {
        PROFILE,
        REWARDS,
        MONITOR,
        QUIZ,
        REPORT
    }

    private static class NavIcon implements Icon {
        private final NavSymbol symbol;

        private NavIcon(NavSymbol symbol) {
            this.symbol = symbol;
        }

        @Override
        public int getIconWidth() {
            return 24;
        }

        @Override
        public int getIconHeight() {
            return 24;
        }

        @Override
        public void paintIcon(Component component, Graphics graphics, int x, int y) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setColor(Theme.DEEP_TEAL);
            g.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            switch (symbol) {
                case PROFILE:
                    g.drawOval(x + 8, y + 3, 8, 8);
                    g.drawArc(x + 4, y + 12, 16, 10, 0, 180);
                    break;
                case REWARDS:
                    int[] starX = {x + 12, x + 14, x + 21, x + 16, x + 17, x + 12,
                            x + 7, x + 8, x + 3, x + 10};
                    int[] starY = {y + 2, y + 9, y + 9, y + 13, y + 21, y + 17,
                            y + 21, y + 13, y + 9, y + 9};
                    g.fillPolygon(starX, starY, starX.length);
                    break;
                case MONITOR:
                    g.drawRoundRect(x + 3, y + 4, 18, 13, 2, 2);
                    g.drawLine(x + 12, y + 17, x + 12, y + 21);
                    g.drawLine(x + 8, y + 21, x + 16, y + 21);
                    break;
                case QUIZ:
                    g.drawRoundRect(x + 5, y + 3, 14, 18, 2, 2);
                    g.drawLine(x + 9, y + 8, x + 15, y + 8);
                    g.drawLine(x + 9, y + 12, x + 15, y + 12);
                    g.drawLine(x + 9, y + 16, x + 13, y + 16);
                    break;
                case REPORT:
                    g.drawLine(x + 4, y + 21, x + 21, y + 21);
                    g.fillRoundRect(x + 5, y + 13, 4, 8, 1, 1);
                    g.fillRoundRect(x + 11, y + 8, 4, 13, 1, 1);
                    g.fillRoundRect(x + 17, y + 3, 4, 18, 1, 1);
                    break;
                default:
                    break;
            }
            g.dispose();
        }
    }

    private static class ExitIcon implements Icon {
        @Override
        public int getIconWidth() {
            return 24;
        }

        @Override
        public int getIconHeight() {
            return 24;
        }

        @Override
        public void paintIcon(Component component, Graphics graphics, int x, int y) {
            Graphics2D graphics2D = (Graphics2D) graphics.create();
            graphics2D.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            graphics2D.setColor(Theme.DEEP_TEAL);
            graphics2D.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            graphics2D.drawRect(x + 14, y + 3, 7, 18);
            graphics2D.drawLine(x + 3, y + 12, x + 17, y + 12);
            graphics2D.drawLine(x + 12, y + 7, x + 17, y + 12);
            graphics2D.drawLine(x + 12, y + 17, x + 17, y + 12);
            graphics2D.dispose();
        }
    }

    public SidebarNav(ApplicationController controller, boolean teacherMode) {
        setBackground(Theme.SOFT_LIME_CARD);
        setPreferredSize(new Dimension(80, 0));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(new EmptyBorder(20, 14, 20, 14));

        if (teacherMode) {
            JButton teacherDashboardButton = Theme.createCircleButton("Dash", "Teacher Dashboard");
            setNavIcon(teacherDashboardButton, "assets/icons/dashboard.png");
            teacherDashboardButton.addActionListener(
                    event -> controller.showTeacherScreen("TEACHER_DASH"));

            JButton assignmentsButton = Theme.createCircleButton("Assign", "Manage Assignments");
            setNavIcon(assignmentsButton, "assets/icons/classroom.png");
            assignmentsButton.addActionListener(
                    event -> controller.showTeacherScreen("TEACHER_CLASS"));

            JButton monitoringButton = createIconButton(
                    "Student Monitoring", new NavIcon(NavSymbol.MONITOR));
            monitoringButton.addActionListener(
                    event -> controller.showTeacherScreen("STUDENT_MONITOR"));
            JButton quizManageButton = createIconButton(
                    "Quiz Management", new NavIcon(NavSymbol.QUIZ));
            quizManageButton.addActionListener(
                    event -> controller.showTeacherScreen("QUIZ_MANAGE"));
            JButton reportsButton = createIconButton(
                    "Quiz Reports", new NavIcon(NavSymbol.REPORT));
            reportsButton.addActionListener(
                    event -> controller.showTeacherScreen("QUIZ_REPORTS"));

            add(teacherDashboardButton);
            add(Box.createVerticalStrut(16));
            add(assignmentsButton);
            add(Box.createVerticalStrut(16));
            add(monitoringButton);
            add(Box.createVerticalStrut(16));
            add(quizManageButton);
            add(Box.createVerticalStrut(16));
            add(reportsButton);
        } else {
            JButton studentHomeButton = Theme.createCircleButton("Home", "Student Dashboard");
            setNavIcon(studentHomeButton, "assets/icons/dashboard.png");
            studentHomeButton.addActionListener(
                    event -> controller.showStudentScreen("STUDENT_DASH"));

            JButton practiceButton = Theme.createCircleButton("Prac", "Practice");
            setNavIcon(practiceButton, "assets/icons/practice.png");
            practiceButton.addActionListener(event -> controller.showStudentScreen("PRACTICE"));

            JButton coursesButton = Theme.createCircleButton("Course", "Browse courses");
            setNavIcon(coursesButton, "assets/icons/roadmap.png");
            coursesButton.addActionListener(event -> controller.showStudentScreen("COURSES"));

            JButton classroomButton = Theme.createCircleButton("Class", "My Classroom");
            setNavIcon(classroomButton, "assets/icons/classroom.png");
            classroomButton.addActionListener(
                    event -> controller.showStudentScreen("STUDENT_CLASS"));
            JButton profileButton = createIconButton(
                    "Student Profile", new NavIcon(NavSymbol.PROFILE));
            profileButton.addActionListener(
                    event -> controller.showStudentScreen("STUDENT_PROFILE"));
            JButton rewardsButton = createIconButton(
                    "Rewards", new NavIcon(NavSymbol.REWARDS));
            rewardsButton.addActionListener(
                    event -> controller.showStudentScreen("STUDENT_REWARDS"));

            add(studentHomeButton);
            add(Box.createVerticalStrut(16));
            add(practiceButton);
            add(Box.createVerticalStrut(16));
            add(coursesButton);
            add(Box.createVerticalStrut(16));
            add(classroomButton);
            add(Box.createVerticalStrut(16));
            add(profileButton);
            add(Box.createVerticalStrut(16));
            add(rewardsButton);
        }

        JButton signOutButton = Theme.createCircleButton("", "Exit / sign out");
        signOutButton.setIcon(new ExitIcon());
        signOutButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        signOutButton.setPreferredSize(new Dimension(46, 46));
        signOutButton.setMaximumSize(new Dimension(46, 46));
        signOutButton.addActionListener(event -> controller.logout());

        add(Box.createVerticalGlue());
        add(signOutButton);
    }

    private void setNavIcon(JButton button, String path) {
        ImageIcon icon = Theme.loadAssetIcon(path, 24, 24);
        if (icon != null) {
            button.setIcon(icon);
            button.setText("");
        }
    }

    private JButton createIconButton(String tooltip, Icon icon) {
        JButton button = Theme.createCircleButton("", tooltip);
        button.setIcon(icon);
        return button;
    }
}

