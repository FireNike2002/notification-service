package com.example.notificationservice.DTO;

public record EmailRequest(
        String to,
        String subject,
        String message
) {}