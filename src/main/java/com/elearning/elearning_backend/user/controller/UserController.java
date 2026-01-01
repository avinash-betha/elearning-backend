package com.elearning.elearning_backend.user.controller;

import com.elearning.elearning_backend.user.dto.UpdateUserRequest;
import com.elearning.elearning_backend.user.dto.UserResponse;
import com.elearning.elearning_backend.user.service.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Logged-in user
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/me")
    public UserResponse getMe(Authentication authentication) {
        UUID userId = UUID.fromString(authentication.getName());
        return userService.getMe(userId);
    }

    @PreAuthorize("isAuthenticated()")
    @PutMapping("/me")
    public UserResponse updateMe(
            Authentication authentication,
            @RequestBody UpdateUserRequest request
    ) {
        UUID userId = UUID.fromString(authentication.getName());
        return userService.updateMe(userId, request);
    }

    // ADMIN ONLY
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public UserResponse getUser(@PathVariable UUID id) {
        return userService.getById(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public UserResponse updateUser(
            @PathVariable UUID id,
            @RequestBody UpdateUserRequest request
    ) {
        return userService.updateById(id, request);
    }
}
