package com.example.notificationservice.listener;

import com.example.notificationservice.DTO.EmailRequest;
import com.example.notificationservice.service.EmailService;
import com.example.event.UserEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class UserEventListener {

    private static final Logger log =
            LoggerFactory.getLogger(UserEventListener.class);

    private final EmailService emailService;

    public UserEventListener(EmailService emailService) {
        this.emailService = emailService;
    }

    @KafkaListener(topics = "user-events-v2", groupId = "notification-service")
    public void handle(UserEvent event) {

        log.info("Выбранное действие {}", event);

        switch (event.getAction()) {

            case "Create" -> emailService.sendEmail(
                    new EmailRequest(
                            event.getEmail(),
                            "Пользователь создан",
                            "Пользователь " + event.getName()
                    )
            );

            case "Update" -> emailService.sendEmail(
                    new EmailRequest(
                            event.getEmail(),
                            "Пользователь обновлен",
                            "Пользователь " + event.getName()
                    )
            );

            case "Delete" -> emailService.sendEmail(
                    new EmailRequest(
                            event.getEmail(),
                            "Пользователь удален",
                            "Пользователь " + event.getName()
                    )
            );

            default -> log.warn("Неизвестный выбор {}", event.getAction());
        }
    }
}