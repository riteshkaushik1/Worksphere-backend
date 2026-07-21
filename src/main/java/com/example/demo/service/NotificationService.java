package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Notification;
import com.example.demo.repository.NotificationRepository;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    // Method to send an alert anywhere in the ecosystem
    public void sendAlert(String email, String message) {
        Notification alert = new Notification(email, message);
        notificationRepository.save(alert);
    }

    // Get active notifications for a specific user
    public List<Notification> getUnreadAlerts(String email) {
        return notificationRepository.findByRecipientEmailAndIsReadFalseOrderByCreatedAtDesc(email);
    }

    // Mark a notification as read when clicked
    public Notification markAsRead(Long id) {
        Notification alert = notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification alert ID not found."));
        alert.setRead(true);
        return notificationRepository.save(alert);
    }
}