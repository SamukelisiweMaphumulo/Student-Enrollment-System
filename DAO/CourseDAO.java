package za.ac.cput.StudentEnrolmentSystem.DAO;

import za.ac.cput.StudentEnrolmentSystem.DBConnection.DBConnection;
import za.ac.cput.StudentEnrolmentSystem.Domain.Course;
import javax.swing.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {
    
    public boolean addCourse(Course course) {
        String sql = "INSERT INTO courses (course_code, title) VALUES (?, ?)";
        
        try (Connection conn = DBConnection.derbyConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, course.getCourseCode());
            pstmt.setString(2, course.getTitle());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error adding course: " + e.getMessage());
            return false;
        }
    }
    
    public List<Course> getAllCourses() {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT course_code, title FROM courses";
        
        try (Connection conn = DBConnection.derbyConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                courses.add(new Course(
                    rs.getString("course_code"),
                    rs.getString("title")
                ));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error getting courses: " + e.getMessage());
        }
        return courses;
    }
}