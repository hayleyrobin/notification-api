package com.hayley.testinglab;

import org.junit.jupiter.api.Test;
import com.hayley.testinglab.AdEvent.EventType;
import static org.assertj.core.api.Assertions.assertThat;

class AdEventFilterTest {

    private final AdEventFilter filter = new AdEventFilter();

    @Test
    void yourFirstTest() {
        // Arrange: Create the input & dependencies
        AdEvent event = new AdEvent("2", EventType.COMPLETED, 1001L);
        
        // Act: Call shouldForward()
        boolean result = filter.shouldForward(event);

        // Assert: Verify the result
        assertThat(result).isTrue();
    }
}