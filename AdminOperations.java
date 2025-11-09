// AdminOperations.java - Interface for admin operations
import java.util.List;

public interface AdminOperations {
    Course createCourse(String courseId, String courseName, String instructor,
                       int section, String location, int maxStudents);
    boolean deleteCourse(List<Course> courses, String courseId);
    void editCourse(Course course, String instructor, int section, 
                   String location, int maxStudents);
    void displayCourseInfo(Course course);
    void viewAllCourses(List<Course> courses);
    void viewFullCourses(List<Course> courses);
    void sortCoursesByEnrollment(List<Course> courses);
}
