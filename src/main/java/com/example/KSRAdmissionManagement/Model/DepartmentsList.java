package com.example.KSRAdmissionManagement.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class DepartmentsList {
    @Id
    private String courseId;
    private String branchName;
    private String degree;
    private int totalSeats = 20;


    public DepartmentsList() {
    }


    public String getCourseId() {
        return this.courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getBranchName() {
        return this.branchName;
    }

    public void setBranchName(String BranchName) {
        this.branchName = BranchName;
    }

    public String getDegree() {
        return this.degree;
    }

    public void setDegree(String Degree) {
        this.degree = Degree;
    }

    public int getTotalSeats() {
        return this.totalSeats;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }

}
