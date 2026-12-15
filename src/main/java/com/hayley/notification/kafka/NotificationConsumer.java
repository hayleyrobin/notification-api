package com.hayley.notification.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component 
public class NotificationConsumer {
    
    @KafkaListener(topics = "${app.kafka.topic}") // @KafkaListener to receive a message.
    public void receiveNotification(String message) {

        System.out.println("Received: " + message);
    }
}
