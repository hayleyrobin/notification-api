package com.hayley.notification.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration // this class provides application configuration.
public class KafkaTopicConfig {
    
    @Bean // NewTopic object as a Spring bean
    public NewTopic notificationTopic(
        @Value("${app.kafka.topic}") String topicName) { // yaml file passes topic name into our method

        return TopicBuilder.name(topicName) // Describes a Kafka topic with one partition and one replica.
            .partitions(1)
            .replicas(1)
            .build();
    }
}
