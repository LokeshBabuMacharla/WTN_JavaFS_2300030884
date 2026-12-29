package com.routepulse.authservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
    @NotBlank(message = "Full name is required") String fullName,
    @NotBlank @Email(message = "Valid email is required") String email,
    @NotBlank @Size(min = 6, message = "Password must be at least 6 characters") String password,
    String phone
) {}
