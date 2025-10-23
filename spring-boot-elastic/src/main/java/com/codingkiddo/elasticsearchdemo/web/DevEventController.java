package com.codingkiddo.elasticsearchdemo.web;

import com.codingkiddo.elasticsearchdemo.model.DevEvent;
import com.codingkiddo.elasticsearchdemo.repo.DevEventRepo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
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

//    @GetMapping
//    public Page<DevEvent> all(@RequestParam(defaultValue = "0") int page,
//            @RequestParam(defaultValue = "20") int size) {
//        return repo.findAll(PageRequest.of(page, size));
//    }
    
//    This one’s classic Spring MVC: your method parameter names weren’t retained at compile time, 
//    so @RequestParam/@PathVariable without explicit names can’t be bound.
//    You’ve got two clean fixes—do either (or both):
//    A) Specify names on your controller params
//	B) Or enable -parameters in Maven (keeps param names at compile)
//    <plugin>
//	  <groupId>org.apache.maven.plugins</groupId>
//	  <artifactId>maven-compiler-plugin</artifactId>
//	  <version>3.11.0</version>
//	  <configuration>
//	    <release>21</release>
//	    <parameters>true</parameters> <!-- <== adds -parameters -->
//	  </configuration>
//	</plugin>


    @GetMapping
    public Page<DevEvent> all(
        @RequestParam(name = "page", defaultValue = "0") int page,
        @RequestParam(name = "size", defaultValue = "20") int size) {
      return repo.findAll(PageRequest.of(page, size));
    }

    @GetMapping("/category/{category}")
    public List<DevEvent> byCategory(@PathVariable("category") String category) {
      return repo.findByCategory(category);
    }

    @GetMapping("/search")
    public List<DevEvent> search(@RequestParam(name = "q") String q) {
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
