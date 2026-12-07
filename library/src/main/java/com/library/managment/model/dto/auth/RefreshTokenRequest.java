package com.library.managment.model.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RefreshTokenRequest(
        @Schema(description = "Refresh Token")
        @NotBlank
        @Size(max = 128)
        String refreshToken
) {
}
