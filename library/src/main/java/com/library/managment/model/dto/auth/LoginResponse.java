package com.library.managment.model.dto.auth;

public record LoginResponse(
        String username,
        String token
) {
}
