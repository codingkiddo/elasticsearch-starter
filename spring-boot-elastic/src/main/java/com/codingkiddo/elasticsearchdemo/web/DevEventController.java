package com.codingkiddo.elasticsearchdemo.web;

import com.codingkiddo.elasticsearchdemo.model.DevEvent;
import com.codingkiddo.elasticsearchdemo.repo.DevEventRepo;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/events")
@Validated
public class DevEventController {

    private final DevEventRepo repo;

    public DevEventController(DevEventRepo repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<DevEvent> all() {
        return (List<DevEvent>) repo.findAll();
    }

    @GetMapping("/category/{category}")
    public List<DevEvent> byCategory(@PathVariable String category) {
        return repo.findByCategory(category);
    }

    @GetMapping("/search")
    public List<DevEvent> search(@RequestParam("q") String q) {
        return repo.findByTextContaining(q);
    }

    @PostMapping
    public ResponseEntity<DevEvent> create(@RequestBody DevEvent in) {
        if (in.getId() == null || in.getId().isBlank()) {
            in.setId(UUID.randomUUID().toString());
        }
        if (in.getTs() == null) {
            in.setTs(Instant.now());
        }
        DevEvent saved = repo.save(in);
        return ResponseEntity.ok(saved);
    }
}
