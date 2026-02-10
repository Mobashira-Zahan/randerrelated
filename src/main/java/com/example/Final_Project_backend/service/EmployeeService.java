package com.example.Final_Project_backend.service;

import com.example.Final_Project_backend.entity.Employee;
import com.example.Final_Project_backend.enums.EmployeeStatus;
import com.example.Final_Project_backend.exception.ResourceNotFoundException;
import com.example.Final_Project_backend.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    // CREATE
    public Employee create(Employee employee) {
        if (employeeRepository.existsByEmail(employee.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        employee.setStatus(EmployeeStatus.ACTIVE);
        return employeeRepository.save(employee);
    }

    // READ ALL
    public List<Employee> getAll() {
        return employeeRepository.findAll();
    }

    // READ ONE
    public Employee getById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
    }

    // UPDATE
    public Employee update(Long id, Employee request) {
        Employee emp = getById(id);

        emp.setFirstName(request.getFirstName());
        emp.setLastName(request.getLastName());
        emp.setEmail(request.getEmail());
        emp.setPhone(request.getPhone());
        emp.setAddress(request.getAddress());

        emp.setRole(request.getRole());
        emp.setStatus(request.getStatus());
        emp.setSalary(request.getSalary());
        emp.setDateOfBirth(request.getDateOfBirth());
        emp.setJoiningDate(request.getJoiningDate());

        return employeeRepository.save(emp);
    }

    // DELETE
    public void delete(Long id) {
        Employee emp = getById(id);
        employeeRepository.delete(emp);
    }
}