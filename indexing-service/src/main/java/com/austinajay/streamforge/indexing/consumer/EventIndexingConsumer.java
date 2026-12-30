package com.austinajay.streamforge.indexing.consumer;

import com.austinajay.streamforge.events.StreamTopics;
import com.austinajay.streamforge.events.TelemetryEvent;
import com.austinajay.streamforge.indexing.document.IndexedEventDocument;
import com.austinajay.streamforge.indexing.repository.IndexedEventRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class EventIndexingConsumer {

    private static final Logger log = LoggerFactory.getLogger(EventIndexingConsumer.class);

    private final IndexedEventRepository repository;
    private final KafkaTemplate<String, TelemetryEvent> dlqKafkaTemplate;

    public EventIndexingConsumer(
            IndexedEventRepository repository,
            KafkaTemplate<String, TelemetryEvent> dlqKafkaTemplate) {
        this.repository = repository;
        this.dlqKafkaTemplate = dlqKafkaTemplate;
    }

    @KafkaListener(topics = StreamTopics.RAW_EVENTS, groupId = "streamforge-indexer-group")
    public void consume(TelemetryEvent event) {
        try {
            var doc = new IndexedEventDocument(
                    event.eventId(),
                    event.sourceService(),
                    event.severity(),
                    event.message(),
                    event.traceId(),
                    event.attributes(),
                    event.occurredAt());
            repository.save(doc);
            log.debug("Indexed event {} to Elasticsearch", event.eventId());
        } catch (Exception ex) {
            log.error("Failed to index event {}, routing to DLQ", event.eventId(), ex);
            dlqKafkaTemplate.send(StreamTopics.DLQ_EVENTS, event.sourceService(), event);
        }
    }
}
