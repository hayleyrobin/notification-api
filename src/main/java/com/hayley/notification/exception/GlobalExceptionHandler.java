package com.hayley.notification.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotificationNotFoundException.class)
    public ResponseEntity<String> handleNotificationNotFound(NotificationNotFoundException exception) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(exception.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationErrors(MethodArgumentNotValidException exception){
        Map<String, String> errors = new HashMap<>();

        exception.getBindingResult() // gets the validation result.
            .getFieldErrors() // gets errors like type → Type is required, recipient → Recipient is required, message → Message is required
            .forEach(error -> errors.put(error.getField(), error.getDefaultMessage())); // Loop through them and build map<"type", "type is required">

        return ResponseEntity // Postman / client recieves:
                .badRequest() // 400 Bad Request
                .body(errors); // Spring/Jackson then turns that errors map into JSON.
    }
}
