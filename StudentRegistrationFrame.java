// StudentRegistrationFrame.java
import javax.swing.*;
import java.awt.*;

public class StudentRegistrationFrame extends JFrame {
    private JTextField usernameField, firstNameField, lastNameField, studentIdField;
    private JPasswordField passwordField, confirmPasswordField;
    private CourseRegistrationSystem system;
    private LoginFrame loginFrame;
    
    public StudentRegistrationFrame(CourseRegistrationSystem system, LoginFrame loginFrame) {
        this.system = system;
        this.loginFrame = loginFrame;
        
        setTitle("Student Registration");
        setSize(450, 450);
        setLocationRelativeTo(loginFrame);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        initComponents();
        setVisible(true);
    }
    
    private void initComponents() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        mainPanel.setBackground(new Color(240, 240, 240));
        
        JLabel titleLabel = new JLabel("Student Registration");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Add fields
        addField(mainPanel, "Username:", usernameField = new JTextField(20));
        addField(mainPanel, "Password:", passwordField = new JPasswordField(20));
        addField(mainPanel, "Confirm Password:", confirmPasswordField = new JPasswordField(20));
        addField(mainPanel, "First Name:", firstNameField = new JTextField(20));
        addField(mainPanel, "Last Name:", lastNameField = new JTextField(20));
        addField(mainPanel, "Student ID:", studentIdField = new JTextField(20));
        
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        buttonPanel.setBackground(new Color(240, 240, 240));
        
        JButton registerButton = new JButton("Register");
        registerButton.setPreferredSize(new Dimension(100, 30));
        registerButton.setBackground(new Color(92, 184, 92));
        registerButton.setForeground(Color.WHITE);
        registerButton.addActionListener(e -> handleRegistration());
        
        JButton cancelButton = new JButton("Cancel");
        cancelButton.setPreferredSize(new Dimension(100, 30));
        cancelButton.addActionListener(e -> dispose());
        
        buttonPanel.add(registerButton);
        buttonPanel.add(cancelButton);
        mainPanel.add(buttonPanel);
        
        add(mainPanel);
    }
    
    private void addField(JPanel panel, String labelText, JTextField field) {
        JPanel fieldPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        fieldPanel.setBackground(new Color(240, 240, 240));
        JLabel label = new JLabel(labelText);
        label.setPreferredSize(new Dimension(130, 25));
        fieldPanel.add(label);
        fieldPanel.add(field);
        panel.add(fieldPanel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
    }
    
    private void handleRegistration() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());
        String firstName = firstNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        String studentId = studentIdField.getText().trim();
        
        if (username.isEmpty() || password.isEmpty() || firstName.isEmpty() || 
            lastName.isEmpty() || studentId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields",
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match",
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Student student = new Student(username, password, firstName, lastName, studentId);
        system.addStudent(student);
        
        JOptionPane.showMessageDialog(this, "Registration successful! You can now login.",
            "Success", JOptionPane.INFORMATION_MESSAGE);
        dispose();
    }
}
