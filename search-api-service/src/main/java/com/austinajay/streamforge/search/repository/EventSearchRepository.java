package com.austinajay.streamforge.search.repository;

import com.austinajay.streamforge.events.EventSeverity;
import com.austinajay.streamforge.search.document.SearchEventDocument;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface EventSearchRepository extends ElasticsearchRepository<SearchEventDocument, String> {
    Page<SearchEventDocument> findBySourceService(String sourceService, Pageable pageable);
    Page<SearchEventDocument> findBySeverity(EventSeverity severity, Pageable pageable);
    Page<SearchEventDocument> findByMessageContaining(String keyword, Pageable pageable);
}
