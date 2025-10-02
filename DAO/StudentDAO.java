package za.ac.cput.StudentEnrolmentSystem.DAO;

import za.ac.cput.StudentEnrolmentSystem.DBConnection.DBConnection;
import za.ac.cput.StudentEnrolmentSystem.Domain.Student;
import javax.swing.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    
    public boolean addStudent(Student student) {
        String sql = "INSERT INTO students (studentId, name) VALUES (?, ?)";
        
        try (Connection conn = DBConnection.derbyConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, student.getStudentId());
            pstmt.setString(2, student.getName());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
            return false;
        }
    }
    
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT studentId, name FROM students";
        
        try (Connection conn = DBConnection.derbyConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                students.add(new Student(
                    rs.getString("studentId"),
                    rs.getString("name")
                ));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error getting students: " + e.getMessage());
        }
        return students;
    }
    
    public Student getStudentById(String studentId) {
        String sql = "SELECT studentId, name FROM students WHERE studentId = ?";
        
        try (Connection conn = DBConnection.derbyConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, studentId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new Student(
                    rs.getString("studentId"),
                    rs.getString("name")
                );
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error getting student: " + e.getMessage());
        }
        return null;
    }
}