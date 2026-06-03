package org.example.service;

import org.example.model.UserActivityEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;

@Service
public class ConsumerService {

    private final Counter enrollCounter;
    private final Counter buyCounter;

    public ConsumerService(MeterRegistry registry) {
        this.enrollCounter = Counter.builder("user_enroll_events_total")
                                .description("Total Enroll Events")
                                .register(registry);

        this.buyCounter = Counter.builder("user_buy_events_total")
                                .description("Total Buy Events")
                                .register(registry);
    }

    @KafkaListener(
        topics = "user-activity-topic",
        groupId = "analytics-group" 
    ) 
    public void consumeEvent(UserActivityEvent event) {
        System.out.println("Recieved Event: " + event);
        if("ENROLL_NOW".equals(event.getEventType())) {
            enrollCounter.increment();
        }

        if("BUY_NOW".equals(event.getEventType())) {
            buyCounter.increment();
        }
    }

}
