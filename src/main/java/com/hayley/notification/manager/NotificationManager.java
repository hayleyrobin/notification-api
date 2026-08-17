package com.hayley.notification.manager;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.hayley.notification.dto.NotificationResponse;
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
        
        return notifications.stream()
            .map(notification -> new NotificationResponse(
                notification.getId(),
                notification.getType(),
                notification.getRecipient(),
                notification.getMessage(),
                notification.getCreatedAt()
                )
            )
            .toList();  // List<NotificationResponse>
    }

    public NotificationResponse getNotificationById(Long id){
        Notification notification= notificationRepository
        .findById(id)
        .orElseThrow(() -> new NotificationNotFoundException("Notification not found with id: " + id));

        return new NotificationResponse(
            notification.getId(), 
            notification.getType(), 
            notification.getRecipient(), 
            notification.getMessage(), 
            notification.getCreatedAt()
        );
    }
}
