package com.swiftsync.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.swiftsync.model.ChatMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Slf4j
@Service
@RequiredArgsConstructor
public class RedisChatSubscriber implements MessageListener {

    private final SimpMessagingTemplate messagingTemplate;
    private final ObjectMapper objectMapper;

    @Override
    public void onMessage(Message message, byte[] pattern) {
        try {
            ChatMessage chatMessage = objectMapper.readValue(message.getBody(), ChatMessage.class);
            log.info("Received message from Redis: {}", chatMessage.getContent());
            
            // Push to local WebSocket clients
            if (chatMessage.getRecipient() != null && !chatMessage.getRecipient().isEmpty()) {
                messagingTemplate.convertAndSendToUser(
                    chatMessage.getRecipient(), "/queue/messages", chatMessage);
            } else {
                messagingTemplate.convertAndSend("/topic/public", chatMessage);
            }
        } catch (IOException e) {
            log.error("Could not deserialize chat message", e);
        }
    }
}
