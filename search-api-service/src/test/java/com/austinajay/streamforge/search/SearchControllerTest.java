package com.austinajay.streamforge.search;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.austinajay.streamforge.events.EventSeverity;
import com.austinajay.streamforge.search.controller.SearchController;
import com.austinajay.streamforge.search.document.SearchEventDocument;
import com.austinajay.streamforge.search.repository.EventSearchRepository;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

@ExtendWith(MockitoExtension.class)
class SearchControllerTest {

    @Mock
    private EventSearchRepository repository;

    @InjectMocks
    private SearchController controller;

    @Test
    void searchByKeywordDelegatesToRepository() {
        var doc = new SearchEventDocument(
                "evt-1", "orders-api", EventSeverity.ERROR, "Timeout", "tr-1", Map.of(), Instant.now());
        when(repository.findByMessageContaining(eq("Timeout"), any(Pageable.class)))
                .thenReturn(new PageImpl<>(List.of(doc)));

        var result = controller.search("Timeout", null, null, 0, 10);

        assertThat(result.getTotalElements()).isEqualTo(1);
        verify(repository).findByMessageContaining(eq("Timeout"), any(Pageable.class));
    }
}
