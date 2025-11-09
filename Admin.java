// Admin.java - Admin user implementation
import java.util.*;

public class Admin extends User implements AdminOperations {
    public Admin(String username, String password, String firstName, String lastName) {
        super(username, password, firstName, lastName);
    }

    @Override
    public Course createCourse(String courseId, String courseName, String instructor, int section, String location, int maxStudents) {
        return new Course(courseId, courseName, instructor, section, location, maxStudents);
    }

    @Override
    public boolean deleteCourse(List<Course> courses, String courseId) {
        return courses.removeIf(c -> c.getCourseId().equals(courseId));
    }

    @Override
    public void editCourse(Course course, String instructor, int section, String location, int maxStudents) {
        course.setInstructor(instructor);
        course.setSection(section);
        course.setLocation(location);
        course.setMaxStudents(maxStudents);
    }

    @Override
    public void displayCourseInfo(Course course) {
        System.out.println(course);
    }

    @Override
    public void viewAllCourses(List<Course> courses) {
        for (Course c : courses) {
            System.out.println(c);
        }
    }

    @Override
    public void viewFullCourses(List<Course> courses) {
        for (Course c : courses) {
            if (c.isFull()) System.out.println(c);
        }
    }

    @Override
    public void sortCoursesByEnrollment(List<Course> courses) {
        courses.sort((a, b) -> Integer.compare(b.getCurrentEnrollment(), a.getCurrentEnrollment()));
    }
}
