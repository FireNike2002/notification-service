package com.example.notificationservice.kafka;

import com.example.userservice.event.UserCreatedEvent;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class UserCreatedListener {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @KafkaListener(topics = "user-created", groupId = "notification-service")
    public void listen(String message) throws Exception {

        UserCreatedEvent event =
                objectMapper.readValue(message, UserCreatedEvent.class);

        System.out.println("📩 USER CREATED:");
        System.out.println(event);
    }
}