package com.sms.marks.controller;
import com.sms.marks.model.MarksRecord;
import com.sms.marks.service.MarksService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/marks")
@Tag(name = "Marks Management Service", description = "CRUD APIs, Resilience4J CircuitBreaker & Kafka consumer")
public class MarksController {
    private final MarksService service;
    public MarksController(MarksService service) { this.service = service; }

    @GetMapping("/health")
    public Map<String, String> health() { return Map.of("service", "marks-service", "status", "UP"); }

    @GetMapping("/resilience-check")
    public Map<String, Object> resilienceCheck() { return service.checkStudentServiceStatus(); }

    @GetMapping
    public List<MarksRecord> getAll() { return service.findAll(); }

    @GetMapping("/student/{rollNumber}")
    public List<MarksRecord> getByRoll(@PathVariable String rollNumber) { return service.findByRoll(rollNumber); }

    @PostMapping
    public ResponseEntity<MarksRecord> create(@Valid @RequestBody MarksRecord m) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(m));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
