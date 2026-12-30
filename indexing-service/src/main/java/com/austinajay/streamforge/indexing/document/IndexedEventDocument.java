package com.austinajay.streamforge.indexing.document;

import com.austinajay.streamforge.events.EventSeverity;
import java.time.Instant;
import java.util.Map;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

@Document(indexName = "streamforge-events")
public class IndexedEventDocument {

    @Id
    private String eventId;

    @Field(type = FieldType.Keyword)
    private String sourceService;

    @Field(type = FieldType.Keyword)
    private EventSeverity severity;

    @Field(type = FieldType.Text)
    private String message;

    @Field(type = FieldType.Keyword)
    private String traceId;

    @Field(type = FieldType.Object)
    private Map<String, String> attributes;

    @Field(type = FieldType.Date)
    private Instant occurredAt;

    public IndexedEventDocument() {}

    public IndexedEventDocument(
            String eventId,
            String sourceService,
            EventSeverity severity,
            String message,
            String traceId,
            Map<String, String> attributes,
            Instant occurredAt) {
        this.eventId = eventId;
        this.sourceService = sourceService;
        this.severity = severity;
        this.message = message;
        this.traceId = traceId;
        this.attributes = attributes;
        this.occurredAt = occurredAt;
    }

    public String getEventId() { return eventId; }
    public String getSourceService() { return sourceService; }
    public EventSeverity getSeverity() { return severity; }
    public String getMessage() { return message; }
    public String getTraceId() { return traceId; }
    public Map<String, String> getAttributes() { return attributes; }
    public Instant getOccurredAt() { return occurredAt; }
}
