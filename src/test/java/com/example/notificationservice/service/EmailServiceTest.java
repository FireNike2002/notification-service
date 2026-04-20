package com.example.notificationservice.service;

import com.example.notificationservice.DTO.EmailRequest;
import jakarta.mail.internet.MimeMessage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.javamail.JavaMailSender;

import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class EmailServiceTest {

    @Mock
    private JavaMailSender mailSender;

    @InjectMocks
    private EmailService emailService;

    @Test
    void shouldSendEmail() {

        // given
        EmailRequest request = new EmailRequest(
                "nmikehin@gmail.com",
                "Hello",
                "World"
        );

        MimeMessage mimeMessage = mock(MimeMessage.class);

        when(mailSender.createMimeMessage()).thenReturn(mimeMessage);

        // when
        emailService.sendEmail(request);

        // then
        verify(mailSender, times(1)).send(mimeMessage);
    }
}