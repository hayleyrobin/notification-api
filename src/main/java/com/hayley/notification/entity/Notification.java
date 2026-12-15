package com.hayley.notification.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Notification {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String recipient;
    private String type;
    private String message;
    private LocalDateTime createdAt;

    @ManyToOne // Many Notification entities can reference the same User.
    @JoinColumn(name = "user_id") // Store that relationship using a foreign-key column called user_id in the NOTIFICATION table.
    private User user;

    public Notification(){}

    public Notification(
            String type,
            String recipient,
            String message,
            LocalDateTime createdAt
    ){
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

    public void setType(String type) {
        this.type = type;
    }

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
