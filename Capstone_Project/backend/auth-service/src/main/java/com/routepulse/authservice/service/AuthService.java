package com.routepulse.authservice.service;

import com.routepulse.authservice.dto.AuthResponse;
import com.routepulse.authservice.dto.LoginRequest;
import com.routepulse.authservice.dto.RegisterRequest;
import com.routepulse.authservice.exception.ResourceNotFoundException;
import com.routepulse.authservice.model.Role;
import com.routepulse.authservice.model.User;
import com.routepulse.authservice.repository.UserRepository;
import com.routepulse.authservice.security.JwtService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthService.class);
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public AuthResponse register(RegisterRequest req) {
        String email = req.getEmail().trim().toLowerCase();
        if (userRepository.existsByEmail(email)) {
            throw new IllegalStateException("Email is already registered: " + email);
        }
        User user = new User();
        user.setFullName(req.getFullName().trim());
        user.setEmail(email);
        user.setPhone(req.getPhone());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole(req.getRole() != null ? req.getRole() : Role.PASSENGER);
        User saved = userRepository.save(user);
        String token = jwtService.generateToken(saved.getEmail(), saved.getRole().name(), saved.getId());
        log.info("Registered user {} with role {}", saved.getEmail(), saved.getRole());
        return new AuthResponse(token, saved.getId(), saved.getFullName(), saved.getEmail(), saved.getPhone(), saved.getRole());
    }

    public AuthResponse login(LoginRequest req) {
        String email = req.getEmail().trim().toLowerCase();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Invalid email or password"));
        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid email or password");
        }
        String token = jwtService.generateToken(user.getEmail(), user.getRole().name(), user.getId());
        log.info("User logged in: {}", user.getEmail());
        return new AuthResponse(token, user.getId(), user.getFullName(), user.getEmail(), user.getPhone(), user.getRole());
    }

    public Map<String, Object> validateToken(String token) {
        boolean valid = jwtService.isValid(token);
        if (!valid) {
            return Map.of("valid", false);
        }
        return Map.of(
                "valid", true,
                "email", jwtService.extractEmail(token),
                "role", jwtService.extractRole(token)
        );
    }

    public User getByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + email));
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
