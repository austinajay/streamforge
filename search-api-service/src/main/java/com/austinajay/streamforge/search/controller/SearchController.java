package com.austinajay.streamforge.search.controller;

import com.austinajay.streamforge.events.EventSeverity;
import com.austinajay.streamforge.search.document.SearchEventDocument;
import com.austinajay.streamforge.search.repository.EventSearchRepository;
import java.util.Map;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/search")
public class SearchController {

    private final EventSearchRepository repository;

    public SearchController(EventSearchRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public Page<SearchEventDocument> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String service,
            @RequestParam(required = false) EventSeverity severity,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        var pageable = PageRequest.of(page, size);
        if (keyword != null && !keyword.isBlank()) {
            return repository.findByMessageContaining(keyword, pageable);
        }
        if (service != null && !service.isBlank()) {
            return repository.findBySourceService(service, pageable);
        }
        if (severity != null) {
            return repository.findBySeverity(severity, pageable);
        }
        return repository.findAll(pageable);
    }

    @GetMapping("/{eventId}")
    public ResponseEntity<SearchEventDocument> getById(@PathVariable String eventId) {
        return repository.findById(eventId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/stats")
    public Map<String, Object> stats() {
        return Map.of("totalIndexedEvents", repository.count());
    }
}
