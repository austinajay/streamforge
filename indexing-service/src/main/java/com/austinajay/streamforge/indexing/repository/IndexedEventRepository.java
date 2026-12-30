package com.austinajay.streamforge.indexing.repository;

import com.austinajay.streamforge.indexing.document.IndexedEventDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface IndexedEventRepository extends ElasticsearchRepository<IndexedEventDocument, String> {}
