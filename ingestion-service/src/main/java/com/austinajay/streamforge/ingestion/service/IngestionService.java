package com.austinajay.streamforge.ingestion.service;

import com.austinajay.streamforge.events.StreamTopics;
import com.austinajay.streamforge.events.TelemetryEvent;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class IngestionService {

    private static final Logger log = LoggerFactory.getLogger(IngestionService.class);
    private final KafkaTemplate<String, TelemetryEvent> kafkaTemplate;

    public IngestionService(KafkaTemplate<String, TelemetryEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(TelemetryEvent event) {
        log.debug("Publishing telemetry event {} from {}", event.eventId(), event.sourceService());
        kafkaTemplate.send(StreamTopics.RAW_EVENTS, event.sourceService(), event);
    }

    public int publishBatch(List<TelemetryEvent> events) {
        events.forEach(this::publish);
        return events.size();
    }
}
