package com.elearning.elearning_backend.auth.controller;

import com.elearning.elearning_backend.auth.dto.AuthResponse;
import com.elearning.elearning_backend.auth.dto.LoginRequest;
import com.elearning.elearning_backend.auth.dto.SignupRequest;
import com.elearning.elearning_backend.auth.dto.TokenResponse;
import com.elearning.elearning_backend.auth.service.AuthService;
import com.elearning.elearning_backend.common.response.ApiResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/signup")
    public ApiResponse<AuthResponse> signup(
            @RequestBody SignupRequest request
    ) {
        AuthResponse data = service.signup(request);
        return new ApiResponse<>(true, "User registered successfully", data);
    }

    @PostMapping("/login")
    public ApiResponse<TokenResponse> login(
            @RequestBody LoginRequest request
    ) {
        TokenResponse token = service.login(request);
        return new ApiResponse<>(true, "Login successful", token);
    }
}
