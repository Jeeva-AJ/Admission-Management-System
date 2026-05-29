package com.example.KSRAdmissionManagement.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.KSRAdmissionManagement.Model.DepartmentsList;
import com.example.KSRAdmissionManagement.Model.StudentRegister;
import com.example.KSRAdmissionManagement.Service.AdmissionService;

@RestController
public class AdmissionController {

    @Autowired
    AdmissionService adService;

    @GetMapping("/searchStudentForm")
    public String showSearchForm() {
        return "searchStudent"; // returns searchStudent.html
    }

    @GetMapping("/departments")
    public List<DepartmentsList> availableDeparments() {
        return adService.availableDepartments();
    }

    @GetMapping("/departments/registered")
    public List<StudentRegister> registeredStudents() {
        return adService.registeredStudents();
    }

    @PostMapping("/departments/register")
    public String registerDepartment(@RequestParam("name") String name,
            @RequestParam("mobileNo") String mobileNo,
            @RequestParam("mark") int mark,
            @RequestParam("examNo") String examNo,
            @RequestParam("departmentName") String departmentName) {
        int regNo = adService.generateUniqueRegNo();

        adService.registerDepartment(regNo, name, mobileNo, mark, examNo, departmentName);
        return "Congratulations! " + name + ", your registration number is " + regNo + " and you've successfully enrolled for " + departmentName;
    }

    @GetMapping("/Students/{regNo}")
    public String getStudentByRegNo(@PathVariable int regNo) {
        StudentRegister student = adService.getStudentByRegNo(regNo);

        return "Student Details:\n"
                + "Reg No: " + student.getRegNo() + "\n"
                + "Name: " + student.getName() + "\n"
                + "Mark: " + student.getMark() + "\n"
                + "Exam No: " + student.getExamNo() + "\n"
                + "Mobile No: " + student.getMobileNo() + "\n"
                + "Department: "
                + (student.getDepartmentName() != null ? student.getDepartmentName() : "Not Assigned");
    }

}
