package com.example.KSRAdmissionManagement.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.KSRAdmissionManagement.Model.DepartmentsList;
@Repository
public interface DepartmentsListRepo extends JpaRepository<DepartmentsList,String> {

   Optional<DepartmentsList> findByBranchName(String branchName);


}
