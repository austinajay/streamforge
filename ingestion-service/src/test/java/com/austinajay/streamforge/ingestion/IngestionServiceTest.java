package com.austinajay.streamforge.ingestion;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import com.austinajay.streamforge.events.EventSeverity;
import com.austinajay.streamforge.events.StreamTopics;
import com.austinajay.streamforge.events.TelemetryEvent;
import com.austinajay.streamforge.ingestion.service.IngestionService;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;

@ExtendWith(MockitoExtension.class)
class IngestionServiceTest {

    @Mock
    private KafkaTemplate<String, TelemetryEvent> kafkaTemplate;

    @InjectMocks
    private IngestionService ingestionService;

    @Test
    void publishSendsEventToRawTopicKeyedBySourceService() {
        var event = new TelemetryEvent(
                "evt-101",
                "checkout-api",
                EventSeverity.INFO,
                "Payment authorized",
                "tr-991",
                Map.of("region", "us-east-1"),
                Instant.now());

        ingestionService.publish(event);

        verify(kafkaTemplate, times(1)).send(StreamTopics.RAW_EVENTS, "checkout-api", event);
    }

    @Test
    void publishBatchPublishesEveryEvent() {
        var e1 = new TelemetryEvent("evt-1", "auth-api", EventSeverity.INFO, "Login ok", null, Map.of(), Instant.now());
        var e2 = new TelemetryEvent("evt-2", "auth-api", EventSeverity.WARN, "Slow token", null, Map.of(), Instant.now());

        int count = ingestionService.publishBatch(List.of(e1, e2));

        assertThat(count).isEqualTo(2);
        verify(kafkaTemplate).send(StreamTopics.RAW_EVENTS, "auth-api", e1);
        verify(kafkaTemplate).send(StreamTopics.RAW_EVENTS, "auth-api", e2);
    }
}
