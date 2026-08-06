package com.hayley.notification.service;

import org.springframework.stereotype.Service;

@Service("email")
public class EmailNotificationService implements NotificationService {

    @Override
    public void send(String recipient, String message) {
        System.out.println("Email notifcation sent!");
    }
    
}
