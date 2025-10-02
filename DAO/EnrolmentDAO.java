package za.ac.cput.StudentEnrolmentSystem.DAO;

import za.ac.cput.StudentEnrolmentSystem.DBConnection.DBConnection;
import za.ac.cput.StudentEnrolmentSystem.Domain.Enrolment;
import javax.swing.*;
import java.sql.*;

public class EnrolmentDAO {
    
    public boolean enrollStudent(String studentId, String courseCode) {
        String sql = "INSERT INTO enrolments (student_id, course_code) VALUES (?, ?)";
        
        try (Connection conn = DBConnection.derbyConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, studentId);
            pstmt.setString(2, courseCode);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error enrolling student: " + e.getMessage());
            return false;
        }
    }
    
    public boolean isStudentEnrolled(String studentId, String courseCode) {
        String sql = "SELECT 1 FROM enrolments WHERE student_id = ? AND course_code = ?";
        
        try (Connection conn = DBConnection.derbyConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, studentId);
            pstmt.setString(2, courseCode);
            
            ResultSet rs = pstmt.executeQuery();
            return rs.next();
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error checking enrollment: " + e.getMessage());
            return false;
        }
    }
}