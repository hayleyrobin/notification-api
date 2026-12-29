package com.hayley.testinglab;

import org.springframework.stereotype.Service;

import com.hayley.testinglab.AdEvent.EventType;

@Service
public class AdEventFilter {

    public boolean shouldForward(AdEvent event) {

        if (event == null
                || event.campaignId() == null
                || event.campaignId().isBlank()) {
            return false;
        }

        return event.type() == EventType.COMPLETED;
    }
}