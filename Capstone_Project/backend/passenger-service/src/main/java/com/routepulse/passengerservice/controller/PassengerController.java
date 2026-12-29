package com.routepulse.passengerservice.controller;

import com.routepulse.passengerservice.entity.Passenger;
import com.routepulse.passengerservice.exception.ResourceNotFoundException;
import com.routepulse.passengerservice.repository.PassengerRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/passengers")
public class PassengerController {

    private final PassengerRepository repository;

    public PassengerController(PassengerRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("service", "passenger-service", "status", "UP");
    }

    @GetMapping
    public List<Map<String, Object>> getAllPassengers() {
        return repository.findAll().stream().map(this::toSafeMap).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable Long id) {
        Passenger p = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Passenger not found: " + id));
        return ResponseEntity.ok(toSafeMap(p));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateProfile(
            @PathVariable Long id,
            @RequestBody Map<String, String> updates) {
        Passenger p = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Passenger not found: " + id));
        if (updates.containsKey("fullName")) p.setFullName(updates.get("fullName"));
        if (updates.containsKey("phone")) p.setPhone(updates.get("phone"));
        return ResponseEntity.ok(toSafeMap(repository.save(p)));
    }

    @PatchMapping("/{id}/prime")
    public ResponseEntity<Map<String, Object>> togglePrime(@PathVariable Long id) {
        Passenger p = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Passenger not found: " + id));
        p.setPrimeActive(!Boolean.TRUE.equals(p.getPrimeActive()));
        return ResponseEntity.ok(toSafeMap(repository.save(p)));
    }

    @PostMapping("/{id}/wallet/topup")
    public ResponseEntity<Map<String, Object>> topUpWallet(
            @PathVariable Long id,
            @RequestBody Map<String, BigDecimal> body) {
        BigDecimal amount = body.getOrDefault("amount", BigDecimal.ZERO);
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Top-up amount must be greater than zero");
        }
        Passenger p = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Passenger not found: " + id));
        p.setWalletBalance(p.getWalletBalance().add(amount));
        return ResponseEntity.ok(toSafeMap(repository.save(p)));
    }

    private Map<String, Object> toSafeMap(Passenger p) {
        return Map.of(
                "id", p.getId(),
                "fullName", p.getFullName(),
                "email", p.getEmail(),
                "phone", p.getPhone() == null ? "" : p.getPhone(),
                "role", p.getRole(),
                "primeActive", Boolean.TRUE.equals(p.getPrimeActive()),
                "walletBalance", p.getWalletBalance()
        );
    }
}
