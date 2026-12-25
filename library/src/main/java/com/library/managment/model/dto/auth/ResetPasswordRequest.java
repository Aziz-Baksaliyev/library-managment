package com.library.managment.model.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ResetPasswordRequest(
        @NotBlank
        @Email
        String email,

        @NotBlank
        @Pattern(regexp = "^[0-9]{6}$")
        String code,

        @NotBlank
        @Size(min = 4, max = 100)
        String newPassword,
        
        @NotBlank
        String configPassword
) {
}
