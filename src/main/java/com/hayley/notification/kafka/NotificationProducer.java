package com.hayley.notification.kafka;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service 
public class NotificationProducer {
    
    private final KafkaTemplate<String, String> kafkaTemplate; // Spring Kafka's helper for producing messages.
    private final String topic;
    
    public NotificationProducer( KafkaTemplate<String, String> kafkaTemplate, @Value("${app.kafka.topic") String topic) {

        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public void sendNotification(String message){
        kafkaTemplate.send(topic, message); // send() method is asynchronous and returns a future that can be used to track success or failure.
    }
}
