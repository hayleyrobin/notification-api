package com.hayley.notification.manager;

import java.util.Map;

import org.springframework.stereotype.Service;

import com.hayley.notification.service.NotificationService;

@Service
public class NotificationManager {
    private final Map<String, NotificationService> notificationStrategy;

    NotificationManager(Map<String, NotificationService> notificationStrategy){
        this.notificationStrategy = notificationStrategy;
    }

    public void notifyUser(String notificationType, String recipient, String message){
        // select which notification type
        NotificationService selectedService = notificationStrategy.get(notificationType.toLowerCase());

        // guard
        if(selectedService == null){
            throw new IllegalArgumentException(
                "Unsupported notification type: " + notificationType
            );
        }
        selectedService.send(recipient, message);
    }
}
