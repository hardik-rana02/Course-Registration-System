// Course.java - Course entity
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Course implements Serializable {
    private String courseId;
    private String courseName;
    private String instructor;
    private int section;
    private String location;
    private int maxStudents;
    private List<Student> enrolledStudents;
    
    public Course(String courseId, String courseName, String instructor, 
                  int section, String location, int maxStudents) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.instructor = instructor;
        this.section = section;
        this.location = location;
        this.maxStudents = maxStudents;
        this.enrolledStudents = new ArrayList<>();
    }
    
    public boolean isFull() {
        return enrolledStudents.size() >= maxStudents;
    }
    
    public boolean addStudent(Student student) {
        if (!isFull() && !enrolledStudents.contains(student)) {
            enrolledStudents.add(student);
            return true;
        }
        return false;
    }
    
    public boolean removeStudent(Student student) {
        return enrolledStudents.remove(student);
    }
    
    public int getCurrentEnrollment() {
        return enrolledStudents.size();
    }
    
    public List<Student> getEnrolledStudents() {
        return new ArrayList<>(enrolledStudents);
    }
    
    // Getters and setters
    public String getCourseId() { return courseId; }
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
    public String getInstructor() { return instructor; }
    public void setInstructor(String instructor) { this.instructor = instructor; }
    public int getSection() { return section; }
    public void setSection(int section) { this.section = section; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public int getMaxStudents() { return maxStudents; }
    public void setMaxStudents(int maxStudents) { this.maxStudents = maxStudents; }
    
    @Override
    public String toString() {
        return String.format("Course ID: %s | Name: %s | Section: %d | Instructor: %s | " +
                           "Location: %s | Enrolled: %d/%d",
                           courseId, courseName, section, instructor, location,
                           getCurrentEnrollment(), maxStudents);
    }
}
