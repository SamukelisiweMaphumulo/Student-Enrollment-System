package za.ac.cput.StudentEnrolmentSystem.Domain;

import java.io.Serializable;

public class Student implements Serializable {
    private String studentId; 
    private String name;

    public Student() {
    }

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    // Getters and setters
    public String getStudentId() { 
        return studentId; 
    }
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{studentId='" + studentId + "', name='" + name + "'}";
    }
}