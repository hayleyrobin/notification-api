package com.hayley.notification.manager;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.hayley.notification.dto.NotificationResponse;
import com.hayley.notification.dto.UpdateNotificationRequest;
import com.hayley.notification.entity.Notification;
import com.hayley.notification.exception.NotificationNotFoundException;
import com.hayley.notification.repository.NotificationRepository;
import com.hayley.notification.service.NotificationService;

@Service
public class NotificationManager {
    private final Map<String, NotificationService> notificationStrategies;
    private final NotificationRepository notificationRepository;

    NotificationManager(
        Map<String, NotificationService> notificationStrategies,
        NotificationRepository notificationRepository
    ) {
        this.notificationStrategies = notificationStrategies;
        this.notificationRepository = notificationRepository;
    }

    public void notifyUser(String notificationType, String recipient, String message){
        // select which notification type
        NotificationService selectedService = notificationStrategies.get(notificationType.toLowerCase());

        // guard
        if(selectedService == null){
            throw new IllegalArgumentException("Unsupported notification type: " + notificationType);
        }
        selectedService.send(recipient, message);

        // create entity & save it
        Notification notification = new Notification(notificationType, recipient, message, LocalDateTime.now());
        notificationRepository.save(notification);
    }

    public List<NotificationResponse> getAllNotifications() {
        List<Notification> notifications = notificationRepository.findAll();
        
        return notifications
            .stream()
            .map(notification -> mapToResponse(notification))
            .toList();  // List<NotificationResponse>
    }

    public NotificationResponse getNotificationById(Long id){
        Notification notification= notificationRepository
        .findById(id)
        .orElseThrow(() -> new NotificationNotFoundException("Notification not found with id: " + id));

        return mapToResponse(notification);
    }

    public List<NotificationResponse> getNotificationsByType(String type){
        List<Notification> notificationsType = notificationRepository.findByType(type);

        return notificationsType
            .stream()
            .map(this::mapToResponse)
            .toList();
    }

    public NotificationResponse updateNotification(Long id, UpdateNotificationRequest request){
        Notification notification = notificationRepository
                .findById(id)
                .orElseThrow(() -> new NotificationNotFoundException("Notification not found with id: " + id));
        
        // if notification exists, update and save
        notification.setType(request.getType());
        notification.setRecipient(request.getRecipient());
        notification.setMessage(request.getMessage());

        Notification updated = notificationRepository.save(notification);
        return mapToResponse(updated);
    }

    public void deleteNotification(Long id){

        Notification notification = notificationRepository
                                    .findById(id)
                                    .orElseThrow(() -> new NotificationNotFoundException("Notification not found with id: " + id));
        
        notificationRepository.delete(notification);
    }

    private NotificationResponse mapToResponse(Notification notification) {
        return new NotificationResponse(
            notification.getId(),
            notification.getType(),
            notification.getRecipient(),
            notification.getMessage(),
            notification.getCreatedAt()
        );
    }
}
