package com.routepulse.passengerservice.controller;

import com.routepulse.passengerservice.model.Passenger;
import com.routepulse.passengerservice.service.PassengerService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/passengers")
@Tag(name = "Passenger Service", description = "Passenger profile CRUD operations")
public class PassengerController {
    private final PassengerService service;

    public PassengerController(PassengerService service) { this.service = service; }

    @GetMapping("/health")
    public Map<String, String> health() { return Map.of("service", "passenger-service", "status", "UP"); }

    @GetMapping
    public List<Passenger> getAll() { return service.findAll(); }

    @GetMapping("/{id}")
    public Passenger getById(@PathVariable Long id) { return service.findById(id); }

    @GetMapping("/by-email/{email}")
    public Passenger getByEmail(@PathVariable String email) { return service.findByEmail(email); }

    @PostMapping
    public ResponseEntity<Passenger> create(@Valid @RequestBody Passenger p) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(p));
    }

    @PutMapping("/{id}")
    public Passenger update(@PathVariable Long id, @Valid @RequestBody Passenger p) {
        return service.update(id, p);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
