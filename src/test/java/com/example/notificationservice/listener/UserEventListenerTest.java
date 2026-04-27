package com.example.notificationservice.listener;

import com.example.event.UserEvent;
import com.example.notificationservice.service.EmailService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class UserEventListenerTest {

    @Mock
    private EmailService emailService;

    @InjectMocks
    private UserEventListener listener;

    @Test
    void shouldHandleCreatedUser() {
        UserEvent event = new UserEvent(1L, "agasdgh@gmail.com", "second", "Create");

        listener.handle(event);

        verify(emailService).sendEmail(any());
    }
}