package com.routepulse.busservice.controller;

import com.routepulse.busservice.model.Bus;
import com.routepulse.busservice.model.Operator;
import com.routepulse.busservice.service.BusFleetService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@Tag(name = "Bus & Operator Management", description = "CRUD operations for Operators and Buses")
public class BusController {
    private final BusFleetService service;

    public BusController(BusFleetService service) { this.service = service; }

    @GetMapping("/api/buses/health")
    public Map<String, String> health() { return Map.of("service", "bus-service", "status", "UP"); }

    @GetMapping("/api/operators")
    public List<Operator> getOperators() { return service.getOperators(); }

    @PostMapping("/api/operators")
    public ResponseEntity<Operator> createOperator(@Valid @RequestBody Operator op) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createOperator(op));
    }

    @PutMapping("/api/operators/{id}")
    public Operator updateOperator(@PathVariable Long id, @Valid @RequestBody Operator op) {
        return service.updateOperator(id, op);
    }

    @DeleteMapping("/api/operators/{id}")
    public ResponseEntity<Void> deleteOperator(@PathVariable Long id) {
        service.deleteOperator(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/api/buses")
    public List<Bus> getBuses() { return service.getBuses(); }

    @GetMapping("/api/buses/{id}")
    public Bus getBus(@PathVariable Long id) { return service.getBus(id); }

    @PostMapping("/api/buses")
    public ResponseEntity<Bus> createBus(@Valid @RequestBody Bus bus) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createBus(bus));
    }

    @PutMapping("/api/buses/{id}")
    public Bus updateBus(@PathVariable Long id, @Valid @RequestBody Bus bus) {
        return service.updateBus(id, bus);
    }

    @DeleteMapping("/api/buses/{id}")
    public ResponseEntity<Void> deleteBus(@PathVariable Long id) {
        service.deleteBus(id);
        return ResponseEntity.noContent().build();
    }
}
