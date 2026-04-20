package com.example.notificationservice.kafka;

import com.example.userservice.event.UserDeletedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class UserDeletedListener {

    @KafkaListener(topics = "user-deleted", groupId = "notification-service")
    public void handleUserDeleted(UserDeletedEvent event) {
        System.out.println("🗑 USER DELETED:");
        System.out.println("ID: " + event.getUserId());
        System.out.println("Email: " + event.getEmail());
        System.out.println("Name: " + event.getName());
    }
}