// AdminFrame.java
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;

public class AdminFrame extends JFrame {
    private CourseRegistrationSystem system;
    private JTable courseTable;
    private DefaultTableModel tableModel;
    
    public AdminFrame(CourseRegistrationSystem system) {
        this.system = system;
        
        setTitle("Admin Dashboard - Course Registration System");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        initComponents();
        refreshCourseTable();
        setVisible(true);
    }
    
    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        
        // Top Panel - Title and Logout
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(51, 122, 183));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel titleLabel = new JLabel("Admin Dashboard");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        
        JButton logoutButton = new JButton("Logout");
        logoutButton.setBackground(new Color(217, 83, 79));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.addActionListener(e -> logout());
        
        topPanel.add(titleLabel, BorderLayout.WEST);
        topPanel.add(logoutButton, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);
        
        // Center Panel - Course Table
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        String[] columns = {"Course ID", "Course Name", "Instructor", "Section", 
                           "Location", "Enrolled", "Max Students"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        courseTable = new JTable(tableModel);
        courseTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        courseTable.setRowHeight(25);
        courseTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        
        JScrollPane scrollPane = new JScrollPane(courseTable);
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);
        
        // Right Panel - Buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        addButton(buttonPanel, "Add Course", new Color(92, 184, 92), e -> addCourse());
        addButton(buttonPanel, "Edit Course", new Color(240, 173, 78), e -> editCourse());
        addButton(buttonPanel, "Delete Course", new Color(217, 83, 79), e -> deleteCourse());
        buttonPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        addButton(buttonPanel, "View Course Details", new Color(51, 122, 183), e -> viewCourseDetails());
        addButton(buttonPanel, "View Full Courses", new Color(91, 192, 222), e -> viewFullCourses());
        addButton(buttonPanel, "View All Students", new Color(119, 119, 119), e -> viewAllStudents());
        buttonPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        addButton(buttonPanel, "Refresh", new Color(51, 122, 183), e -> refreshCourseTable());
        
        add(buttonPanel, BorderLayout.EAST);
    }
    
    private void addButton(JPanel panel, String text, Color color, java.awt.event.ActionListener listener) {
        JButton button = new JButton(text);
        button.setMaximumSize(new Dimension(150, 35));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.addActionListener(listener);
        panel.add(button);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
    }
    
    private void addCourse() {
        JTextField courseIdField = new JTextField();
        JTextField courseNameField = new JTextField();
        JTextField instructorField = new JTextField();
        JTextField sectionField = new JTextField();
        JTextField locationField = new JTextField();
        JTextField maxStudentsField = new JTextField();
        
        Object[] message = {
            "Course ID:", courseIdField,
            "Course Name:", courseNameField,
            "Instructor:", instructorField,
            "Section:", sectionField,
            "Location:", locationField,
            "Max Students:", maxStudentsField
        };
        
        int option = JOptionPane.showConfirmDialog(this, message, "Add New Course",
            JOptionPane.OK_CANCEL_OPTION);
        
        if (option == JOptionPane.OK_OPTION) {
            try {
                String courseId = courseIdField.getText().trim();
                String courseName = courseNameField.getText().trim();
                String instructor = instructorField.getText().trim();
                int section = Integer.parseInt(sectionField.getText().trim());
                String location = locationField.getText().trim();
                int maxStudents = Integer.parseInt(maxStudentsField.getText().trim());
                
                if (courseId.isEmpty() || courseName.isEmpty() || instructor.isEmpty() || 
                    location.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please fill all fields",
                        "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                Course course = new Course(courseId, courseName, instructor, section, 
                                          location, maxStudents);
                system.addCourse(course);
                refreshCourseTable();
                
                JOptionPane.showMessageDialog(this, "Course added successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid number format",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void editCourse() {
        int selectedRow = courseTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a course to edit",
                "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String courseId = (String) tableModel.getValueAt(selectedRow, 0);
        Course course = system.findCourse(courseId);
        
        if (course != null) {
            JTextField instructorField = new JTextField(course.getInstructor());
            JTextField sectionField = new JTextField(String.valueOf(course.getSection()));
            JTextField locationField = new JTextField(course.getLocation());
            JTextField maxStudentsField = new JTextField(String.valueOf(course.getMaxStudents()));
            
            Object[] message = {
                "Instructor:", instructorField,
                "Section:", sectionField,
                "Location:", locationField,
                "Max Students:", maxStudentsField
            };
            
            int option = JOptionPane.showConfirmDialog(this, message, "Edit Course",
                JOptionPane.OK_CANCEL_OPTION);
            
            if (option == JOptionPane.OK_OPTION) {
                try {
                    course.setInstructor(instructorField.getText().trim());
                    course.setSection(Integer.parseInt(sectionField.getText().trim()));
                    course.setLocation(locationField.getText().trim());
                    course.setMaxStudents(Integer.parseInt(maxStudentsField.getText().trim()));
                    
                    refreshCourseTable();
                    JOptionPane.showMessageDialog(this, "Course updated successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "Invalid number format",
                        "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
    
    private void deleteCourse() {
        int selectedRow = courseTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a course to delete",
                "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String courseId = (String) tableModel.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this course?",
            "Confirm Delete", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            system.deleteCourse(courseId);
            refreshCourseTable();
            JOptionPane.showMessageDialog(this, "Course deleted successfully!",
                "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void viewCourseDetails() {
        int selectedRow = courseTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a course",
                "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String courseId = (String) tableModel.getValueAt(selectedRow, 0);
        Course course = system.findCourse(courseId);
        
        if (course != null) {
            StringBuilder details = new StringBuilder();
            details.append("Course ID: ").append(course.getCourseId()).append("\n");
            details.append("Course Name: ").append(course.getCourseName()).append("\n");
            details.append("Instructor: ").append(course.getInstructor()).append("\n");
            details.append("Section: ").append(course.getSection()).append("\n");
            details.append("Location: ").append(course.getLocation()).append("\n");
            details.append("Enrolled/Max: ").append(course.getCurrentEnrollment())
                   .append("/").append(course.getMaxStudents()).append("\n\n");
            details.append("Enrolled Students:\n");
            
            for (Student student : course.getEnrolledStudents()) {
                details.append("  - ").append(student.getFullName())
                       .append(" (ID: ").append(student.getStudentId()).append(")\n");
            }
            
            JTextArea textArea = new JTextArea(details.toString());
            textArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new Dimension(400, 300));
            
            JOptionPane.showMessageDialog(this, scrollPane, "Course Details",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void viewFullCourses() {
        List<Course> fullCourses = system.getFullCourses();
        
        if (fullCourses.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No full courses",
                "Information", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        StringBuilder message = new StringBuilder("Full Courses:\n\n");
        for (Course course : fullCourses) {
            message.append(course.getCourseId()).append(" - ")
                   .append(course.getCourseName()).append("\n");
        }
        
        JOptionPane.showMessageDialog(this, message.toString(), "Full Courses",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void viewAllStudents() {
        List<Student> students = system.getAllStudents();
        
        if (students.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No students registered",
                "Information", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        String[] columns = {"Student ID", "Name", "Username", "Enrolled Courses"};
        DefaultTableModel studentTableModel = new DefaultTableModel(columns, 0);
        
        for (Student student : students) {
            Object[] row = {
                student.getStudentId(),
                student.getFullName(),
                student.getUsername(),
                student.getRegisteredCourses().size()
            };
            studentTableModel.addRow(row);
        }
        
        JTable studentTable = new JTable(studentTableModel);
        JScrollPane scrollPane = new JScrollPane(studentTable);
        scrollPane.setPreferredSize(new Dimension(600, 400));
        
        JOptionPane.showMessageDialog(this, scrollPane, "All Students",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void refreshCourseTable() {
        tableModel.setRowCount(0);
        for (Course course : system.getAllCourses()) {
            Object[] row = {
                course.getCourseId(),
                course.getCourseName(),
                course.getInstructor(),
                course.getSection(),
                course.getLocation(),
                course.getCurrentEnrollment(),
                course.getMaxStudents()
            };
            tableModel.addRow(row);
        }
    }
    
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?",
            "Confirm Logout", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            new LoginFrame(system);
            dispose();
        }
    }
}
