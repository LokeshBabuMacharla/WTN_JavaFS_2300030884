package com.routepulse.notificationservice.controller;

import com.routepulse.notificationservice.model.NotificationLog;
import com.routepulse.notificationservice.repository.NotificationRepository;
import com.routepulse.notificationservice.service.EmailNotificationService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notifications")
@Tag(name = "Notification Service", description = "Kafka event consumer, SMTP email & notification audit logs API")
public class NotificationController {
    private final NotificationRepository repo;
    private final EmailNotificationService emailService;

    public NotificationController(NotificationRepository repo, EmailNotificationService emailService) {
        this.repo = repo;
        this.emailService = emailService;
    }

    @GetMapping("/health")
    public Map<String, String> health() { return Map.of("service", "notification-service", "status", "UP"); }

    @GetMapping
    public List<NotificationLog> getAll() { return repo.findAll(); }

    @PostMapping("/send")
    public ResponseEntity<NotificationLog> send(@RequestBody NotificationLog log) {
        NotificationLog saved = emailService.recordAndSend(
                log.getChannel() == null ? "EMAIL" : log.getChannel(),
                log.getTopic() == null ? "manual" : log.getTopic(),
                log.getRecipient(),
                "RoutePulse Alert",
                log.getMessage()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}
