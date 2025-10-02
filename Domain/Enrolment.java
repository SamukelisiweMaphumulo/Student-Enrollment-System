package za.ac.cput.StudentEnrolmentSystem.Domain;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Enrolment implements Serializable {
    private String studentId;  // Changed from int to String
    private String courseCode;
    private LocalDateTime enrolmentDate;

    public Enrolment() {
    }

    public Enrolment(String studentId, String courseCode) {
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.enrolmentDate = LocalDateTime.now();
    }

    // Getters and setters
    public String getStudentId() {
        return studentId;
    }
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    
    public String getCourseCode() { 
        return courseCode; 
    }
    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }
    
    public LocalDateTime getEnrolmentDate() {
        return enrolmentDate;
    }
    public void setEnrolmentDate(LocalDateTime enrolmentDate) {
        this.enrolmentDate = enrolmentDate;
    }

    @Override
    public String toString() {
        return "Enrolment{studentId='" + studentId + "', courseCode='" + courseCode + "', enrolmentDate=" + enrolmentDate + "}";
    }
}