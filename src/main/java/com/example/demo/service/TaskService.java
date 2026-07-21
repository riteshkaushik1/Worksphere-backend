package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Task;
import com.example.demo.repository.TaskRepository;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final AuditLogService auditLogService;
    private final NotificationService notificationService;

    public TaskService(TaskRepository taskRepository, AuditLogService auditLogService, NotificationService notificationService) {
        this.taskRepository = taskRepository;
        this.auditLogService = auditLogService;
        this.notificationService = notificationService;
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }
    
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    public Task createTask(Task task) {
        if (task.getStatus() == null) {
            task.setStatus("TODO");
        }
        
        if (task.getPriority() == null) {
            task.setPriority("MEDIUM");
        }
        Task savedTask = taskRepository.save(task);
        auditLogService.logAction("CREATE_TASK", "SYSTEM", "Created task: " + savedTask.getTitle());
        return savedTask;
    }

    public Task updateTaskStatus(Long id, String newStatus) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task with ID " + id + " not found."));
        
        String oldStatus = task.getStatus();
        String formattedNewStatus = newStatus.toUpperCase();

        if (oldStatus.equals(formattedNewStatus)) {
            return task; 
        }
        
        task.setStatus(formattedNewStatus);
        Task updatedTask = taskRepository.save(task);
        
        auditLogService.logAction("UPDATE_TASK_STATUS", "SYSTEM", 
            "Updated task '" + task.getTitle() + "' status from " + oldStatus + " to " + formattedNewStatus);
        
        // 🟢 Swapped perfectly to getAssignedTo() matching your exact model structure!
        if (updatedTask.getAssignedTo() != null && updatedTask.getAssignedTo().getEmail() != null) {
            String managerEmail = updatedTask.getAssignedTo().getEmail();
            String alertMessage = "Task update alert: The status of '" + updatedTask.getTitle() + "' has been shifted from " + oldStatus + " to " + formattedNewStatus + ".";
            notificationService.sendAlert(managerEmail, alertMessage);
        }
        
        return updatedTask;
    }
} 