package com.example.notificationservice.controller;

import com.example.notificationservice.DTO.EmailRequest;
import com.example.notificationservice.service.EmailService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/emails")
@Tag(name = "Email API", description = "Операции с отправкой email")
public class EmailController {

    private final EmailService emailService;

    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }

    @Operation(summary = "Отправить email", description = "Отправляет письмо пользователю")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Письмо отправлено"),
            @ApiResponse(responseCode = "500", description = "Ошибка отправки")
    })
    @PostMapping
    public ResponseEntity<String> sendEmail(@Valid @RequestBody EmailRequest request) {
        emailService.sendEmail(request);
        return ResponseEntity.ok("Письмо отправлено");
    }
}