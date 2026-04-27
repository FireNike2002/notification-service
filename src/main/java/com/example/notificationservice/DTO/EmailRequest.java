package com.example.notificationservice.DTO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record EmailRequest(
        @Email
        @NotBlank
        @Schema(example = "nmikehin@gmail.com")
        String to,

        @NotBlank
        @Schema(example = "тест")
        String subject,

        @NotBlank
        @Schema(example = "здесь есть текст")
        String message
) {}