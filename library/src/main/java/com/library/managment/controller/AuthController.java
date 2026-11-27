package com.library.managment.controller;

import com.library.managment.model.dto.auth.AuthResponse;
import com.library.managment.model.dto.auth.LoginRequest;
import com.library.managment.model.dto.auth.LoginResponse;
import com.library.managment.model.dto.auth.RegisterRequest;
import com.library.managment.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    @GetMapping("/csrf")
    public Map<String, String> csrf(CsrfToken token) {
        return Map.of(
                "headerName", token.getHeaderName(),
                "token", token.getToken()
        );
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        AuthResponse response = authService.register(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {

        return authService.login(request);

    }
}
//    @GetMapping("/me")
//    public AuthResponse me(Authentication auth) {
//        String role = auth.getAuthorities()
//                .iterator()
//                .next()
//                .getAuthority()
//                .replaceFirst("^ROLE_", "");
//
//        return new AuthResponse(
//                "Authenticated user",
//                auth.getName(),
//                role
//        );
//    }