package com.hayley.notification.controller;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hayley.notification.dto.NotificationRequest;
import com.hayley.notification.dto.NotificationResponse;
import com.hayley.notification.dto.UpdateNotificationRequest;
import com.hayley.notification.entity.Notification;
import com.hayley.notification.manager.NotificationManager;

import jakarta.validation.Valid;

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

    // adds an HttpStatusCode status code sent to client
    @PostMapping
    public ResponseEntity<String> sendNotification(@Valid @RequestBody NotificationRequest request){
        notificationManager.notifyUser(request.getType(), request.getRecipient(), request.getMessage(), request.getUserId());

        return ResponseEntity.ok("Notification sent successfully");
    }

    @GetMapping
    public List<NotificationResponse> getAllNotifications(@RequestParam(required = false) String type, Pageable pageable) {
        if(type != null){
             return notificationManager.getNotificationsByType(type);
        }
        return notificationManager.getAllNotifications(pageable).getContent();
    }

    @GetMapping("/{id}")
    public NotificationResponse getNotificationById( @PathVariable Long id) {
        return notificationManager.getNotificationById(id);
    }

    @GetMapping("/user/{userId}")
    public List<NotificationResponse> getNotificationsByUserAndType( @PathVariable Long userId, @RequestParam String type) {
        return notificationManager.getNotificationsByUserAndType(userId, type);
    }

    @PutMapping("/{id}")
    public NotificationResponse updateNotification( @PathVariable Long id, @Valid @RequestBody UpdateNotificationRequest request){
        return notificationManager.updateNotification(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteNotfication( @PathVariable Long id){
        notificationManager.deleteNotification(id);
        return ResponseEntity.ok("Notification deleted successfully");
    }

}
