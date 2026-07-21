package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Project;
import com.example.demo.repository.ProjectRepository;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    // 1. Get all corporate projects
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    // 2. Create a project with real-world validation
    public Project createProject(Project project) {
        if (project.getDeadline() != null && project.getDeadline().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Project deadline cannot be a past date.");
        }
        if (project.getStatus() == null) {
            project.setStatus("PLANNING"); // Default status if none provided
        }
        return projectRepository.save(project);
    }

    // 3. Update project status (e.g., moving from ACTIVE to COMPLETED)
    public Project updateProjectStatus(Long id, String newStatus) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project with ID " + id + " not found."));
        
        project.setStatus(newStatus.toUpperCase());
        return projectRepository.save(project);
    }
}