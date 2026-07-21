package com.example.demo;

import java.time.LocalDate;
import java.util.Arrays;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.demo.model.Department;
import com.example.demo.model.Employee;
import com.example.demo.model.Project;
import com.example.demo.model.Task;
import com.example.demo.model.Team;
import com.example.demo.repository.DepartmentRepository;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.repository.ProjectRepository;
import com.example.demo.repository.TaskRepository;
import com.example.demo.repository.TeamRepository;

@Component
public class DataLoader implements CommandLineRunner {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;
    private final TeamRepository teamRepository;

    public DataLoader(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository, 
                      ProjectRepository projectRepository, TaskRepository taskRepository, TeamRepository teamRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
        this.teamRepository = teamRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Clear old data to prevent constraint issues on refresh
        taskRepository.deleteAll();
        teamRepository.deleteAll();
        projectRepository.deleteAll();
        employeeRepository.deleteAll();
        departmentRepository.deleteAll();

        // 1. Departments
        Department eng = departmentRepository.save(new Department("Engineering"));
        Department prod = departmentRepository.save(new Department("Product Management"));
        Department hr = departmentRepository.save(new Department("HR"));

        // 2. Employees
        Employee alice = employeeRepository.save(new Employee("Alice Smith", "alice@worksphere.com", "password123", "ROLE_ADMIN", eng));
        Employee bob = employeeRepository.save(new Employee("Bob Jones", "bob@worksphere.com", "password123", "ROLE_EMPLOYEE", prod));
        Employee charlie = employeeRepository.save(new Employee("Charlie Brown", "charlie@worksphere.com", "password123", "ROLE_EMPLOYEE", hr));

        // 3. Teams
        teamRepository.save(new Team("Core Mobile Devs", eng, alice, Arrays.asList(alice, bob)));
        teamRepository.save(new Team("Cross-Functional Strategy", prod, bob, Arrays.asList(bob, charlie)));

        // 4. Projects
        Project mobileApp = projectRepository.save(new Project("WorkSphere Mobile App", "Build iOS/Android app", LocalDate.now().plusMonths(3), "ACTIVE", eng));
        projectRepository.save(new Project("Q3 Product Roadmap", "Define features for Q3 deliverables", LocalDate.now().plusMonths(1), "PLANNING", prod));

        // 5. Tasks
        taskRepository.save(new Task("Setup Database Schema", "Create baseline tables using JPA", "HIGH", "IN_PROGRESS", mobileApp, alice));
        taskRepository.save(new Task("Design Figma Mockups", "Draft UI layouts for mobile dash", "MEDIUM", "TODO", mobileApp, bob));

        System.out.println("🚀 Ecosystem database fully populated with Teams and relational structures!");
    }
}