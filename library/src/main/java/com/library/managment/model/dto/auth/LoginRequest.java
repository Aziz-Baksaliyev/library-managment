package com.library.managment.model.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequest {
    @NotBlank
    @Schema(description = "Username", example = "ramil_2000")
    private String username;
    @NotBlank
    @Schema(description = "Username", example = "ramil_2000")
    private String password;
}
