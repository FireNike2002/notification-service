package com.example.notificationservice.service;

import com.example.notificationservice.DTO.EmailRequest;
import com.example.event.UserEvent;
import org.springframework.stereotype.Service;

@Service
public class UserEventService {

    private final EmailService emailService;

    public UserEventService(EmailService emailService) {
        this.emailService = emailService;
    }

    public void handle(UserEvent event) {

        switch (event.getAction()) {
            case "Create" -> {
                emailService.sendEmail(
                        new EmailRequest(
                                event.getEmail(),
                                "Аккаунт создан",
                                "Добро пожаловать " + event.getName()
                        )
                );
            }
            case "Delete" -> {
                emailService.sendEmail(
                        new EmailRequest(
                                event.getEmail(),
                                "Аккаунт удален",
                                event.getName()
                        )
                );
            }
        }
    }
}