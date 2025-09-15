package com.example.studentservice;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "students")
public class StudentModel {

    @Id
    private String studentId;

    private String name;
    private LocalDate dob;
    private int grade;
    private double percentage;
    private String address;
    private String status;     // active | inactive
    private boolean isDeleted;
    private LocalDate deletedAt;

    // --- Constructors ---
    public StudentModel() {
    }

    public StudentModel(String studentId, String name, LocalDate dob, int grade,
                        double percentage, String address, String status,
                        boolean isDeleted, LocalDate deletedAt) {
        this.studentId = studentId;
        this.name = name;
        this.dob = dob;
        this.grade = grade;
        this.percentage = percentage;
        this.address = address;
        this.status = status;
        this.isDeleted = isDeleted;
        this.deletedAt = deletedAt;
    }

    // --- Getters & Setters ---
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getDob() { return dob; }
    public void setDob(LocalDate dob) { this.dob = dob; }

    public int getGrade() { return grade; }
    public void setGrade(int grade) { this.grade = grade; }

    public double getPercentage() { return percentage; }
    public void setPercentage(double percentage) { this.percentage = percentage; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public boolean isDeleted() { return isDeleted; }
    public void setDeleted(boolean deleted) { isDeleted = deleted; }

    public LocalDate getDeletedAt() { return deletedAt; }
    public void setDeletedAt(LocalDate deletedAt) { this.deletedAt = deletedAt; }
}
