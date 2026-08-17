package com.hayley.notification.dto;

import java.time.LocalDateTime;

public class NotificationResponse {

    private Long id;
    private String type;
    private String recipient;
    private String message;
    private LocalDateTime createdAt;

    public NotificationResponse(
            Long id,
            String type,
            String recipient,
            String message,
            LocalDateTime createdAt
    ) {
        this.id = id;
        this.type = type;
        this.recipient = recipient;
        this.message = message;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
