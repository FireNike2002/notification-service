package com.example.notificationservice.service;

import com.example.notificationservice.DTO.EmailRequest;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendEmail(EmailRequest request) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setFrom("mikehina@list.ru");
            helper.setTo(request.to());
            helper.setSubject(request.subject());
            helper.setText(request.message());

            mailSender.send(message);

            System.out.println("EMAIL SENT to " + request.to());

        } catch (Exception e) {
            System.out.println("EMAIL FAILED");
            e.printStackTrace();
        }
    }
}