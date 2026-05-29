package com.example.KSRAdmissionManagement.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class StudentRegister{
    @Id
    private int regNo;
    private String name;
    private String mobileNo;
    private int mark;
    private String examNo;
    private String departmentName;


    public StudentRegister() {
    }


    public StudentRegister(int regNo, String name, String mobileNo, int mark, String examNo, String departmentName) {
        this.regNo = regNo;
        this.name = name;
        this.mobileNo = mobileNo;
        this.mark = mark;
        this.examNo = examNo;
        this.departmentName = departmentName;

    }

    public int getRegNo() {
        return this.regNo;
    }

    public void setRegNo(int regNo) {
        this.regNo = regNo;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMobileNo() {
        return this.mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public int getMark() {
        return this.mark;
    }

    public void setMark(int mark) {
        this.mark = mark;
    }

    public String getExamNo() {
        return this.examNo;
    }

    public void setExamNo(String examNo) {
        this.examNo = examNo;
    }

    public String getDepartmentName() {
        return this.departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

}