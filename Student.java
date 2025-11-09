// Student.java
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Student extends User implements Serializable, StudentOperations {
    private String studentId;
    private List<Course> registeredCourses;
    
    public Student(String username, String password, String firstName, 
                   String lastName, String studentId) {
        super(username, password, firstName, lastName);
        this.studentId = studentId;
        this.registeredCourses = new ArrayList<>();
    }
    
    @Override
    public boolean registerForCourse(Course course) {
        if (course.isFull()) {
            System.out.println("Course is full!");
            return false;
        }
        if (registeredCourses.contains(course)) {
            System.out.println("Already registered for this course!");
            return false;
        }
        if (course.addStudent(this) && registeredCourses.add(course)) {
            System.out.println("Successfully registered for " + course.getCourseName());
            return true;
        }
        return false;
    }
    
    @Override
    public boolean dropCourse(Course course) {
        if (registeredCourses.remove(course) && course.removeStudent(this)) {
            System.out.println("Successfully dropped " + course.getCourseName());
            return true;
        }
        System.out.println("You are not registered for this course!");
        return false;
    }
    
    @Override
    public void viewRegisteredCourses() {
        if (registeredCourses.isEmpty()) {
            System.out.println("No courses registered.");
            return;
        }
        System.out.println("\nYour Registered Courses:");
        System.out.println("=".repeat(80));
        for (Course course : registeredCourses) {
            System.out.println(course);
        }
    }
    
    public String getStudentId() { return studentId; }
    public List<Course> getRegisteredCourses() { 
        return new ArrayList<>(registeredCourses); 
    }
}
