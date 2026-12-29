package com.routepulse.authservice;

import com.routepulse.authservice.dto.LoginRequest;
import com.routepulse.authservice.dto.RegisterRequest;
import com.routepulse.authservice.model.Role;
import com.routepulse.authservice.model.User;
import com.routepulse.authservice.repository.UserRepository;
import com.routepulse.authservice.security.JwtService;
import com.routepulse.authservice.service.AuthService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock UserRepository userRepository;
    @Mock PasswordEncoder passwordEncoder;
    @Mock JwtService jwtService;
    @InjectMocks AuthService authService;

    @Test
    void registerSuccess() {
        RegisterRequest req = new RegisterRequest();
        req.setFullName("Test User");
        req.setEmail("test@routepulse.in");
        req.setPassword("secret123");
        req.setRole(Role.PASSENGER);

        when(userRepository.existsByEmail("test@routepulse.in")).thenReturn(false);
        when(passwordEncoder.encode("secret123")).thenReturn("hashed");
        when(userRepository.save(any(User.class))).thenAnswer(inv -> {
            User u = inv.getArgument(0);
            u.setId(1L);
            return u;
        });
        when(jwtService.generateToken("test@routepulse.in", "PASSENGER", 1L)).thenReturn("mock-jwt");

        var res = authService.register(req);
        assertEquals("mock-jwt", res.getToken());
        assertEquals(Role.PASSENGER, res.getRole());
    }

    @Test
    void loginRejectsWrongPassword() {
        User u = new User();
        u.setId(1L);
        u.setEmail("user@routepulse.in");
        u.setPassword("hashed");
        u.setRole(Role.PASSENGER);

        LoginRequest req = new LoginRequest();
        req.setEmail("user@routepulse.in");
        req.setPassword("wrong");

        when(userRepository.findByEmail("user@routepulse.in")).thenReturn(Optional.of(u));
        when(passwordEncoder.matches("wrong", "hashed")).thenReturn(false);

        assertThrows(IllegalArgumentException.class, () -> authService.login(req));
    }
}
