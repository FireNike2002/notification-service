package com.example.notificationservice.DTO;

import org.springframework.hateoas.RepresentationModel;

public class EmailResponse extends RepresentationModel<EmailResponse> {

    private String message;

    public EmailResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}