package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.ChatMessage;

@Repository
public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {
    // Fetch conversation history for a specific room ordered chronologically
    List<ChatMessage> findByChannelIdOrderByTimestampAsc(String channelId);
}