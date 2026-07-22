package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.dto.DashboardDTO;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.repository.ProjectRepository;
import com.example.demo.repository.TaskRepository;

@Service
public class DashboardService {

    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;
    private final EmployeeRepository employeeRepository;

    public DashboardService(ProjectRepository projectRepository, TaskRepository taskRepository, EmployeeRepository employeeRepository) {
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
        this.employeeRepository = employeeRepository;
    }

    public DashboardDTO getDashboardStats() {
        long totalProjects = projectRepository.count();
        long totalTasks = taskRepository.count();
        long totalEmployees = employeeRepository.count();

        long completedTasks = taskRepository.findAll().stream()
                .filter(task -> "DONE".equalsIgnoreCase(task.getStatus()) || "COMPLETED".equalsIgnoreCase(task.getStatus()))
                .count();

        long pendingTasks = totalTasks - completedTasks;

        return new DashboardDTO(totalProjects, totalTasks, completedTasks, pendingTasks, totalEmployees);
    }
}