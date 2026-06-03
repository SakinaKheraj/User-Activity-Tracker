package org.example.service;

import org.example.model.UserActivityEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProducerService {

    private final KafkaTemplate<String, UserActivityEvent> kafkaTemplate;
    private static final String TOPIC = "user-activity-topic";

    public void publishEvent(UserActivityEvent event) {
        kafkaTemplate.send(
            TOPIC,
            event   
        );

        System.out.println("Published Event: " + event);
    }
}
