package com.routepulse.authservice.service;

import com.routepulse.authservice.dto.AuthResponse;
import com.routepulse.authservice.dto.LoginRequest;
import com.routepulse.authservice.dto.RegisterRequest;
import com.routepulse.authservice.entity.User;
import com.routepulse.authservice.exception.ResourceNotFoundException;
import com.routepulse.authservice.repository.UserRepository;
import com.routepulse.authservice.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public AuthResponse register(RegisterRequest req) {
        if (userRepository.existsByEmail(req.email().toLowerCase())) {
            throw new IllegalArgumentException("Email already registered: " + req.email());
        }
        User user = new User();
        user.setFullName(req.fullName().trim());
        user.setEmail(req.email().toLowerCase().trim());
        user.setPasswordHash(passwordEncoder.encode(req.password()));
        user.setPhone(req.phone());
        user.setRole("PASSENGER");
        User saved = userRepository.save(user);

        String token = jwtService.generateToken(saved.getId(), saved.getEmail(), saved.getRole());
        return new AuthResponse(token, "Bearer", saved.getId(), saved.getFullName(),
                saved.getEmail(), saved.getRole(), saved.getPrimeActive(), saved.getWalletBalance());
    }

    public AuthResponse login(LoginRequest req) {
        User user = userRepository.findByEmail(req.email().toLowerCase().trim())
                .orElseThrow(() -> new ResourceNotFoundException("Invalid email or password"));
        if (!passwordEncoder.matches(req.password(), user.getPasswordHash())) {
            throw new IllegalArgumentException("Invalid email or password");
        }
        String token = jwtService.generateToken(user.getId(), user.getEmail(), user.getRole());
        return new AuthResponse(token, "Bearer", user.getId(), user.getFullName(),
                user.getEmail(), user.getRole(), user.getPrimeActive(), user.getWalletBalance());
    }

    public User getProfileByToken(String bearerHeader) {
        if (bearerHeader == null || !bearerHeader.startsWith("Bearer ")) {
            throw new IllegalArgumentException("Missing Bearer token");
        }
        String token = bearerHeader.substring(7);
        if (!jwtService.isValid(token)) {
            throw new IllegalArgumentException("Invalid or expired JWT token");
        }
        String email = jwtService.extractEmail(token);
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
}
