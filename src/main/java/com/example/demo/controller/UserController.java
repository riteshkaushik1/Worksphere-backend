package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.ChangePasswordDTO;
import com.example.demo.dto.UserProfileUpdateDTO;
import com.example.demo.model.Employee;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Get profile by email (e.g. GET /api/users/profile?email=ritesh@worksphere.com)
    @GetMapping("/profile")
    public ResponseEntity<Employee> getProfile(@RequestParam String email) {
        return ResponseEntity.ok(userService.getUserProfile(email));
    }

    // Update profile details
    @PutMapping("/profile")
    public ResponseEntity<Employee> updateProfile(@RequestParam String email, @RequestBody UserProfileUpdateDTO updateDTO) {
        return ResponseEntity.ok(userService.updateProfile(email, updateDTO));
    }

    // Change password
    @PutMapping("/change-password")
    public ResponseEntity<String> changePassword(@RequestParam String email, @RequestBody ChangePasswordDTO dto) {
        try {
            userService.changePassword(email, dto);
            return ResponseEntity.ok("Password updated successfully!");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}