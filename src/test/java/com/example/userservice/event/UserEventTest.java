package com.example.userservice.event;

import com.example.event.UserEvent;
import com.example.notificationservice.service.UserEventProducer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class UserEventTest {

    @Mock
    private KafkaTemplate<String, UserEvent> kafkaTemplate;

    @InjectMocks
    private UserEventProducer producer;

    @Test
    void shouldSendEvent() {
        UserEvent event = new UserEvent(1L, "asdgwad@gmail.com", "First", "Create");

        producer.send(event);

        verify(kafkaTemplate).send("user-events", event);
    }
}