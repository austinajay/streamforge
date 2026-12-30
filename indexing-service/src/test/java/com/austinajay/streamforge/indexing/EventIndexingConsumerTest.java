package com.austinajay.streamforge.indexing;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

import com.austinajay.streamforge.events.EventSeverity;
import com.austinajay.streamforge.events.StreamTopics;
import com.austinajay.streamforge.events.TelemetryEvent;
import com.austinajay.streamforge.indexing.consumer.EventIndexingConsumer;
import com.austinajay.streamforge.indexing.document.IndexedEventDocument;
import com.austinajay.streamforge.indexing.repository.IndexedEventRepository;
import java.time.Instant;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;

@ExtendWith(MockitoExtension.class)
class EventIndexingConsumerTest {

    @Mock
    private IndexedEventRepository repository;

    @Mock
    private KafkaTemplate<String, TelemetryEvent> dlqKafkaTemplate;

    @InjectMocks
    private EventIndexingConsumer consumer;

    @Test
    void consumeSavesDocumentToElasticsearch() {
        var event = new TelemetryEvent(
                "evt-201",
                "billing-api",
                EventSeverity.INFO,
                "Invoice settled",
                "tr-201",
                Map.of(),
                Instant.now());

        consumer.consume(event);

        verify(repository).save(any(IndexedEventDocument.class));
        verify(dlqKafkaTemplate, never()).send(any(), any(), any());
    }

    @Test
    void consumeRoutesToDlqWhenElasticsearchFails() {
        var event = new TelemetryEvent(
                "evt-202",
                "billing-api",
                EventSeverity.ERROR,
                "Timeout calling gateway",
                "tr-202",
                Map.of(),
                Instant.now());
        doThrow(new RuntimeException("ES unavailable")).when(repository).save(any());

        consumer.consume(event);

        verify(dlqKafkaTemplate).send(StreamTopics.DLQ_EVENTS, "billing-api", event);
    }
}
