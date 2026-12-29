package com.routepulse.authservice.config;

import com.routepulse.authservice.model.Role;
import com.routepulse.authservice.model.User;
import com.routepulse.authservice.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner seedUsers(UserRepository repo, PasswordEncoder encoder) {
        return args -> {
            seedIfMissing(repo, encoder, "RoutePulse Admin", "admin@routepulse.in", "9876543210", "admin123", Role.ADMIN);
            seedIfMissing(repo, encoder, "Orange Travels Operator", "operator@routepulse.in", "9876500001", "operator123", Role.OPERATOR);
            seedIfMissing(repo, encoder, "Lokesh Babu", "lokesh@klu.in", "9123456789", "pass123", Role.PASSENGER);
        };
    }

    private void seedIfMissing(UserRepository repo, PasswordEncoder encoder, String name, String email, String phone, String raw, Role role) {
        if (!repo.existsByEmail(email)) {
            User u = new User();
            u.setFullName(name);
            u.setEmail(email);
            u.setPhone(phone);
            u.setPassword(encoder.encode(raw));
            u.setRole(role);
            repo.save(u);
        }
    }
}
