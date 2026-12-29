package com.routepulse.routeservice.controller;

import com.routepulse.routeservice.entity.Route;
import com.routepulse.routeservice.entity.Schedule;
import com.routepulse.routeservice.exception.ResourceNotFoundException;
import com.routepulse.routeservice.repository.RouteRepository;
import com.routepulse.routeservice.repository.ScheduleRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class RouteController {

    private final RouteRepository routeRepository;
    private final ScheduleRepository scheduleRepository;

    public RouteController(RouteRepository routeRepository, ScheduleRepository scheduleRepository) {
        this.routeRepository = routeRepository;
        this.scheduleRepository = scheduleRepository;
    }

    @GetMapping("/routes/health")
    public Map<String, String> health() {
        return Map.of("service", "route-service", "status", "UP");
    }

    @GetMapping("/routes")
    public List<Route> listRoutes() {
        return routeRepository.findAll();
    }

    @GetMapping("/routes/search")
    public Map<String, Object> search(
            @RequestParam String from,
            @RequestParam String to,
            @RequestParam(required = false) String date) {
        List<Route> routes = routeRepository.findBySourceCityIgnoreCaseAndDestinationCityIgnoreCase(from.trim(), to.trim());
        List<Schedule> schedules = routes.isEmpty()
                ? Collections.emptyList()
                : scheduleRepository.findByRouteIdIn(routes.stream().map(Route::getId).toList());
        return Map.of(
                "from", from,
                "to", to,
                "date", date == null ? "any" : date,
                "count", schedules.size(),
                "schedules", schedules
        );
    }

    @PostMapping("/routes")
    public ResponseEntity<Route> createRoute(@RequestBody Route route) {
        return ResponseEntity.status(HttpStatus.CREATED).body(routeRepository.save(route));
    }

    @GetMapping("/schedules")
    public List<Schedule> listSchedules() {
        return scheduleRepository.findAll();
    }

    @GetMapping("/schedules/{id}")
    public Schedule getSchedule(@PathVariable Long id) {
        return scheduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Schedule not found: " + id));
    }
}
