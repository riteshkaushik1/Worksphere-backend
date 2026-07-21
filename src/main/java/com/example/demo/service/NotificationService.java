package com.example.demo.service;

import java.util.List;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import com.example.demo.model.Notification;
import com.example.demo.repository.NotificationRepository;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final SimpMessagingTemplate messagingTemplate; // 🟢 Injected for real-time WebSocket push

    public NotificationService(NotificationRepository notificationRepository, SimpMessagingTemplate messagingTemplate) {
        this.notificationRepository = notificationRepository;
        this.messagingTemplate = messagingTemplate;
    }

    // Method to send an alert anywhere in the ecosystem
    public void sendAlert(String email, String message) {
        Notification alert = new Notification(email, message);
        Notification savedAlert = notificationRepository.save(alert);

        // 🚀 REAL-TIME PUSH: Broadcasts live alert to connected WebSocket subscribers!
        messagingTemplate.convertAndSend("/topic/notifications", savedAlert);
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