package com.routepulse.authservice.dto;

import java.math.BigDecimal;

public record AuthResponse(
    String token,
    String tokenType,
    Long userId,
    String fullName,
    String email,
    String role,
    Boolean primeActive,
    BigDecimal walletBalance
) {}
