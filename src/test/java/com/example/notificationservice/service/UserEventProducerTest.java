package com.example.notificationservice.service;

import com.example.event.UserEvent;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class UserEventProducerTest {

    @Mock
    private KafkaTemplate<String, UserEvent> kafkaTemplate;

    @InjectMocks
    private UserEventProducer producer;

    @Test
    void SendEvent() {

        UserEvent event = new UserEvent(
                1L,
                "Sdaf@gmail.com",
                "firsr",
                "Create"
        );

        producer.send(event);

        verify(kafkaTemplate).send("user-events", event);
    }
}