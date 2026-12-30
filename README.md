# StreamForge

**StreamForge** is an event-driven **Java 21 + Spring Boot 3.4 + Apache Kafka + Elasticsearch** microservices platform built for high-throughput telemetry ingestion, resilient asynchronous indexing (with Dead-Letter Topic & retry backoff), and full-text search & analytics.

## Architecture

```text
Client ──► API Gateway (:8080)
               ├── POST /api/v1/events/**  ──► Ingestion Service (:8081) ──► Kafka (streamforge.events.raw)
               │                                                                 │
               │                                                                 ▼
               │                                                         Indexing Service (:8082)
               │                                                         (Retry + DLQ: streamforge.events.dlq)
               │                                                                 │
               │                                                                 ▼
               └── GET  /api/v1/search/**  ──► Search API Service (:8083) ◄── Elasticsearch 8 (:9200)
```

## Modules
- `streamforge-events` — Shared immutable Java 21 `record` contracts (`TelemetryEvent`, `EventSeverity`, `StreamTopics`)
- `ingestion-service` (`:8081`) — Validated REST ingestion + batch endpoint + Kafka producer + OpenAPI
- `indexing-service` (`:8082`) — Kafka consumer + non-blocking retry/DLQ + Elasticsearch bulk indexer
- `search-api-service` (`:8083`) — Full-text, service, severity, and aggregation search REST API
- `api-gateway` (`:8080`) — Spring Cloud Gateway edge router

## Quick Start (Docker Compose)
```bash
docker compose up -d --build
```
- **API Gateway:** http://localhost:8080
- **Ingestion Swagger UI:** http://localhost:8081/swagger-ui.html
- **Search Swagger UI:** http://localhost:8083/swagger-ui.html
- **Kibana:** http://localhost:5601

## Local Maven Build & Tests
```bash
mvn -B verify
```
