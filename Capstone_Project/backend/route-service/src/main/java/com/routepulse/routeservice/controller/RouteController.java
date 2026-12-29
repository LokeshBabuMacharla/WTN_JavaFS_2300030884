package com.routepulse.routeservice.controller;

import com.routepulse.routeservice.model.RouteEntity;
import com.routepulse.routeservice.model.Schedule;
import com.routepulse.routeservice.service.RouteScheduleService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@Tag(name = "Route & Schedule Management", description = "Routes CRUD, Schedules CRUD, and Bus Search")
public class RouteController {
    private final RouteScheduleService service;

    public RouteController(RouteScheduleService service) { this.service = service; }

    @GetMapping("/api/routes/health")
    public Map<String, String> health() { return Map.of("service", "route-service", "status", "UP"); }

    @GetMapping("/api/routes")
    public List<RouteEntity> getRoutes() { return service.getRoutes(); }

    @PostMapping("/api/routes")
    public ResponseEntity<RouteEntity> createRoute(@Valid @RequestBody RouteEntity r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createRoute(r));
    }

    @DeleteMapping("/api/routes/{id}")
    public ResponseEntity<Void> deleteRoute(@PathVariable Long id) {
        service.deleteRoute(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/api/schedules")
    public List<Schedule> getSchedules() { return service.getSchedules(); }

    @GetMapping("/api/schedules/search")
    public List<Schedule> search(@RequestParam String source, @RequestParam String destination) {
        return service.search(source, destination);
    }

    @PostMapping("/api/schedules")
    public ResponseEntity<Schedule> createSchedule(@Valid @RequestBody Schedule s) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createSchedule(s));
    }

    @PutMapping("/api/schedules/{id}")
    public Schedule updateSchedule(@PathVariable Long id, @Valid @RequestBody Schedule s) {
        return service.updateSchedule(id, s);
    }

    @DeleteMapping("/api/schedules/{id}")
    public ResponseEntity<Void> deleteSchedule(@PathVariable Long id) {
        service.deleteSchedule(id);
        return ResponseEntity.noContent().build();
    }
}
