// StudentOperations.java - Interface for student operations
public interface StudentOperations {
    boolean registerForCourse(Course course);
    boolean dropCourse(Course course);
    void viewRegisteredCourses();
}
