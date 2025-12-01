package com.example.demo.controller;

import com.example.demo.kafka.NotificationProducer;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationProducer producer;

    public NotificationController(NotificationProducer producer) {
        this.producer = producer;
    }

    @PostMapping("/send")
    public String sendNotification(@RequestParam String message) {
        producer.sendNotification(message);
        return "Notification sent: " + message;
    }
}
