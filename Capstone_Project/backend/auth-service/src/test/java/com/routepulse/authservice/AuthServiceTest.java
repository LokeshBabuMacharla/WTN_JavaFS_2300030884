package com.routepulse.authservice;

import com.routepulse.authservice.dto.AuthResponse;
import com.routepulse.authservice.dto.LoginRequest;
import com.routepulse.authservice.dto.RegisterRequest;
import com.routepulse.authservice.entity.User;
import com.routepulse.authservice.repository.UserRepository;
import com.routepulse.authservice.security.JwtService;
import com.routepulse.authservice.service.AuthService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class AuthServiceTest {

    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;
    private JwtService jwtService;
    private AuthService authService;

    @BeforeEach
    void setup() {
        userRepository = Mockito.mock(UserRepository.class);
        passwordEncoder = new BCryptPasswordEncoder();
        jwtService = new JwtService("RoutePulseSecretKeyForJWTTokenSigning2026KLUniversityWTN2300030884", 3600000);
        authService = new AuthService(userRepository, passwordEncoder, jwtService);
    }

    @Test
    void registerShouldCreateUserAndReturnJwt() {
        RegisterRequest req = new RegisterRequest("Lokesh Babu", "lokesh@kluniversity.in", "Pass@1234", "9876543210");
        when(userRepository.existsByEmail("lokesh@kluniversity.in")).thenReturn(false);
        when(userRepository.save(any(User.class))).thenAnswer(inv -> {
            User u = inv.getArgument(0);
            u.setId(1L);
            return u;
        });

        AuthResponse res = authService.register(req);
        assertNotNull(res.token());
        assertEquals("Bearer", res.tokenType());
        assertEquals("lokesh@kluniversity.in", res.email());
        assertTrue(jwtService.isValid(res.token()));
    }

    @Test
    void loginShouldSucceedWithValidPassword() {
        User u = new User();
        u.setId(1L);
        u.setFullName("Lokesh Babu");
        u.setEmail("lokesh@kluniversity.in");
        u.setPasswordHash(passwordEncoder.encode("Pass@1234"));
        u.setRole("PASSENGER");

        when(userRepository.findByEmail("lokesh@kluniversity.in")).thenReturn(Optional.of(u));
        AuthResponse res = authService.login(new LoginRequest("lokesh@kluniversity.in", "Pass@1234"));
        assertNotNull(res.token());
        assertEquals(1L, res.userId());
    }
}
