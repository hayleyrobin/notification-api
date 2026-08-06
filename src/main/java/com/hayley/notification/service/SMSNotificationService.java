package com.hayley.notification.service;

import org.springframework.stereotype.Service;

@Service("sms")
public class SMSNotificationService implements NotificationService {

    @Override
    public void send(String recipient, String message) {
        System.out.println("SMS Notifcation sent!");
    }
    
}
