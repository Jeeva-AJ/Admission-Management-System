package com.example.KSRAdmissionManagement.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.KSRAdmissionManagement.Model.StudentRegister;

@Repository
public interface StudentRegisterRepo extends JpaRepository<StudentRegister, Integer> {

    List<StudentRegister> findAllByOrderByMarkDesc();
    
    Optional<StudentRegister> findByRegNo(int regNo);

}
