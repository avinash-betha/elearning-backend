package com.elearning.elearning_backend.auth.service;

import com.elearning.elearning_backend.auth.dto.AuthResponse;
import com.elearning.elearning_backend.auth.dto.LoginRequest;
import com.elearning.elearning_backend.auth.dto.SignupRequest;
import com.elearning.elearning_backend.auth.dto.TokenResponse;
import com.elearning.elearning_backend.user.repository.UserRepository;
import com.elearning.elearning_backend.config.jwt.JwtUtil;
import com.elearning.elearning_backend.user.entity.UserEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public AuthResponse signup(SignupRequest request) {

        userRepository.findByEmail(request.getEmail())
                .ifPresent(u -> {
                    throw new RuntimeException("Email already registered");
                });

        UserEntity user = new UserEntity();
        user.setFullName(request.getName());               // ✅ FIXED
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(
                request.getPassword()));                  // ✅ FIXED
        user.setRole(
                request.getRequestedRole() == null
                        ? "STUDENT"
                        : request.getRequestedRole().toUpperCase()
        );
        user.setCreatedAt(LocalDateTime.now());

        UserEntity savedUser = userRepository.save(user);

        return new AuthResponse(
                savedUser.getId(),
                savedUser.getFullName(),                   // ✅ FIXED
                savedUser.getEmail(),
                savedUser.getRole()
        );
    }

    public TokenResponse login(LoginRequest request) {

        UserEntity user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()                         // ✅ FIXED
        )) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(
                user.getId().toString(),
                user.getRole()
        );

        return new TokenResponse(token);
    }
}
