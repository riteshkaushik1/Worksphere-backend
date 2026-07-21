package com.example.demo.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    public DatabaseSeeder(EmployeeRepository employeeRepository, PasswordEncoder passwordEncoder) {
        this.employeeRepository = employeeRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // Check if ritesh@worksphere.com already exists
        if (employeeRepository.findByEmail("ritesh@worksphere.com").isEmpty()) {
            Employee admin = new Employee();
            admin.setName("Ritesh Kaushik");
            admin.setEmail("ritesh@worksphere.com");
            // Encrypt password cleanly using BCrypt
            admin.setPassword(passwordEncoder.encode("password123"));
            admin.setRole("ADMIN");

            employeeRepository.save(admin);
            System.out.println("✅ DEFAULT ADMIN (ritesh@worksphere.com) CREATED SUCCESSFULLY!");
        } else {
            System.out.println("ℹ️ Admin ritesh@worksphere.com already exists in database.");
        }
    }
}