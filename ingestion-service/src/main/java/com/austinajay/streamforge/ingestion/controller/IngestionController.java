package com.austinajay.streamforge.ingestion.controller;

import com.austinajay.streamforge.events.TelemetryEvent;
import com.austinajay.streamforge.ingestion.service.IngestionService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/events")
public class IngestionController {

    private final IngestionService ingestionService;

    public IngestionController(IngestionService ingestionService) {
        this.ingestionService = ingestionService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public Map<String, String> ingest(@Valid @RequestBody TelemetryEvent event) {
        ingestionService.publish(event);
        return Map.of("status", "ACCEPTED", "eventId", event.eventId());
    }

    @PostMapping("/batch")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public Map<String, Object> ingestBatch(@Valid @RequestBody List<TelemetryEvent> events) {
        int count = ingestionService.publishBatch(events);
        return Map.of("status", "ACCEPTED", "publishedCount", count);
    }
}
