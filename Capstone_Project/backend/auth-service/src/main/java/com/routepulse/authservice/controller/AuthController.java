package com.routepulse.authservice.controller;

import com.routepulse.authservice.dto.AuthResponse;
import com.routepulse.authservice.dto.LoginRequest;
import com.routepulse.authservice.dto.RegisterRequest;
import com.routepulse.authservice.entity.User;
import com.routepulse.authservice.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("service", "auth-service", "status", "UP");
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @GetMapping("/me")
    public ResponseEntity<Map<String, Object>> me(@RequestHeader("Authorization") String authHeader) {
        User u = authService.getProfileByToken(authHeader);
        return ResponseEntity.ok(Map.of(
                "userId", u.getId(),
                "fullName", u.getFullName(),
                "email", u.getEmail(),
                "role", u.getRole(),
                "primeActive", u.getPrimeActive(),
                "walletBalance", u.getWalletBalance()
        ));
    }
}
