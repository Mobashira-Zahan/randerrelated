package com.example.Final_Project_backend.repository;

import com.example.Final_Project_backend.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository  extends JpaRepository<Employee, Long> {
    boolean existsByEmail(String email);
}
