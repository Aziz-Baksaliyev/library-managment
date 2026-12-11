package com.library.managment.model.dto.auth;

public record AuthResponse(
        String message,
        String token,
        String name) {}
