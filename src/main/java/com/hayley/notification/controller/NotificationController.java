package com.hayley.notification.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hayley.notification.dto.NotificationRequest;
import com.hayley.notification.manager.NotificationManager;

/*  Controller: HTTP request-handling classes; 
    RestController: Tells Spring this bean handles HTTP requests and returns response data.  
    @RequestMapping("/notifications"): sets the base URL
    @PostMapping: POST /notifications
    @RequestBody: Tells Spring to convert the incoming JSON body into a NotificationRequest object.
*/

@RestController
@RequestMapping("/notifications")
public class NotificationController {
    private final NotificationManager notificationManager;

    NotificationController(NotificationManager notificationManager){
        this.notificationManager = notificationManager;
    }

    // adds an HttpStatusCode status code
    @PostMapping
    public ResponseEntity<String> sendNotification(@RequestBody NotificationRequest request){
        notificationManager.notifyUser(request.getType(), request.getRecipient(), request.getMessage());

        return ResponseEntity.ok("Notification sent successfully");
    }
}
