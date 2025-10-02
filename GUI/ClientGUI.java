package za.ac.cput.StudentEnrolmentSystem.GUI;

import za.ac.cput.StudentEnrolmentSystem.DAO.*;
import za.ac.cput.StudentEnrolmentSystem.DBConnection.DBConnection;
import za.ac.cput.StudentEnrolmentSystem.Domain.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class ClientGUI extends JFrame {
    private JTabbedPane tabbedPane;
    private JTextField usernameField, passwordField;
    private JTextField studentIdField, studentNameField;
    private JTextField courseCodeField, courseTitleField;
    private JTextField enrollStudentIdField, enrollCourseCodeField;

    public ClientGUI() {
        setTitle("Student Course Enrolment System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        
        // Initialize components
        initializeComponents();
        
        // Create tabs
        createTabs();
        
        // Add tabbed pane to frame
        add(tabbedPane);
    }
    
    private void initializeComponents() {
        tabbedPane = new JTabbedPane();
        
        // Initialize text fields
        usernameField = new JTextField(15);
        passwordField = new JTextField(15);
        studentIdField = new JTextField(15);
        studentNameField = new JTextField(15);
        courseCodeField = new JTextField(15);
        courseTitleField = new JTextField(15);
        enrollStudentIdField = new JTextField(15);
        enrollCourseCodeField = new JTextField(15);
    }
    
    private void createTabs() {
        tabbedPane.addTab("Home", createHomePanel());
        tabbedPane.addTab("Login", createLoginPanel());
        tabbedPane.addTab("Dashboard", createDashboardPanel());
        tabbedPane.addTab("Data Entry", createDataEntryPanel());
        tabbedPane.addTab("Student Report", createStudentReportPanel());
    }
    
    private JPanel createHomePanel() {
        JPanel homePanel = new JPanel(new BorderLayout());
        homePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Title
        JLabel titleLabel = new JLabel("Student Enrollment System", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));
        
        // Button panel
        JPanel buttonPanel = new JPanel(new GridLayout(3, 1, 15, 15));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));
        
        JButton dashboardBtn = createStyledButton("Dashboard", Color.BLUE);
        JButton dataEntryBtn = createStyledButton("Data Entry", Color.GREEN);
        JButton studentReportBtn = createStyledButton("Student Report", Color.ORANGE);
        
        // Add action listeners
        dashboardBtn.addActionListener(e -> tabbedPane.setSelectedIndex(2));
        dataEntryBtn.addActionListener(e -> tabbedPane.setSelectedIndex(3));
        studentReportBtn.addActionListener(e -> tabbedPane.setSelectedIndex(4));
        
        buttonPanel.add(dashboardBtn);
        buttonPanel.add(dataEntryBtn);
        buttonPanel.add(studentReportBtn);
        
        homePanel.add(titleLabel, BorderLayout.NORTH);
        homePanel.add(buttonPanel, BorderLayout.CENTER);
        
        return homePanel;
    }
    
    private JPanel createLoginPanel() {
        JPanel loginPanel = new JPanel(new GridBagLayout());
        loginPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Username
        gbc.gridx = 0; gbc.gridy = 0;
        loginPanel.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1;
        loginPanel.add(usernameField, gbc);
        
        // Password
        gbc.gridx = 0; gbc.gridy = 1;
        loginPanel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        loginPanel.add(passwordField, gbc);
        
        // Login button
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JButton loginBtn = new JButton("Login");
        loginBtn.addActionListener(e -> {
            String username = usernameField.getText();
            String password = passwordField.getText();
            
            if (username.equals("Administration") && password.equals("admin")) {
                JOptionPane.showMessageDialog(this, "Login successful! Welcome Admin.");
                tabbedPane.setSelectedIndex(0); // Go to home page
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        loginPanel.add(loginBtn, gbc);
        
        return loginPanel;
    }
    
    private JPanel createDashboardPanel() {
        JPanel dashboardPanel = new JPanel(new BorderLayout());
        
        // Create table for displaying data
        String[] columnNames = {"Student ID", "Student Name", "Course Code", "Course Title"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(model);
        
        // Refresh button
        JButton refreshBtn = new JButton("Refresh Data");
        refreshBtn.addActionListener(e -> refreshDashboardData(model));
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(refreshBtn);
        
        dashboardPanel.add(new JScrollPane(table), BorderLayout.CENTER);
        dashboardPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        return dashboardPanel;
    }
    
    private JPanel createDataEntryPanel() {
        JPanel dataEntryPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        dataEntryPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Add Student Section
        JPanel addStudentPanel = createSectionPanel("Add Student");
        addStudentPanel.add(new JLabel("Student ID:"));
        addStudentPanel.add(studentIdField);
        addStudentPanel.add(new JLabel("Name:"));
        addStudentPanel.add(studentNameField);
        JButton addStudentBtn = new JButton("Add Student");
        addStudentBtn.addActionListener(e -> addStudent());
        addStudentPanel.add(addStudentBtn);
        
        // Add Course Section
        JPanel addCoursePanel = createSectionPanel("Add Course");
        addCoursePanel.add(new JLabel("Course Code:"));
        addCoursePanel.add(courseCodeField);
        addCoursePanel.add(new JLabel("Course Title:"));
        addCoursePanel.add(courseTitleField);
        JButton addCourseBtn = new JButton("Add Course");
        addCourseBtn.addActionListener(e -> addCourse());
        addCoursePanel.add(addCourseBtn);
        
        // Enroll Student Section
        JPanel enrollPanel = createSectionPanel("Enroll Student");
        enrollPanel.add(new JLabel("Student ID:"));
        enrollPanel.add(enrollStudentIdField);
        enrollPanel.add(new JLabel("Course Code:"));
        enrollPanel.add(enrollCourseCodeField);
        JButton enrollBtn = new JButton("Enroll Student");
        enrollBtn.addActionListener(e -> enrollStudent());
        enrollPanel.add(enrollBtn);
        
        dataEntryPanel.add(addStudentPanel);
        dataEntryPanel.add(addCoursePanel);
        dataEntryPanel.add(enrollPanel);
        
        return dataEntryPanel;
    }
    
    private JPanel createStudentReportPanel() {
        JPanel reportPanel = new JPanel(new BorderLayout());
        
        String[] columnNames = {"Student ID", "Student Name", "Enrolled Courses"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(model);
        
        JButton refreshBtn = new JButton("Generate Report");
        refreshBtn.addActionListener(e -> refreshReportData(model));
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(refreshBtn);
        
        reportPanel.add(new JScrollPane(table), BorderLayout.CENTER);
        reportPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        return reportPanel;
    }
    
    // Helper methods
    private JPanel createSectionPanel(String title) {
        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder(title));
        return panel;
    }
    
    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 18));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        return button;
    }
    
    // Action methods
    private void addStudent() {
        String studentId = studentIdField.getText().trim();
        String name = studentNameField.getText().trim();
        
        if (studentId.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Student student = new Student(studentId, name);
        StudentDAO studentDAO = new StudentDAO();
        
        if (studentDAO.addStudent(student)) {
            JOptionPane.showMessageDialog(this, "Student added successfully!");
            studentIdField.setText("");
            studentNameField.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Failed to add student", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void addCourse() {
        String courseCode = courseCodeField.getText().trim();
        String title = courseTitleField.getText().trim();
        
        if (courseCode.isEmpty() || title.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Course course = new Course(courseCode, title);
        CourseDAO courseDAO = new CourseDAO();
        
        if (courseDAO.addCourse(course)) {
            JOptionPane.showMessageDialog(this, "Course added successfully!");
            courseCodeField.setText("");
            courseTitleField.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Failed to add course", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void enrollStudent() {
        String studentId = enrollStudentIdField.getText().trim();
        String courseCode = enrollCourseCodeField.getText().trim();
        
        if (studentId.isEmpty() || courseCode.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        EnrolmentDAO enrolmentDAO = new EnrolmentDAO();
        
        if (enrolmentDAO.enrollStudent(studentId, courseCode)) {
            JOptionPane.showMessageDialog(this, "Student enrolled successfully!");
            enrollStudentIdField.setText("");
            enrollCourseCodeField.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Failed to enroll student", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void refreshDashboardData(DefaultTableModel model) {
        model.setRowCount(0); // Clear existing data
        
        // This is a simplified version - you would normally join tables in SQL
        StudentDAO studentDAO = new StudentDAO();
        CourseDAO courseDAO = new CourseDAO();
        
        List<Student> students = studentDAO.getAllStudents();
        List<Course> courses = courseDAO.getAllCourses();
        
        // Add sample data to table (you would need proper SQL joins for real data)
        for (Student student : students) {
            for (Course course : courses) {
                model.addRow(new Object[]{
                    student.getStudentId(),
                    student.getName(),
                    course.getCourseCode(),
                    course.getTitle()
                });
            }
        }
    }
    
    private void refreshReportData(DefaultTableModel model) {
        model.setRowCount(0); // Clear existing data
        
        StudentDAO studentDAO = new StudentDAO();
        List<Student> students = studentDAO.getAllStudents();
        
        for (Student student : students) {
            model.addRow(new Object[]{
                student.getStudentId(),
                student.getName(),
                "Click to view courses" // 
            });
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            ClientGUI gui = new ClientGUI();
            gui.setVisible(true);
            
            // Test database connection
            try {
                if (DBConnection.derbyConnection() != null) {
                    System.out.println("Connected Successfully");
                } else {
                    System.out.println("Not connected");
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Database Exception: " + ex.getMessage());
            }
        });
    }
}