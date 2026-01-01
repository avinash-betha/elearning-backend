package com.elearning.elearning_backend.instructor.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public class InstructorApplicationResponse {

    private UUID userId;
    private String status;
    private LocalDateTime appliedAt;

    public InstructorApplicationResponse(UUID userId, String status, LocalDateTime appliedAt) {
        this.userId = userId;
        this.status = status;
        this.appliedAt = appliedAt;
    }

    public UUID getUserId() { return userId; }
    public String getStatus() { return status; }
    public LocalDateTime getAppliedAt() { return appliedAt; }
}
