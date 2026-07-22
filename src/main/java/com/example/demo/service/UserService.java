package com.example.demo.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.dto.ChangePasswordDTO;
import com.example.demo.dto.UserProfileUpdateDTO;
import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;

@Service
public class UserService {

    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(EmployeeRepository employeeRepository, PasswordEncoder passwordEncoder) {
        this.employeeRepository = employeeRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Employee getUserProfile(String email) {
        return employeeRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
    }

    public Employee updateProfile(String email, UserProfileUpdateDTO updateDTO) {
        Employee user = getUserProfile(email);

        if (updateDTO.getName() != null) user.setName(updateDTO.getName());
        if (updateDTO.getPosition() != null) user.setRole(updateDTO.getPosition());

        return employeeRepository.save(user);
    }

    public void changePassword(String email, ChangePasswordDTO dto) {
        Employee user = getUserProfile(email);

        // Check if the old password matches the stored BCrypt hash
        if (!passwordEncoder.matches(dto.getOldPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Incorrect current password!");
        }

        // Encode and update with new password
        user.setPassword(passwordEncoder.encode(dto.getNewPassword()));
        employeeRepository.save(user);
    }
}