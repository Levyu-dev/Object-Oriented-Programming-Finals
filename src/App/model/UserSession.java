package App.model;

import Mascot.Reward;
import javax.swing.DefaultListModel;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Base64;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class UserSession {
    public static final int XP_PER_LEVEL = 250;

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
        private final String title;
        private final List<TeacherQuestion> questions;

        public TeacherQuiz(String title, List<TeacherQuestion> questions) {
            this.title = title;
            this.questions = Collections.unmodifiableList(new ArrayList<>(questions));
        }

        public String getTitle() { return title; }
        public List<TeacherQuestion> getQuestions() { return questions; }
        public String getAssignmentLabel() { return title + " (" + questions.size() + " Questions)"; }
    }

    public static class StudentRecord {
        private final String name;
        private final String section;
        private int xp;
        private int completedQuizzes;
        private long totalCorrectAnswers;
        private long totalQuestions;
        private int completedAccuracyQuizzes;
        private long completedAccuracyCorrectAnswers;
        private long completedAccuracyQuestions;
        private int currentStreak;
        private LocalDate lastQuizDate;
        private final Set<LocalDate> activityDates = new HashSet<>();
        private String mascotType = "MALE";
        private final Set<Reward.Achievement> earnedAchievements =
                EnumSet.noneOf(Reward.Achievement.class);
        private final Map<Reward.Achievement, LocalDateTime> achievementEarnedDates =
                new HashMap<>();

        public StudentRecord(String name, String section, int xp, int completedQuizzes) {
            this.name = name;
            this.section = section;
            this.xp = xp;
            this.completedQuizzes = completedQuizzes;
        }

        public String getName() { return name; }
        public String getSection() { return section; }
        public int getXp() { return xp; }
        public int getLevel() { return xp / XP_PER_LEVEL + 1; }
        public int getXpProgressToNextLevel() { return xp % XP_PER_LEVEL; }
        public int getXpRemainingToNextLevel() {
            return XP_PER_LEVEL - getXpProgressToNextLevel();
        }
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
        public int getCompletedAccuracyQuizzes() {
            return completedAccuracyQuizzes;
        }
        public int getCompletedAccuracyPercent() {
            return completedAccuracyQuestions == 0
                    ? 0
                    : (int) Math.round(
                            completedAccuracyCorrectAnswers * 100.0
                                    / completedAccuracyQuestions);
        }
        public int getCurrentStreak() { return currentStreak; }
        public int getActiveCurrentStreak() {
            LocalDate today = LocalDate.now();
            return lastQuizDate != null
                    && !lastQuizDate.isBefore(today.minusDays(1))
                    && !lastQuizDate.isAfter(today)
                    ? currentStreak
                    : 0;
        }
        public Set<LocalDate> getActivityDates() {
            return Collections.unmodifiableSet(new HashSet<>(activityDates));
        }
        public String getMascotType() { return mascotType; }
        public boolean hasAchievement(Reward.Achievement achievement) {
            return earnedAchievements.contains(achievement);
        }
        public Set<Reward.Achievement> getEarnedAchievements() {
            return Collections.unmodifiableSet(earnedAchievements);
        }
        public LocalDate getAchievementEarnedDate(Reward.Achievement achievement) {
            LocalDateTime earnedAt = achievementEarnedDates.get(achievement);
            return earnedAt == null ? null : earnedAt.toLocalDate();
        }
        public LocalDateTime getAchievementEarnedAt(Reward.Achievement achievement) {
            return achievementEarnedDates.get(achievement);
        }
        public List<Reward.Achievement> getRecentlyEarnedAchievements() {
            List<Reward.Achievement> recentAchievements =
                    new ArrayList<>(earnedAchievements);
            recentAchievements.sort((first, second) -> {
                LocalDateTime firstDate = achievementEarnedDates.get(first);
                LocalDateTime secondDate = achievementEarnedDates.get(second);
                if (firstDate == null) return secondDate == null ? 0 : 1;
                if (secondDate == null) return -1;
                return secondDate.compareTo(firstDate);
            });
            return Collections.unmodifiableList(recentAchievements);
        }

        public void addPoints(int points) {
            xp += points;
            completedQuizzes++;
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
    private final File rewardFile = new File("data/student-rewards.properties");
    private final Properties rewardProperties = new Properties();
    private boolean rewardDataWritable = true;

    public UserSession() {
        loadStudentRewards();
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

    public void loginDemoTeacher(String name, String section) {
        this.currentUserName = name.trim();
        this.currentSection = section.trim().toUpperCase();
        this.currentStudent = null;
        this.demoTeacherSession = true;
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

    private void loadStudentRewards() {
        if (!rewardFile.isFile()) {
            return;
        }
        try (FileInputStream inputStream = new FileInputStream(rewardFile)) {
            rewardProperties.load(inputStream);
        } catch (IOException | IllegalArgumentException exception) {
            rewardDataWritable = false;
            System.err.println("Unable to read student rewards from "
                    + rewardFile.getPath() + ": " + exception.getMessage());
            return;
        }

        for (String propertyKey : rewardProperties.stringPropertyNames()) {
            if (!propertyKey.startsWith("student.") || !propertyKey.endsWith(".xp")) {
                continue;
            }
            String studentKey = propertyKey.substring(
                    0, propertyKey.length() - ".xp".length());
            String[] keyParts = studentKey.split("\\.");
            if (keyParts.length != 3) {
                System.err.println("Ignoring malformed student reward key: " + studentKey);
                continue;
            }

            try {
                String section = rewardProperties.getProperty(
                        studentKey + ".section", decodeStudentKeyPart(keyParts[1]));
                String name = rewardProperties.getProperty(
                        studentKey + ".name", decodeStudentKeyPart(keyParts[2]));
                int xp = Integer.parseInt(rewardProperties.getProperty(studentKey + ".xp"));
                int completedQuizzes = Integer.parseInt(
                        rewardProperties.getProperty(studentKey + ".completedQuizzes", "0"));
                long totalCorrectAnswers = Long.parseLong(
                        rewardProperties.getProperty(studentKey + ".totalCorrectAnswers", "0"));
                long totalQuestions = Long.parseLong(
                        rewardProperties.getProperty(studentKey + ".totalQuestions", "0"));
                int completedAccuracyQuizzes = Integer.parseInt(
                        rewardProperties.getProperty(
                                studentKey + ".completedAccuracyQuizzes", "0"));
                long completedAccuracyCorrectAnswers = Long.parseLong(
                        rewardProperties.getProperty(
                                studentKey + ".completedAccuracyCorrectAnswers", "0"));
                long completedAccuracyQuestions = Long.parseLong(
                        rewardProperties.getProperty(
                                studentKey + ".completedAccuracyQuestions", "0"));
                int currentStreak = Integer.parseInt(
                        rewardProperties.getProperty(studentKey + ".currentStreak", "0"));
                if (xp < 0 || completedQuizzes < 0 || totalCorrectAnswers < 0
                        || totalQuestions < totalCorrectAnswers || currentStreak < 0
                        || completedAccuracyQuizzes < 0
                        || completedAccuracyQuizzes > completedQuizzes
                        || completedAccuracyCorrectAnswers < 0
                        || completedAccuracyQuestions < completedAccuracyCorrectAnswers) {
                    throw new IllegalArgumentException("Student reward values are out of range.");
                }

                StudentRecord student = new StudentRecord(name, section, xp, completedQuizzes);
                student.totalCorrectAnswers = totalCorrectAnswers;
                student.totalQuestions = totalQuestions;
                student.completedAccuracyQuizzes = completedAccuracyQuizzes;
                student.completedAccuracyCorrectAnswers = completedAccuracyCorrectAnswers;
                student.completedAccuracyQuestions = completedAccuracyQuestions;
                student.currentStreak = currentStreak;
                String lastQuizDate = rewardProperties.getProperty(
                        studentKey + ".lastQuizDate", "");
                if (!lastQuizDate.isEmpty()) {
                    student.lastQuizDate = LocalDate.parse(lastQuizDate);
                    student.activityDates.add(student.lastQuizDate);
                }
                String savedActivityDates = rewardProperties.getProperty(
                        studentKey + ".activityDates", "");
                if (!savedActivityDates.isEmpty()) {
                    for (String savedDate : savedActivityDates.split(",")) {
                        try {
                            student.activityDates.add(LocalDate.parse(savedDate));
                        } catch (DateTimeParseException invalidActivityDate) {
                            System.err.println("Ignoring invalid saved activity date for "
                                    + studentKey + ": " + savedDate);
                        }
                    }
                }
                String mascotType = rewardProperties.getProperty(studentKey + ".mascotType", "MALE");
                if ("MALE".equals(mascotType) || "FEMALE".equals(mascotType)) {
                    student.mascotType = mascotType;
                }
                String achievements = rewardProperties.getProperty(
                        studentKey + ".achievements", "");
                if (!achievements.isEmpty()) {
                    for (String achievementName : achievements.split(",")) {
                        try {
                            student.earnedAchievements.add(
                                    Reward.Achievement.valueOf(achievementName));
                        } catch (IllegalArgumentException invalidAchievement) {
                            System.err.println("Ignoring unknown saved achievement: "
                                    + achievementName);
                        }
                    }
                }
                for (Reward.Achievement achievement : student.earnedAchievements) {
                    String earnedAt = rewardProperties.getProperty(
                            studentKey + ".achievement." + achievement.name() + ".date", "");
                    if (!earnedAt.isEmpty()) {
                        student.achievementEarnedDates.put(
                                achievement, parseAchievementEarnedAt(earnedAt));
                    }
                }
                studentRecords.add(student);
            } catch (IllegalArgumentException exception) {
                System.err.println("Ignoring invalid saved student rewards for "
                        + studentKey + ": " + exception.getMessage());
            }
        }
    }

    private String decodeStudentKeyPart(String encodedPart) {
        return new String(
                Base64.getUrlDecoder().decode(encodedPart),
                StandardCharsets.UTF_8);
    }

    private LocalDateTime parseAchievementEarnedAt(String value) {
        try {
            return LocalDateTime.parse(value);
        } catch (DateTimeParseException dateTimeException) {
            return LocalDate.parse(value).atStartOfDay();
        }
    }

    private String createStudentRewardKey(StudentRecord student) {
        return "student."
                + encodeStudentKeyPart(student.getSection().toUpperCase(Locale.ROOT)) + "."
                + encodeStudentKeyPart(student.getName().toLowerCase(Locale.ROOT));
    }

    private String encodeStudentKeyPart(String value) {
        return Base64.getUrlEncoder().withoutPadding()
                .encodeToString(value.getBytes(StandardCharsets.UTF_8));
    }

    private void saveStudentRewards(StudentRecord student) {
        if (!rewardDataWritable) {
            throw new IllegalStateException(
                    "Student rewards could not be loaded; saved data was left unchanged.");
        }
        File parent = rewardFile.getParentFile();
        if (parent != null && !parent.exists() && !parent.mkdirs()) {
            throw new IllegalStateException(
                    "Unable to create the student rewards directory: " + parent.getPath());
        }

        String studentKey = createStudentRewardKey(student);
        rewardProperties.setProperty(studentKey + ".xp", Integer.toString(student.getXp()));
        rewardProperties.setProperty(studentKey + ".name", student.getName());
        rewardProperties.setProperty(studentKey + ".section", student.getSection());
        rewardProperties.setProperty(
                studentKey + ".completedQuizzes",
                Integer.toString(student.getCompletedQuizzes()));
        rewardProperties.setProperty(
                studentKey + ".totalCorrectAnswers",
                Long.toString(student.totalCorrectAnswers));
        rewardProperties.setProperty(
                studentKey + ".totalQuestions", Long.toString(student.totalQuestions));
        rewardProperties.setProperty(
                studentKey + ".completedAccuracyQuizzes",
                Integer.toString(student.completedAccuracyQuizzes));
        rewardProperties.setProperty(
                studentKey + ".completedAccuracyCorrectAnswers",
                Long.toString(student.completedAccuracyCorrectAnswers));
        rewardProperties.setProperty(
                studentKey + ".completedAccuracyQuestions",
                Long.toString(student.completedAccuracyQuestions));
        rewardProperties.setProperty(
                studentKey + ".currentStreak", Integer.toString(student.currentStreak));
        rewardProperties.setProperty(
                studentKey + ".lastQuizDate",
                student.lastQuizDate == null ? "" : student.lastQuizDate.toString());
        List<LocalDate> sortedActivityDates = new ArrayList<>(student.activityDates);
        Collections.sort(sortedActivityDates);
        StringBuilder savedActivityDates = new StringBuilder();
        for (LocalDate activityDate : sortedActivityDates) {
            if (savedActivityDates.length() > 0) {
                savedActivityDates.append(',');
            }
            savedActivityDates.append(activityDate);
        }
        rewardProperties.setProperty(
                studentKey + ".activityDates", savedActivityDates.toString());
        rewardProperties.setProperty(studentKey + ".mascotType", student.mascotType);

        StringBuilder savedAchievements = new StringBuilder();
        for (Reward.Achievement achievement : student.earnedAchievements) {
            if (savedAchievements.length() > 0) {
                savedAchievements.append(',');
            }
            savedAchievements.append(achievement.name());
        }
        rewardProperties.setProperty(
                studentKey + ".achievements", savedAchievements.toString());
        for (Map.Entry<Reward.Achievement, LocalDateTime> earnedDate
                : student.achievementEarnedDates.entrySet()) {
            rewardProperties.setProperty(
                    studentKey + ".achievement." + earnedDate.getKey().name() + ".date",
                    earnedDate.getValue().toString());
        }

        try (FileOutputStream outputStream = new FileOutputStream(rewardFile)) {
            rewardProperties.store(outputStream, "Learn to Code student rewards");
        } catch (IOException exception) {
            throw new IllegalStateException(
                    "Unable to save student rewards: " + exception.getMessage(), exception);
        }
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

    public void addExperiencePoints(int points) {
        StudentRecord student = getCurrentStudent();
        student.addPoints(points);
        saveStudentRewards(student);
    }

    public void addExperiencePoints(int points, int correctAnswers, int questionCount) {
        recordQuizResult(points, correctAnswers, questionCount, questionCount, true);
    }

    public List<Reward.Achievement> recordQuizResult(
            int points,
            int correctAnswers,
            int questionCount,
            int answeredQuestionCount,
            boolean completed) {
        if (points < 0 || questionCount <= 0
                || answeredQuestionCount < 0 || answeredQuestionCount > questionCount
                || correctAnswers < 0 || correctAnswers > answeredQuestionCount) {
            throw new IllegalArgumentException("Invalid quiz result.");
        }

        StudentRecord student = getCurrentStudent();
        student.xp += points;
        student.totalCorrectAnswers += correctAnswers;
        student.totalQuestions += completed ? questionCount : answeredQuestionCount;
        List<Reward.Achievement> newlyUnlocked = Collections.emptyList();
        if (completed) {
            LocalDate quizDate = LocalDate.now();
            student.completedQuizzes++;
            student.completedAccuracyQuizzes++;
            student.completedAccuracyCorrectAnswers += correctAnswers;
            student.completedAccuracyQuestions += questionCount;
            updateQuizStreak(student, quizDate);
            student.activityDates.add(quizDate);
            boolean perfectRun = answeredQuestionCount == questionCount
                    && correctAnswers == questionCount;
            newlyUnlocked = Reward.getNewlyUnlocked(
                    student.completedQuizzes,
                    student.xp,
                    student.currentStreak,
                    student.earnedAchievements,
                    perfectRun,
                    student.completedAccuracyQuizzes,
                    student.completedAccuracyCorrectAnswers,
                    student.completedAccuracyQuestions);
            student.earnedAchievements.addAll(newlyUnlocked);
            LocalDateTime earnedAt = LocalDateTime.now();
            for (Reward.Achievement achievement : newlyUnlocked) {
                student.achievementEarnedDates.put(achievement, earnedAt);
            }
        }
        saveStudentRewards(student);
        return newlyUnlocked;
    }

    public String getMascotType() {
        return getCurrentStudent().mascotType;
    }

    public void setMascotType(String mascotType) {
        if (!"MALE".equals(mascotType) && !"FEMALE".equals(mascotType)) {
            throw new IllegalArgumentException("Mascot type must be MALE or FEMALE.");
        }
        StudentRecord student = getCurrentStudent();
        if (student.mascotType.equals(mascotType)) {
            return;
        }
        student.mascotType = mascotType;
        saveStudentRewards(student);
    }

    public Set<Reward.Achievement> getEarnedAchievements() {
        return getCurrentStudent().getEarnedAchievements();
    }

    private void updateQuizStreak(StudentRecord student, LocalDate quizDate) {
        if (student.lastQuizDate == null) {
            student.currentStreak = 1;
        } else if (quizDate.isAfter(student.lastQuizDate)) {
            student.currentStreak = quizDate.equals(student.lastQuizDate.plusDays(1))
                    ? student.currentStreak + 1
                    : 1;
        }
        student.lastQuizDate = quizDate;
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
        teacherQuizzes.get(sectionKey).put(assignmentLabel, quiz);
        return true;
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
            Files.deleteIfExists(rewardFile.toPath());
        } catch (IOException ioException) {
            throw new IllegalStateException("Unable to clear saved demo data.", ioException);
        }

        studentRecords.clear();
        rewardProperties.clear();
        rewardDataWritable = true;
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
