package com.hayley.notification.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UpdateNotificationRequest {

    @NotBlank(message = "Type is required")
    private String type;

    @NotBlank(message = "Recipient is required")
    private String recipient;

    @NotBlank(message = "Message is required")
    @Size(max = 500, message = "Message cannot exceed 500 characters")
    private String message;

    public String getType() { return type; }

    public void setType(String type){
        this.type = type;
    }

    public String getRecipient() { return recipient; }

    public void setRecipient(String recipient){
        this.recipient = recipient;
    }

    public String getMessage() { return message; }

    public void setMessage(String message){
        this.message = message;
    }

}