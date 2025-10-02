package za.ac.cput.StudentEnrolmentSystem.Domain;

import java.io.Serializable;

public class Course implements Serializable {
    private String courseCode;
    private String title;

    public Course() {
    }

    public Course(String courseCode, String title) {
        this.courseCode = courseCode;
        this.title = title;
    }

    // Getters and setters
    public String getCourseCode() {
        return courseCode;
    }
    
    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode; 
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title; 
    }

    @Override
    public String toString() {
        return "Course{courseCode='" + courseCode + "', title='" + title + "'}";
    }
}