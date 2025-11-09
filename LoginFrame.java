// LoginFrame.java
import java.awt.*;
import javax.swing.*;

public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> userTypeCombo;
    private CourseRegistrationSystem system;
    
    public LoginFrame(CourseRegistrationSystem system) {
        this.system = system;
        setTitle("Course Registration System - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        initComponents();
        pack(); // let layout determine size so fields render correctly
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    private void initComponents() {
        // Use GridBagLayout so fields align and size correctly across platforms
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        mainPanel.setBackground(new Color(240, 240, 240));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title (span two columns)
        JLabel titleLabel = new JLabel("Course Registration System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        mainPanel.add(titleLabel, gbc);

        // Reset gridwidth for fields
        gbc.gridwidth = 1;
        gbc.weightx = 0.0;

        // User Type
        gbc.gridy = 1;
        gbc.gridx = 0;
        JLabel userTypeLabel = new JLabel("User Type:");
        mainPanel.add(userTypeLabel, gbc);

        gbc.gridx = 1;
        userTypeCombo = new JComboBox<>(new String[]{"Student", "Admin"});
        userTypeCombo.setPreferredSize(new Dimension(220, 26));
        mainPanel.add(userTypeCombo, gbc);

        // Username
        gbc.gridy = 2;
        gbc.gridx = 0;
        JLabel usernameLabel = new JLabel("Username:");
        mainPanel.add(usernameLabel, gbc);

        gbc.gridx = 1;
        usernameField = new JTextField();
        usernameField.setPreferredSize(new Dimension(220, 26));
        mainPanel.add(usernameField, gbc);

        // Password
        gbc.gridy = 3;
        gbc.gridx = 0;
        JLabel passwordLabel = new JLabel("Password:");
        mainPanel.add(passwordLabel, gbc);

        gbc.gridx = 1;
        passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(220, 26));
        mainPanel.add(passwordField, gbc);

        // Buttons (span two columns)
        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.weightx = 1.0;

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        buttonPanel.setBackground(new Color(240, 240, 240));

        JButton loginButton = new JButton("Login");
        loginButton.setPreferredSize(new Dimension(110, 30));
        loginButton.setBackground(new Color(51, 122, 183));
        loginButton.setForeground(Color.WHITE);
        loginButton.addActionListener(e -> handleLogin());

        JButton registerButton = new JButton("Register");
        registerButton.setPreferredSize(new Dimension(110, 30));
        registerButton.setBackground(new Color(92, 184, 92));
        registerButton.setForeground(Color.WHITE);
        registerButton.addActionListener(e -> openRegistration());

        buttonPanel.add(loginButton);
        buttonPanel.add(registerButton);
        mainPanel.add(buttonPanel, gbc);

        add(mainPanel);
    }
    
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String userType = (String) userTypeCombo.getSelectedItem();
        
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter username and password",
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (userType.equals("Admin")) {
            if (system.authenticateAdmin(username, password)) {
                new AdminFrame(system);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid admin credentials",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            Student student = system.authenticateStudent(username, password);
            if (student != null) {
                new StudentFrame(system, student);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid student credentials",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void openRegistration() {
        new StudentRegistrationFrame(system, this);
    }
}
