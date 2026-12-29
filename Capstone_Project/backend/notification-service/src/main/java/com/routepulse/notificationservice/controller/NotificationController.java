package com.routepulse.notificationservice.controller;

import com.routepulse.notificationservice.entity.NotificationLog;
import com.routepulse.notificationservice.repository.NotificationRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationRepository repository;

    public NotificationController(NotificationRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("service", "notification-service", "status", "UP");
    }

    @GetMapping
    public List<NotificationLog> getAll() {
        return repository.findAll();
    }

    @GetMapping("/user/{userId}")
    public List<NotificationLog> getByUser(@PathVariable Long userId) {
        return repository.findByUserIdOrderBySentAtDesc(userId);
    }

    @PostMapping("/send")
    public ResponseEntity<NotificationLog> send(@RequestBody NotificationLog req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(req));
    }
}
