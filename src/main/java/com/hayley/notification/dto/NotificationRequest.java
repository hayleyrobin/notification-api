package com.hayley.notification.dto;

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
    private String type;
    private String recipient;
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
