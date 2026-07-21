
package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;

@Service
public class EmployeeService {
    @Autowired
    private PasswordEncoder passwordEncoder;
    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
    

    // Get all employees
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // Business Logic: Save employee with basic validation rules
    public Employee saveEmployee(Employee employee) {
        if (employee.getEmail() == null || !employee.getEmail().contains("@")) {
            throw new IllegalArgumentException("Invalid email format provided.");
            
        }
        employee.setPassword(passwordEncoder.encode(employee.getPassword()));
        return employeeRepository.save(employee);
    }

    // Business Logic: Safe deletion with checks
    // Business Logic: Safe deletion with checks
    public void deleteEmployee(Long id) {
    Employee employee = employeeRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Employee not found"));

    // Prevent deleting the main admin account
    if ("ritesh@worksphere.com".equals(employee.getEmail())) {
        throw new RuntimeException("Cannot delete the primary admin account!");
    }

    employeeRepository.deleteById(id);
}
    // Simple authentication check (We'll integrate full Spring Security hashing later)
    public Employee login(String email, String password) {
    Employee employee = employeeRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    // ✅ NEW WAY: Use PasswordEncoder to verify BCrypt hash
    if (!passwordEncoder.matches(password, employee.getPassword())) {
        throw new RuntimeException("Invalid password");
    }

    return employee;
}
}