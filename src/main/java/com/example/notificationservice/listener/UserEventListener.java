package com.example.notificationservice.listener;

import com.example.notificationservice.DTO.EmailRequest;
import com.example.notificationservice.service.EmailService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class UserEventListener {

    private final EmailService emailService;

    public UserEventListener(EmailService emailService) {
        this.emailService = emailService;
    }

    @KafkaListener(topics = "user-created", groupId = "notification-service")
    public void handleUserCreated(String message) {

        System.out.println("KAFKA MESSAGE: " + message);

        emailService.sendEmail(
                new EmailRequest(
                        "nmikehin@gmail.com",
                        "User created",
                        message
                )
        );
    }
}