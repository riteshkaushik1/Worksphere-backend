package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Notification;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    // Custom query to pull unread alerts for a specific person
    List<Notification> findByRecipientEmailAndIsReadFalseOrderByCreatedAtDesc(String email);
}