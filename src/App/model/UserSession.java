package App.model;

import Mascot.Reward;
import javax.swing.DefaultListModel;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class UserSession {
    public enum QuestionType {
        SHORT_ANSWER,
        MULTIPLE_CHOICE
    }

    public static class TeacherQuestion {
        private final QuestionType type;
        private final String prompt;
        private final String correctAnswer;
        private final String[] choices;
        private final int points;

        public TeacherQuestion(QuestionType type, String prompt, String correctAnswer, String[] choices, int points) {
            this.type = type;
            this.prompt = prompt;
            this.correctAnswer = correctAnswer;
            this.choices = choices == null ? new String[0] : choices.clone();
            this.points = points;
        }

        public QuestionType getType() { return type; }
        public String getPrompt() { return prompt; }
        public String getCorrectAnswer() { return correctAnswer; }
        public String[] getChoices() { return choices.clone(); }
        public int getPoints() { return points; }
    }

    public static class TeacherQuiz {
        public enum Status { DRAFT, PUBLISHED, UNPUBLISHED, ARCHIVED }
        private String title;
        private List<TeacherQuestion> questions;
        private Status status = Status.DRAFT;
        private int attempts;
        private long totalCorrect;
        private long totalQuestions;
        private String deadline = "No deadline";
        private int timeLimitMinutes = 30;
        private int passingScore = 70;
        private int retakes = 1;
        private final List<Integer> attemptScores = new ArrayList<>();

        public TeacherQuiz(String title, List<TeacherQuestion> questions) {
            this.title = title;
            this.questions = Collections.unmodifiableList(new ArrayList<>(questions));
        }

        public String getTitle() { return title; }
        public List<TeacherQuestion> getQuestions() { return questions; }
        public String getAssignmentLabel() { return title + " (" + questions.size() + " Questions)"; }
        public Status getStatus() { return status; }
        public void setStatus(Status status) { this.status = status == null ? Status.DRAFT : status; }
        public void setTitle(String title) { this.title = title.trim(); }
        public void setQuestions(List<TeacherQuestion> questions) {
            this.questions = Collections.unmodifiableList(new ArrayList<>(questions));
        }
        public void recordAttempt(int correctAnswers, int questionCount) {
            if (questionCount > 0) {
                attempts++;
                totalCorrect += Math.max(0, correctAnswers);
                totalQuestions += questionCount;
                attemptScores.add((int) Math.round(correctAnswers * 100.0 / questionCount));
            }
        }
        public int getAttempts() { return attempts; }
        public int getAverageScore() {
            return totalQuestions == 0 ? 0 : (int) Math.round(totalCorrect * 100.0 / totalQuestions);
        }
        public int getHighestScore() {
            int highest = 0;
            for (int score : attemptScores) highest = Math.max(highest, score);
            return highest;
        }
        public int getLowestScore() {
            if (attemptScores.isEmpty()) return 0;
            int lowest = 100;
            for (int score : attemptScores) lowest = Math.min(lowest, score);
            return lowest;
        }
        public String getDeadline() { return deadline; }
        public int getTimeLimitMinutes() { return timeLimitMinutes; }
        public int getPassingScore() { return passingScore; }
        public int getRetakes() { return retakes; }
        public void setSettings(String deadline, int timeLimitMinutes, int passingScore, int retakes) {
            this.deadline = deadline == null || deadline.trim().isEmpty()
                    ? "No deadline" : deadline.trim();
            this.timeLimitMinutes = Math.max(1, timeLimitMinutes);
            this.passingScore = Math.max(0, Math.min(100, passingScore));
            this.retakes = Math.max(0, retakes);
        }
    }

    public static class StudentRecord {
        private final String name;
        private final String section;
        private int xp;
        private int completedQuizzes;
        private long totalCorrectAnswers;
        private long totalQuestions;
        private int dayStreak;
        private final List<String> recentActivity = new ArrayList<>();
        private final Set<String> unlockedRewardIds = new HashSet<>();
        private boolean hasPerfectQuiz;
        private String buddyCharacterType = "female";

        public StudentRecord(String name, String section, int xp, int completedQuizzes) {
            this.name = name;
            this.section = section;
            this.xp = xp;
            this.completedQuizzes = completedQuizzes;
        }

        public String getName() { return name; }
        public String getSection() { return section; }
        public int getXp() { return xp; }
        public int getCompletedQuizzes() { return completedQuizzes; }
        public int getAverageQuizScore() {
            return totalQuestions == 0
                    ? 0
                    : (int) Math.round(totalCorrectAnswers * 100.0 / totalQuestions);
        }
        public double getAccuracy() {
            return totalQuestions == 0
                    ? 0.0
                    : totalCorrectAnswers * 100.0 / totalQuestions;
        }
        public int getDayStreak() { return dayStreak; }
        public boolean hasPerfectQuiz() { return hasPerfectQuiz; }
        public String getBuddyCharacterType() { return buddyCharacterType; }
        public void setBuddyCharacterType(String characterType) {
            if (characterType == null
                    || (!"male".equalsIgnoreCase(characterType)
                            && !"female".equalsIgnoreCase(characterType))) {
                throw new IllegalArgumentException("Buddy character type must be male or female.");
            }
            buddyCharacterType = characterType.toLowerCase(java.util.Locale.ROOT);
        }
        public boolean hasReward(String rewardId) {
            return unlockedRewardIds.contains(rewardId);
        }
        private boolean unlockReward(String rewardId) {
            return unlockedRewardIds.add(rewardId);
        }
        public List<String> getRecentActivity() {
            return Collections.unmodifiableList(new ArrayList<>(recentActivity));
        }
        public int getLevel() { return (xp / 250) + 1; }
        public int getXpToNextLevel() { return 250 - (xp % 250); }
        public void addRecentActivity(String activity) {
            recentActivity.add(0, activity);
            while (recentActivity.size() > 8) recentActivity.remove(recentActivity.size() - 1);
        }
        public void setDayStreak(int dayStreak) { this.dayStreak = Math.max(0, dayStreak); }

        public void addPoints(int points) {
            xp += points;
            completedQuizzes++;
            dayStreak = Math.max(1, dayStreak + 1);
            addRecentActivity("Quiz completed - +" + points + " XP");
        }

        private void recordQuizResult(int points, int correctAnswers, int questionCount) {
            if (points < 0 || questionCount <= 0
                    || correctAnswers < 0 || correctAnswers > questionCount) {
                throw new IllegalArgumentException("Invalid quiz result.");
            }
            xp += points;
            completedQuizzes++;
            totalCorrectAnswers += correctAnswers;
            totalQuestions += questionCount;
            hasPerfectQuiz |= correctAnswers == questionCount;
            dayStreak = Math.max(1, dayStreak + 1);
            addRecentActivity("Quiz completed - " + correctAnswers + "/" + questionCount
                    + " correct (" + points + " XP)");
        }
    }

    private String currentUserName = "Student";
    private String currentSection = "OOP101";
    private StudentRecord currentStudent;
    private boolean demoTeacherSession;

    private final List<StudentRecord> studentRecords = new ArrayList<>();
    private final Map<String, DefaultListModel<String>> sectionAssignments = new HashMap<>();
    private final Map<String, Map<String, TeacherQuiz>> teacherQuizzes = new HashMap<>();
    private final Map<String, Integer> courseProgress = new HashMap<>();
    private final Set<String> startedCourses = new HashSet<>();
    private final CourseCatalog courseCatalog = new CourseCatalog();
    private final File progressFile = new File("data/course-progress.properties");
    private final File tutorialFile = new File("data/student-tutorial.properties");
    private final File studentProgressFile = new File("data/student-progress.properties");

    public UserSession() {
        loadCourseProgress();
    }

    public void loginStudent(String name, String section) {
        this.currentUserName = name.trim();
        this.currentSection = section.trim().toUpperCase();

        StudentRecord studentRecord = findStudent(this.currentUserName, this.currentSection);
        if (studentRecord == null) {
            studentRecord = new StudentRecord(this.currentUserName, this.currentSection, 0, 0);
            studentRecords.add(studentRecord);
        }
        loadStudentProgress(studentRecord);

        this.currentStudent = studentRecord;
        this.demoTeacherSession = false;
    }

    private StudentRecord findStudent(String name, String section) {
        for (StudentRecord student : studentRecords) {
            if (student.getName().equalsIgnoreCase(name)
                    && student.getSection().equalsIgnoreCase(section)) {
                return student;
            }
        }
        return null;
    }

    private void ensureDemoStudents(String section) {
        if (getStudentsInSection(section).isEmpty()) {
            StudentRecord angel = new StudentRecord("Angel", section, 1250, 8);
            angel.recordQuizResult(250, 18, 20);
            angel.setDayStreak(5);
            angel.addRecentActivity("Roadmap: OOP Basics - lesson completed");
            StudentRecord carlo = new StudentRecord("Carlo", section, 980, 6);
            carlo.recordQuizResult(180, 14, 18);
            carlo.setDayStreak(3);
            carlo.addRecentActivity("Completed Timed Quiz");
            StudentRecord juana = new StudentRecord("Juana", section, 760, 5);
            juana.recordQuizResult(120, 11, 16);
            juana.setDayStreak(2);
            juana.addRecentActivity("Earned Quiz Starter badge");
            studentRecords.add(angel);
            studentRecords.add(carlo);
            studentRecords.add(juana);
        }
    }

    public void loginDemoTeacher(String name, String section) {
        this.currentUserName = name.trim();
        this.currentSection = section.trim().toUpperCase();
        this.currentStudent = null;
        this.demoTeacherSession = true;
        ensureDemoStudents(this.currentSection);
    }

    public void logout() {
        currentUserName = "";
        currentSection = "";
        currentStudent = null;
        demoTeacherSession = false;
    }

    public StudentRecord getCurrentStudent() {
        if (currentStudent == null) {
            throw new IllegalStateException("No student is currently logged in.");
        }
        return currentStudent;
    }

    public boolean isStudentSession() {
        return currentStudent != null;
    }

    public boolean hasSeenStudentTutorial() {
        if (!isStudentSession()) return true;
        Properties tutorialProperties = loadTutorialProperties();
        return Boolean.parseBoolean(
                tutorialProperties.getProperty(createStudentTutorialKey()));
    }

    public void markStudentTutorialSeen() {
        if (!isStudentSession()) return;
        Properties tutorialProperties = loadTutorialProperties();
        tutorialProperties.setProperty(createStudentTutorialKey(), "true");
        saveTutorialProperties(tutorialProperties);
    }

    private String createStudentTutorialKey() {
        return currentSection.trim().toUpperCase()
                + "." + currentUserName.trim().replace(" ", "_").toLowerCase();
    }

    private Properties loadTutorialProperties() {
        Properties tutorialProperties = new Properties();
        if (!tutorialFile.isFile()) return tutorialProperties;
        try (FileInputStream inputStream = new FileInputStream(tutorialFile)) {
            tutorialProperties.load(inputStream);
        } catch (IOException ignored) {
        }
        return tutorialProperties;
    }

    private void saveTutorialProperties(Properties tutorialProperties) {
        File parent = tutorialFile.getParentFile();
        if (parent != null && !parent.exists() && !parent.mkdirs()) return;
        try (FileOutputStream outputStream = new FileOutputStream(tutorialFile)) {
            tutorialProperties.store(outputStream, "Learn to Code student tutorials");
        } catch (IOException ignored) {
        }
    }

    private void loadStudentProgress(StudentRecord student) {
        if (!studentProgressFile.isFile()) return;
        Properties properties = new Properties();
        try (FileInputStream inputStream = new FileInputStream(studentProgressFile)) {
            properties.load(inputStream);
        } catch (IOException ioException) {
            throw new IllegalStateException("Unable to load saved student progress.", ioException);
        }

        String prefix = getStudentProgressPrefix(student);
        if (!properties.containsKey(prefix + ".xp")) return;
        try {
            student.xp = Integer.parseInt(properties.getProperty(prefix + ".xp", "0"));
            student.completedQuizzes =
                    Integer.parseInt(properties.getProperty(prefix + ".quizzes", "0"));
            student.totalCorrectAnswers =
                    Long.parseLong(properties.getProperty(prefix + ".correct", "0"));
            student.totalQuestions =
                    Long.parseLong(properties.getProperty(prefix + ".questions", "0"));
            student.dayStreak =
                    Integer.parseInt(properties.getProperty(prefix + ".streak", "0"));
            student.hasPerfectQuiz =
                    Boolean.parseBoolean(properties.getProperty(prefix + ".perfect", "false"));
            student.setBuddyCharacterType(properties.getProperty(prefix + ".buddy", "female"));
            String savedRewards = properties.getProperty(prefix + ".rewards", "");
            if (!savedRewards.isEmpty()) {
                student.unlockedRewardIds.addAll(java.util.Arrays.asList(savedRewards.split(",")));
            }
        } catch (NumberFormatException numberFormatException) {
            throw new IllegalStateException("Saved student progress contains invalid values.",
                    numberFormatException);
        }
    }

    private void saveStudentProgress(StudentRecord student) {
        Properties properties = new Properties();
        if (studentProgressFile.isFile()) {
            try (FileInputStream inputStream = new FileInputStream(studentProgressFile)) {
                properties.load(inputStream);
            } catch (IOException ioException) {
                throw new IllegalStateException("Unable to read saved student progress.", ioException);
            }
        }

        String prefix = getStudentProgressPrefix(student);
        properties.setProperty(prefix + ".xp", Integer.toString(student.xp));
        properties.setProperty(prefix + ".quizzes", Integer.toString(student.completedQuizzes));
        properties.setProperty(prefix + ".correct", Long.toString(student.totalCorrectAnswers));
        properties.setProperty(prefix + ".questions", Long.toString(student.totalQuestions));
        properties.setProperty(prefix + ".streak", Integer.toString(student.dayStreak));
        properties.setProperty(prefix + ".perfect", Boolean.toString(student.hasPerfectQuiz));
        properties.setProperty(prefix + ".buddy", student.buddyCharacterType);
        properties.setProperty(prefix + ".rewards", String.join(",", student.unlockedRewardIds));

        File parent = studentProgressFile.getParentFile();
        if (parent != null && !parent.exists() && !parent.mkdirs()) {
            throw new IllegalStateException("Unable to create the student progress directory.");
        }
        try (FileOutputStream outputStream = new FileOutputStream(studentProgressFile)) {
            properties.store(outputStream, "Learn to Code student progress and rewards");
        } catch (IOException ioException) {
            throw new IllegalStateException("Unable to save student progress.", ioException);
        }
    }

    private String getStudentProgressPrefix(StudentRecord student) {
        String encodedName = Base64.getUrlEncoder().withoutPadding().encodeToString(
                student.getName().toLowerCase(java.util.Locale.ROOT)
                        .getBytes(StandardCharsets.UTF_8));
        return "student." + student.getSection().toUpperCase(java.util.Locale.ROOT)
                + "." + encodedName;
    }

    public void addExperiencePoints(int points) {
        getCurrentStudent().addPoints(points);
    }

    public void addExperiencePoints(int points, int correctAnswers, int questionCount) {
        recordQuizCompletion(points, correctAnswers, questionCount);
    }

    public List<String> recordQuizCompletion(int points, int correctAnswers, int questionCount) {
        StudentRecord student = getCurrentStudent();
        student.recordQuizResult(points, correctAnswers, questionCount);
        List<String> newlyUnlocked = new ArrayList<>();
        for (Reward reward : Reward.getAchievements()) {
            if (!student.hasReward(reward.getId())
                    && reward.isUnlocked(student.getCompletedQuizzes(),
                            student.hasPerfectQuiz(), student.getDayStreak(), student.getXp())) {
                student.unlockReward(reward.getId());
                student.addRecentActivity("Achievement unlocked: " + reward.getName());
                newlyUnlocked.add(reward.getName());
            }
        }
        saveStudentProgress(student);
        return newlyUnlocked;
    }

    public void setCurrentBuddyCharacterType(String characterType) {
        StudentRecord student = getCurrentStudent();
        student.setBuddyCharacterType(characterType);
        saveStudentProgress(student);
    }

    public CourseCatalog getCourseCatalog() {
        return courseCatalog;
    }

    public int getCompletedCourseLessons(String courseName) {
        if (!isStudentSession()) return 0;
        String courseProgressKey = createCourseProgressKey(courseName);
        return Math.min(
                courseProgress.getOrDefault(courseProgressKey, 0),
                courseCatalog.getLessonCount(courseName));
    }

    public boolean hasStartedCourse(String courseName) {
        return isStudentSession() && startedCourses.contains(createCourseProgressKey(courseName));
    }

    public void startCourse(String courseName) {
        if (!isStudentSession() || !courseCatalog.getCourses().containsKey(courseName)) return;
        String courseProgressKey = createCourseProgressKey(courseName);
        startedCourses.add(courseProgressKey);
        courseProgress.putIfAbsent(courseProgressKey, 0);
        saveCourseProgress();
    }

    public void completeCourseLesson(String courseName, int lessonIndex) {
        if (!isStudentSession()) return;
        int total = courseCatalog.getLessonCount(courseName);
        if (total == 0) {
            throw new IllegalArgumentException("Unknown course: " + courseName);
        }
        String courseProgressKey = createCourseProgressKey(courseName);
        int completedLessonCount = courseProgress.getOrDefault(courseProgressKey, 0);
        if (lessonIndex != completedLessonCount || completedLessonCount >= total) return;
        courseProgress.put(courseProgressKey, completedLessonCount + 1);
        startedCourses.add(courseProgressKey);
        saveCourseProgress();
    }

    public String getDashboardCourse() {
        if (!isStudentSession()) return null;
        String firstStartedCourse = null;
        for (String courseName : courseCatalog.getCourses().keySet()) {
            if (!hasStartedCourse(courseName)) continue;
            if (firstStartedCourse == null) firstStartedCourse = courseName;
            int completedLessonCount = getCompletedCourseLessons(courseName);
            int totalLessonCount = courseCatalog.getLessonCount(courseName);
            if (completedLessonCount < totalLessonCount) {
                return courseName;
            }
        }
        return firstStartedCourse;
    }

    private String createCourseProgressKey(String courseName) {
        String safeCourseName = courseName.trim().replace(".", "_").replace(" ", "_") + "_Roadmap";
        return currentSection + "." + currentUserName.replace(" ", "_") + "." + safeCourseName;
    }

    private void loadCourseProgress() {
        if (!progressFile.isFile()) return;
        Properties courseProgressProperties = new Properties();
        try (FileInputStream inputStream = new FileInputStream(progressFile)) {
            courseProgressProperties.load(inputStream);
            for (String propertyKey : courseProgressProperties.stringPropertyNames()) {
                if (propertyKey.endsWith(".started")) {
                    if (Boolean.parseBoolean(courseProgressProperties.getProperty(propertyKey))) {
                        startedCourses.add(propertyKey.substring(
                                0, propertyKey.length() - ".started".length()));
                    }
                    continue;
                }
                try {
                    int completedLessonCount = Integer.parseInt(
                            courseProgressProperties.getProperty(propertyKey));
                    courseProgress.put(propertyKey, completedLessonCount);
                    if (completedLessonCount > 0) startedCourses.add(propertyKey);
                } catch (NumberFormatException ignored) {
                }
            }
        } catch (IOException ignored) {
        }
    }

    private void saveCourseProgress() {
        File parent = progressFile.getParentFile();
        if (parent != null && !parent.exists() && !parent.mkdirs()) {
            return;
        }
        Properties courseProgressProperties = new Properties();
        for (Map.Entry<String, Integer> progressEntry : courseProgress.entrySet()) {
            courseProgressProperties.setProperty(
                    progressEntry.getKey(), Integer.toString(progressEntry.getValue()));
        }
        for (String startedCourseKey : startedCourses) {
            courseProgressProperties.setProperty(startedCourseKey + ".started", "true");
        }
        try (FileOutputStream outputStream = new FileOutputStream(progressFile)) {
            courseProgressProperties.store(outputStream, "Learn to Code course progress");
        } catch (IOException ignored) {
        }
    }

    public DefaultListModel<String> getAssignmentsForSection(String section) {
        String sectionKey = section.trim().toUpperCase();
        sectionAssignments.putIfAbsent(sectionKey, new DefaultListModel<>());
        return sectionAssignments.get(sectionKey);
    }

    public boolean addTeacherQuiz(String section, TeacherQuiz quiz) {
        if (!demoTeacherSession) {
            throw new IllegalStateException("Only a teacher demo session can publish quizzes.");
        }
        String sectionKey = section.trim().toUpperCase();
        DefaultListModel<String> sectionAssignmentsList = getAssignmentsForSection(sectionKey);
        String assignmentLabel = quiz.getAssignmentLabel();
        for (int assignmentIndex = 0;
                assignmentIndex < sectionAssignmentsList.size(); assignmentIndex++) {
            if (sectionAssignmentsList.get(assignmentIndex).equalsIgnoreCase(assignmentLabel)) {
                return false;
            }
        }

        sectionAssignmentsList.addElement(assignmentLabel);
        teacherQuizzes.putIfAbsent(sectionKey, new HashMap<>());
        quiz.setStatus(TeacherQuiz.Status.PUBLISHED);
        teacherQuizzes.get(sectionKey).put(assignmentLabel, quiz);
        return true;
    }

    public List<TeacherQuiz> getTeacherQuizzes(String section) {
        Map<String, TeacherQuiz> quizzes = teacherQuizzes.get(section.trim().toUpperCase());
        return quizzes == null ? new ArrayList<>()
                : new ArrayList<>(quizzes.values());
    }

    public boolean setTeacherQuizStatus(String section, TeacherQuiz quiz, TeacherQuiz.Status status) {
        if (!demoTeacherSession) return false;
        Map<String, TeacherQuiz> quizzes = teacherQuizzes.get(section.trim().toUpperCase());
        if (quizzes == null || quiz == null || !quizzes.containsValue(quiz)) return false;
        quizzes.remove(quiz.getAssignmentLabel());
        quiz.setStatus(status);
        quizzes.put(quiz.getAssignmentLabel(), quiz);
        return true;
    }

    public boolean editTeacherQuiz(String section, TeacherQuiz quiz, String title,
                                   List<TeacherQuestion> questions) {
        if (!demoTeacherSession || quiz == null || title.trim().isEmpty()
                || questions == null || questions.isEmpty()) return false;
        Map<String, TeacherQuiz> quizzes = teacherQuizzes.get(section.trim().toUpperCase());
        if (quizzes == null || !quizzes.containsValue(quiz)) return false;
        quizzes.remove(quiz.getAssignmentLabel());
        quiz.setTitle(title.trim());
        quiz.setQuestions(questions);
        quizzes.put(quiz.getAssignmentLabel(), quiz);
        refreshAssignmentLabels(section);
        return true;
    }

    private void refreshAssignmentLabels(String section) {
        String sectionKey = section.trim().toUpperCase();
        DefaultListModel<String> labels = getAssignmentsForSection(sectionKey);
        labels.clear();
        Map<String, TeacherQuiz> quizzes = teacherQuizzes.get(sectionKey);
        if (quizzes != null) {
            for (TeacherQuiz quiz : quizzes.values()) labels.addElement(quiz.getAssignmentLabel());
        }
    }

    public void recordTeacherQuizAttempt(String section, TeacherQuiz quiz,
                                         int correctAnswers, int questionCount) {
        if (quiz != null) quiz.recordAttempt(correctAnswers, questionCount);
    }

    public boolean deleteTeacherQuiz(String section, String assignmentLabel) {
        if (!demoTeacherSession) {
            throw new IllegalStateException("Only a teacher demo session can delete activities.");
        }
        String sectionKey = section.trim().toUpperCase();
        DefaultListModel<String> sectionAssignmentsList = getAssignmentsForSection(sectionKey);
        if (!sectionAssignmentsList.removeElement(assignmentLabel)) {
            return false;
        }

        Map<String, TeacherQuiz> quizzesForSection = teacherQuizzes.get(sectionKey);
        if (quizzesForSection != null) {
            quizzesForSection.remove(assignmentLabel);
            if (quizzesForSection.isEmpty()) teacherQuizzes.remove(sectionKey);
        }
        if (sectionAssignmentsList.isEmpty()) sectionAssignments.remove(sectionKey);
        return true;
    }

    public void resetAllDemoData() {
        if (currentStudent != null || demoTeacherSession) {
            throw new IllegalStateException("Sign out before resetting demo data.");
        }
        try {
            Files.deleteIfExists(progressFile.toPath());
            Files.deleteIfExists(tutorialFile.toPath());
            Files.deleteIfExists(studentProgressFile.toPath());
        } catch (IOException ioException) {
            throw new IllegalStateException("Unable to clear saved application progress.", ioException);
        }

        studentRecords.clear();
        sectionAssignments.clear();
        teacherQuizzes.clear();
        courseProgress.clear();
        startedCourses.clear();
    }

    public TeacherQuiz getTeacherQuiz(String section, String assignmentLabel) {
        Map<String, TeacherQuiz> quizzesForSection =
                teacherQuizzes.get(section.trim().toUpperCase());
        return quizzesForSection == null ? null : quizzesForSection.get(assignmentLabel);
    }

    public List<StudentRecord> getStudentsInSection(String section) {
        List<StudentRecord> studentsInSection = new ArrayList<>();
        for (StudentRecord student : studentRecords) {
            if (student.getSection().equalsIgnoreCase(section)) {
                studentsInSection.add(student);
            }
        }
        studentsInSection.sort(
                (firstStudent, secondStudent) -> Integer.compare(
                        secondStudent.getXp(), firstStudent.getXp()));
        return studentsInSection;
    }

    public String getCurrentUserName() { return currentUserName; }
    public String getCurrentSection() { return currentSection; }
}
