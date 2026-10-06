package com.hayley.notification.manager;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.hayley.notification.dto.NotificationResponse;
import com.hayley.notification.dto.UpdateNotificationRequest;
import com.hayley.notification.entity.Notification;
import com.hayley.notification.entity.User;
import com.hayley.notification.exception.NotificationNotFoundException;
import com.hayley.notification.repository.NotificationRepository;
import com.hayley.notification.repository.UserRepository;
import com.hayley.notification.service.NotificationService;

@Service
public class NotificationManager {
    private final Map<String, NotificationService> notificationStrategies;
    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

    NotificationManager(
        Map<String, NotificationService> notificationStrategies,
        NotificationRepository notificationRepository,
        UserRepository userRepository
    ) {
        this.notificationStrategies = notificationStrategies;
        this.notificationRepository = notificationRepository;
        this.userRepository = userRepository;
    }

    public void notifyUser(String notificationType, String recipient, String message, Long userId){
        // Select which notification strategy to use
        NotificationService selectedService = notificationStrategies.get(notificationType.toLowerCase());

        // Guard against unsupported notification types
        if(selectedService == null){
            throw new IllegalArgumentException("Unsupported notification type: " + notificationType);
        }

        // Find the User this notification belongs to
        User user = userRepository
                    .findById(userId)
                    .orElseThrow(() ->
                        new RuntimeException("User not found with id: " + userId)
        );

        // Send the notification using the selected strategy
        selectedService.send(recipient, message);

        // Create the Notification entity
        Notification notification = new Notification(notificationType, recipient, message, LocalDateTime.now());
        
        // Connect Notification -> User
        notification.setUser(user);

        // Save the Notification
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
        Notification notification = notificationRepository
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

    public List<NotificationResponse> getNotificationsByUserAndType(Long userId, String type) {
        List<Notification> notifications = notificationRepository.findByUserAndType(userId, type);

        return notifications
            .stream()
            .map(notification -> mapToResponse(notification))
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
