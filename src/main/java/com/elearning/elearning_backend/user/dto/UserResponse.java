package com.elearning.elearning_backend.user.dto;

import java.util.UUID;

public class UserResponse {

    private UUID id;
    private String fullName;
    private String email;
    private String role;

    public UserResponse(UUID id, String fullName, String email, String role) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.role = role;
    }

    public UUID getId() { return id; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
}
