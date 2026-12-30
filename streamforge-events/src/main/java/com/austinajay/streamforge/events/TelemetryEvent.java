package com.austinajay.streamforge.events;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.Instant;
import java.util.Map;

public record TelemetryEvent(
        @NotBlank String eventId,
        @NotBlank String sourceService,
        @NotNull EventSeverity severity,
        @NotBlank String message,
        String traceId,
        Map<String, String> attributes,
        @NotNull Instant occurredAt
) {}
