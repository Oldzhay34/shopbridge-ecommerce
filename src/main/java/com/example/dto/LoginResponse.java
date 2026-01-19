package com.example.dto;

public record LoginResponse(
        Long id,
        String username,
        String email,
        String role
) {}