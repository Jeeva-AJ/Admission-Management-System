package com.example.KSRAdmissionManagement.Service;

import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.KSRAdmissionManagement.Model.DepartmentsList;
import com.example.KSRAdmissionManagement.Model.StudentRegister;
import com.example.KSRAdmissionManagement.Repository.DepartmentsListRepo;
import com.example.KSRAdmissionManagement.Repository.StudentRegisterRepo;

@Service
public class AdmissionService {
    @Autowired
    DepartmentsListRepo dRepo;
    @Autowired
    StudentRegisterRepo sRepo;

    public StudentRegister getStudentByRegNo(int regNo) {
        return sRepo.findByRegNo(regNo)
            .orElseThrow(() -> new RuntimeException("Student not found with regNo: " + regNo));
    }


    public List<DepartmentsList> availableDepartments(){
        return dRepo.findAll();
    }

    public List<StudentRegister> registeredStudents(){
        return sRepo.findAll();
    }
    public int generateUniqueRegNo() {
   		Random random = new Random();
   		int regNo;

  		 do {
       			 regNo = 100000 + random.nextInt(900000); 
   			 } while (sRepo.existsById(regNo)); 
   		return regNo;
	}

    public void registerDepartment(int regNo, String name, String mobileNo, int mark, String examNo, String branchName) {
    dRepo.findByBranchName(branchName)
        .orElseThrow(() -> new RuntimeException("Department not found with name: " + branchName));

    StudentRegister student = new StudentRegister(regNo, name, mobileNo, mark, examNo, branchName);
    sRepo.save(student);
    }


}
