package com.hayley.notification.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/* A DTO is an object used to carry data into or out of your API. 
    For this json request:
    {
    "type": "sms",
    "recipient": "555-555-0928",
    "message": "Your order is ready!"
    }
    Spring will create a NotificationRequest object and fill its fields.
*/

public class NotificationRequest {
    @NotBlank(message = "Type is required")
    private String type;

    @NotBlank(message = "Recipient is required")
    private String recipient;

    @NotBlank(message = "Message is required")
    @Size(max = 500, message = "Message cannot exceed 500 characters")
    private String message;

    private Long userId; // just userID; our service layer is responsible for finding the actual User entity.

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

    public Long getUserId(){
        return userId;
    }
    public void setUserId(Long userId){
        this.userId = userId;
    }
}
