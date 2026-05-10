package com.example.notificationservice.service;

import com.example.notificationservice.DTO.EmailRequest;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class EmailService {

    private static final Logger log = LoggerFactory.getLogger(EmailService.class);

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }


    @CircuitBreaker(name = "emailService", fallbackMethod = "fallback")
    public void sendEmail(EmailRequest request) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setFrom("mikehina@list.ru");
            helper.setTo(request.to());
            helper.setSubject(request.subject());
            helper.setText(request.message());
            mailSender.send(message);

            log.info("Email sent to {}", request.to());

        } catch (Exception e) {
            log.error("Failed to send email to {}", request.to(), e);
            throw new RuntimeException(e);
        }
    }

    public void fallback(EmailRequest request, Throwable ex) {
        log.warn("FALLBACK: email not sent to {}. Reason: {}", request.to(), ex.getMessage());
    }
}