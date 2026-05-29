package com.example.KSRAdmissionManagement.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.KSRAdmissionManagement.Model.StudentRegister;
import com.example.KSRAdmissionManagement.Service.AdmissionService;

@Controller

public class SearchControl {
    
    @Autowired
    AdmissionService adService;
    
    @GetMapping("/searchStudent")
    public String searchStudent(@RequestParam int regNo, Model model) {
        StudentRegister student = adService.getStudentByRegNo(regNo);
        model.addAttribute("student", student);
        return "studentDetails"; // returns studentDetails.html
    }

}
