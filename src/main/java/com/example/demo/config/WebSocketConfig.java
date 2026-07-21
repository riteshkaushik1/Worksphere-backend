package com.example.demo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        // Enables a simple memory-based message broker to carry messages back to clients
        config.enableSimpleBroker("/topic");
        // Prefix used for application destination mappings
        config.setApplicationDestinationPrefixes("/app");
    }

   @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // 🟢 Using setAllowedOriginPatterns allows the local HTML file to pass CORS checks cleanly
        registry.addEndpoint("/ws-chat")
                .setAllowedOriginPatterns("*")
                .withSockJS();
    }   
}