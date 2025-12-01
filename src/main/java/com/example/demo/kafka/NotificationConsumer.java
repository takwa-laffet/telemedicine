package com.example.demo.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationConsumer {

    @KafkaListener(topics = "notifications", groupId = "telemed-group")
    public void listen(String message) {
        System.out.println("Kafka Consumer: Received -> " + message);
    }
}
