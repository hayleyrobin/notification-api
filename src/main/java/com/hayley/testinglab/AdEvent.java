package com.hayley.testinglab;

public record AdEvent(String campaignId, EventType type, Long watchedMillis) {
    
    public enum EventType {
        STARTED,
        COMPLETED,
        SKIPPED
    }
} 