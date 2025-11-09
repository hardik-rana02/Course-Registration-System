// CourseRegistrationSystem.java -
import java.util.*;
import java.util.stream.Collectors;

public class CourseRegistrationSystem {
    private final List<Course> courses;
    private final List<Student> students;
    private final Admin admin;

    public CourseRegistrationSystem() {
        this.courses = new ArrayList<>();
        this.students = new ArrayList<>();
        this.admin = new Admin("admin", "admin123", "System", "Administrator");
        initializeSampleData();
    }

    private void initializeSampleData() {
        courses.add(new Course("CS101", "Introduction to Programming", "Dr. Ramesh Kumar", 
                              1, "Room 101", 30));
        courses.add(new Course("CS102", "Data Structures", "Dr. Priya Sharma", 
                              1, "Room 102", 25));
        courses.add(new Course("MATH201", "Calculus I", "Prof. Anil Gupta", 
                              1, "Room 201", 40));
        courses.add(new Course("ENG101", "English Composition", "Dr. Neha Patel", 
                              1, "Room 301", 35));
        courses.add(new Course("PHY101", "Physics I", "Dr. Suresh Iyer", 
                              1, "Lab 201", 20));
    }

    // Admin authentication
    public boolean authenticateAdmin(String username, String password) {
        return admin != null && admin.getUsername().equals(username) && admin.authenticate(password);
    }

    // Student authentication
    public Student authenticateStudent(String username, String password) {
        return students.stream()
                .filter(s -> s.getUsername().equals(username) && s.authenticate(password))
                .findFirst()
                .orElse(null);
    }

    // Student management
    public void addStudent(Student student) {
        if (student == null) return;
        students.add(student);
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    // Course management
    public void addCourse(Course course) {
        if (course == null) return;
        // avoid duplicates by courseId
        if (findCourse(course.getCourseId()) == null) {
            courses.add(course);
        }
    }

    public boolean deleteCourse(String courseId) {
        return courses.removeIf(c -> c.getCourseId().equals(courseId));
    }

    public Course findCourse(String courseId) {
        if (courseId == null) return null;
        return courses.stream()
                .filter(c -> courseId.equals(c.getCourseId()))
                .findFirst()
                .orElse(null);
    }

    public List<Course> getAllCourses() {
        return new ArrayList<>(courses);
    }

    public List<Course> getAvailableCourses() {
        return courses.stream().filter(c -> !c.isFull()).collect(Collectors.toList());
    }

    public List<Course> getFullCourses() {
        return courses.stream().filter(Course::isFull).collect(Collectors.toList());
    }
}
