package com.elearning.elearning_backend.auth.dto;

import java.util.UUID;

public class AuthResponse {

    private UUID id;
    private String name;
    private String email;
    private String role;

    public AuthResponse(UUID id, String name, String email, String role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
}
