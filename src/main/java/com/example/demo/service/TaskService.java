package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Task;
import com.example.demo.repository.TaskRepository;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final NotificationService notificationService; // 🟢 Injected to trigger real-time alerts

    public TaskService(TaskRepository taskRepository, NotificationService notificationService) {
        this.taskRepository = taskRepository;
        this.notificationService = notificationService;
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public List<Task> getTasksByProjectId(Long projectId) {
        return taskRepository.findByProjectId(projectId);
    }

    public List<Task> getTasksByEmployeeId(Long employeeId) {
        return taskRepository.findByAssignedToId(employeeId);
    }

    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with ID: " + id));
    }

    public Task createTask(Task task) {
        Task savedTask = taskRepository.save(task);

        // 🔔 ALERT: Send real-time notification if task is assigned to an employee
        if (savedTask.getAssignedTo() != null && savedTask.getAssignedTo().getEmail() != null) {
            String recipientEmail = savedTask.getAssignedTo().getEmail();
            String alertMsg = "You were assigned a new task: '" + savedTask.getTitle() + "'";
            notificationService.sendAlert(recipientEmail, alertMsg);
        }

        return savedTask;
    }

    public Task updateTaskStatus(Long id, String newStatus) {
        Task task = getTaskById(id);
        String oldStatus = task.getStatus();
        task.setStatus(newStatus);
        Task updatedTask = taskRepository.save(task);

        // 🔔 ALERT: Send real-time notification on status change
        if (updatedTask.getAssignedTo() != null && updatedTask.getAssignedTo().getEmail() != null) {
            String recipientEmail = updatedTask.getAssignedTo().getEmail();
            String alertMsg = "Task '" + updatedTask.getTitle() + "' status changed from [" + oldStatus + "] to [" + newStatus + "]";
            notificationService.sendAlert(recipientEmail, alertMsg);
        }

        return updatedTask;
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}