
package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;

@Service
public class EmployeeService {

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
        return employeeRepository.save(employee);
    }

    // Business Logic: Safe deletion with checks
    // Business Logic: Safe deletion with checks
    public void deleteEmployee(Long id) {
        if (!employeeRepository.existsById(id)) {
            throw new RuntimeException("Employee with ID " + id + " does not exist.");
        }
        employeeRepository.deleteById(id);
    }
    // Simple authentication check (We'll integrate full Spring Security hashing later)
    public Employee login(String email, String password) {
        return employeeRepository.findAll().stream()
                .filter(e -> e.getEmail().equalsIgnoreCase(email) && e.getPassword().equals(password))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Invalid email or password."));
    }
}