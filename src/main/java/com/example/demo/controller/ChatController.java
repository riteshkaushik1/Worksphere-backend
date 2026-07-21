package com.example.demo.controller;

import java.util.List;

import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.ChatMessage;
import com.example.demo.repository.ChatMessageRepository;

@RestController
@CrossOrigin(origins = "*")
public class ChatController {

    private final ChatMessageRepository chatMessageRepository;

    public ChatController(ChatMessageRepository chatMessageRepository) {
        this.chatMessageRepository = chatMessageRepository;
    }

    // 🌐 REAL-TIME MESSAGE ROUTER
    // Clients send payloads to: /app/chat/{channelId}
    // It automatically broadcasts out to anyone subscribed to: /topic/messages/{channelId}
    @MessageMapping("/chat/{channelId}")
    @SendTo("/topic/messages/{channelId}")
    public ChatMessage handleMessage(@DestinationVariable String channelId, ChatMessage message) {
        message.setChannelId(channelId);
        message.setTimestamp(java.time.LocalDateTime.now());
        // Persist message history in H2 memory
        return chatMessageRepository.save(message);
    }

    // 🛑 REST HISTORICAL BACKUP ENDPOINT
    // For fetching older channel message history on loading a chat room UI screen
    @GetMapping("/api/chat/history/{channelId}")
    public List<ChatMessage> getChatHistory(@PathVariable String channelId) {
        return chatMessageRepository.findByChannelIdOrderByTimestampAsc(channelId);
    }
}