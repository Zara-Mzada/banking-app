package com.userservice.kafka.producer;

import com.userservice.kafka.event.UserCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserEventProducer {
    private final KafkaTemplate<String, UserCreatedEvent> kafkaTemplate;

    @Value("${kafka.topics.user-created}")
    private String userCreatedTopic;

    public void publishUserCreated(UserCreatedEvent event) {
        kafkaTemplate.send(userCreatedTopic, event.getUserId().toString(), event);
    }
}
