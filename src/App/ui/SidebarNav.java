package App.ui;

import App.controller.ApplicationController;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class SidebarNav extends JPanel {

    public SidebarNav(ApplicationController controller, boolean teacherMode) {
        setBackground(Theme.SOFT_LIME_CARD);
        setPreferredSize(new Dimension(62, 0));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(new EmptyBorder(20, 8, 20, 8));

        if (teacherMode) {
            JButton teacherDashboardButton = Theme.createCircleButton("Dash", "Teacher Dashboard");
            setNavIcon(teacherDashboardButton, "dashboard");
            teacherDashboardButton.addActionListener(
                    event -> controller.showTeacherScreen("TEACHER_DASH"));

            JButton assignmentsButton = Theme.createCircleButton("Assign", "Manage Assignments");
            setNavIcon(assignmentsButton, "classroom");
            assignmentsButton.addActionListener(
                    event -> controller.showTeacherScreen("TEACHER_CLASS"));

            JButton benchmarkButton = Theme.createCircleButton("DSA", "Algorithm Benchmarks");
            setNavIcon(benchmarkButton, "chart-no-axes-column-increasing");
            benchmarkButton.addActionListener(
                    event -> controller.showTeacherScreen("TEACHER_BENCHMARK"));

            add(teacherDashboardButton);
            add(Box.createVerticalStrut(16));
            add(assignmentsButton);
            add(Box.createVerticalStrut(16));
            add(benchmarkButton);
        } else {
            JButton studentHomeButton = Theme.createCircleButton("Home", "Student Dashboard");
            setNavIcon(studentHomeButton, "dashboard");
            studentHomeButton.addActionListener(
                    event -> controller.showStudentScreen("STUDENT_DASH"));

            JButton practiceButton = Theme.createCircleButton("Prac", "Practice");
            setNavIcon(practiceButton, "practice");
            practiceButton.addActionListener(event -> controller.showStudentScreen("PRACTICE"));

            JButton coursesButton = Theme.createCircleButton("Course", "Browse courses");
            setNavIcon(coursesButton, "roadmap");
            coursesButton.addActionListener(event -> controller.showStudentScreen("COURSES"));

            JButton classroomButton = Theme.createCircleButton("Class", "My Classroom");
            setNavIcon(classroomButton, "classroom");
            classroomButton.addActionListener(
                    event -> controller.showStudentScreen("STUDENT_CLASS"));

            JButton rewardsButton = Theme.createCircleButton("Rewards", "Rewards and achievements");
            setNavIcon(rewardsButton, "reward");
            rewardsButton.addActionListener(
                    event -> controller.showStudentScreen("REWARDS"));

            JButton profileButton = Theme.createCircleButton("Profile", "Student profile");
            setNavIcon(profileButton, "badge-check");
            profileButton.addActionListener(
                    event -> controller.showStudentScreen("PROFILE"));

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

        JButton signOutButton = Theme.createCircleButton("Sign Out", "Sign out of the current session");
        setNavIcon(signOutButton, "sign-out");
        signOutButton.addActionListener(event -> controller.logout());

        add(Box.createVerticalGlue());
        add(signOutButton);
    }

    private void setNavIcon(JButton button, String iconName) {
        ImageIcon icon = Theme.loadNamedIcon(iconName, 24, 24);
        if (icon != null) {
            button.setIcon(icon);
            button.setText("");
        }
    }
}

