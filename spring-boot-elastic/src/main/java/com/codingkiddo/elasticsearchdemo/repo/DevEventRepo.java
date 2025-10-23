package com.codingkiddo.elasticsearchdemo.repo;

import com.codingkiddo.elasticsearchdemo.model.DevEvent;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import java.util.List;

public interface DevEventRepo extends ElasticsearchRepository<DevEvent, String> {
    List<DevEvent> findByCategory(String category);
    List<DevEvent> findByTextContaining(String text);
}
