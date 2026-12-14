package com.hayley.notification.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConfigController {

    @Value("${notification.enabled}")
    private boolean notificationEnabled;

    @GetMapping("/config/status")
    public String getStatus() {
        return "Notifications enabled: " + notificationEnabled;
    }
}