package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Notification;
import com.example.demo.service.NotificationService;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin(origins = "*")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    // GET: http://localhost:8080/api/notifications?email=alice@worksphere.com
    @GetMapping
    public List<Notification> getMyAlerts(@RequestParam String email) {
        return notificationService.getUnreadAlerts(email);
    }

    // PUT: http://localhost:8080/api/notifications/1/read
    @PutMapping("/{id}/read")
    public Notification readAlert(@PathVariable Long id) {
        return notificationService.markAsRead(id);
    }
}