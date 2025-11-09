// StudentFrame.java
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;

public class StudentFrame extends JFrame {
    private CourseRegistrationSystem system;
    private Student student;
    private JTable availableCoursesTable, myCoursesTable;
    private DefaultTableModel availableTableModel, myCoursesTableModel;
    
    public StudentFrame(CourseRegistrationSystem system, Student student) {
        this.system = system;
        this.student = student;
        
        setTitle("Student Dashboard - " + student.getFullName());
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        initComponents();
        refreshTables();
        setVisible(true);
    }
    
    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        
        // Top Panel
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(92, 184, 92));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel titleLabel = new JLabel("Welcome, " + student.getFullName());
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        
        JButton logoutButton = new JButton("Logout");
        logoutButton.setBackground(new Color(217, 83, 79));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.addActionListener(e -> logout());
        
        topPanel.add(titleLabel, BorderLayout.WEST);
        topPanel.add(logoutButton, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);
        
        // Center Panel - Split into two sections
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        splitPane.setDividerLocation(350);
        
        // Available Courses Panel
        JPanel availablePanel = new JPanel(new BorderLayout());
        availablePanel.setBorder(BorderFactory.createTitledBorder("Available Courses"));
        
        String[] columns = {"Course ID", "Course Name", "Instructor", "Section", 
                           "Location", "Enrolled/Max", "Status"};
        availableTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        availableCoursesTable = new JTable(availableTableModel);
        availableCoursesTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        availableCoursesTable.setRowHeight(25);
        
        JScrollPane availableScrollPane = new JScrollPane(availableCoursesTable);
        availablePanel.add(availableScrollPane, BorderLayout.CENTER);
        
        // Button panel for available courses
        JPanel availableButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton registerButton = new JButton("Register for Selected Course");
        registerButton.setBackground(new Color(92, 184, 92));
        registerButton.setForeground(Color.WHITE);
        registerButton.addActionListener(e -> registerForCourse());
        availableButtonPanel.add(registerButton);
        availablePanel.add(availableButtonPanel, BorderLayout.SOUTH);
        
        // My Courses Panel
        JPanel myCoursesPanel = new JPanel(new BorderLayout());
        myCoursesPanel.setBorder(BorderFactory.createTitledBorder("My Registered Courses"));
        
        String[] myCourseColumns = {"Course ID", "Course Name", "Instructor", 
                                   "Section", "Location"};
        myCoursesTableModel = new DefaultTableModel(myCourseColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        myCoursesTable = new JTable(myCoursesTableModel);
        myCoursesTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        myCoursesTable.setRowHeight(25);
        
        JScrollPane myCoursesScrollPane = new JScrollPane(myCoursesTable);
        myCoursesPanel.add(myCoursesScrollPane, BorderLayout.CENTER);
        
        // Button panel for my courses
        JPanel myCoursesButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton dropButton = new JButton("Drop Selected Course");
        dropButton.setBackground(new Color(217, 83, 79));
        dropButton.setForeground(Color.WHITE);
        dropButton.addActionListener(e -> dropCourse());
        myCoursesButtonPanel.add(dropButton);
        myCoursesPanel.add(myCoursesButtonPanel, BorderLayout.SOUTH);
        
        splitPane.setTopComponent(availablePanel);
        splitPane.setBottomComponent(myCoursesPanel);
        add(splitPane, BorderLayout.CENTER);
    }
    
    private void registerForCourse() {
        int selectedRow = availableCoursesTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a course to register",
                "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String courseId = (String) availableTableModel.getValueAt(selectedRow, 0);
        Course course = system.findCourse(courseId);
        
        if (course != null) {
            if (student.getRegisteredCourses().contains(course)) {
                JOptionPane.showMessageDialog(this, "You are already registered for this course",
                    "Information", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            
            if (course.isFull()) {
                JOptionPane.showMessageDialog(this, "This course is full",
                    "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            if (student.registerForCourse(course)) {
                JOptionPane.showMessageDialog(this, 
                    "Successfully registered for " + course.getCourseName(),
                    "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshTables();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to register for course",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void dropCourse() {
        int selectedRow = myCoursesTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a course to drop",
                "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String courseId = (String) myCoursesTableModel.getValueAt(selectedRow, 0);
        Course course = system.findCourse(courseId);
        
        if (course != null) {
            int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to drop " + course.getCourseName() + "?",
                "Confirm Drop", JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                if (student.dropCourse(course)) {
                    JOptionPane.showMessageDialog(this, 
                        "Successfully dropped " + course.getCourseName(),
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                    refreshTables();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to drop course",
                        "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
    
    private void refreshTables() {
        // Refresh available courses
        availableTableModel.setRowCount(0);
        for (Course course : system.getAllCourses()) {
            String status = course.isFull() ? "Full" : "Available";
            Object[] row = {
                course.getCourseId(),
                course.getCourseName(),
                course.getInstructor(),
                course.getSection(),
                course.getLocation(),
                course.getCurrentEnrollment() + "/" + course.getMaxStudents(),
                status
            };
            availableTableModel.addRow(row);
        }
        
        // Refresh my courses
        myCoursesTableModel.setRowCount(0);
        for (Course course : student.getRegisteredCourses()) {
            Object[] row = {
                course.getCourseId(),
                course.getCourseName(),
                course.getInstructor(),
                course.getSection(),
                course.getLocation()
            };
            myCoursesTableModel.addRow(row);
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
