package com.student.Register.Register;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class StudentRegistration {
    @Id
    private int student_id;
    private String studentName;
    private String studentContactNO;
    private String EmailId;
    private String category;

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getStudent_id() {
        return student_id;
    }

    public void setStudent_id(int student_id) {
        this.student_id = student_id;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentContactNO() {
        return studentContactNO;
    }

    public void setStudentContactNO(String studentContactNO) {
        this.studentContactNO = studentContactNO;
    }

    public String getEmailId() {
        return EmailId;
    }

    public void setEmailId(String emailId) {
        EmailId = emailId;
    }
}
