package com.hayley.notification.service;

import org.springframework.stereotype.Service;

@Service("push")
public class PushNotificationService implements NotificationService {

    @Override
    public void send(String recipient, String message) {
        System.out.println("Push Notification sent!");
    }
    
}
