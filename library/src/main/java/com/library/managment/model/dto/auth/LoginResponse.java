package com.library.managment.model.dto.auth;

public record LoginResponse(
        String token,
        String tokenType,
        String refreshToken
) {
}
