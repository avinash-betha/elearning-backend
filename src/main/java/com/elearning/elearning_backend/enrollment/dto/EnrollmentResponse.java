package com.elearning.elearning_backend.enrollment.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public class EnrollmentResponse {

    private UUID courseId;
    private LocalDateTime enrolledAt;

    public EnrollmentResponse(UUID courseId, LocalDateTime enrolledAt) {
        this.courseId = courseId;
        this.enrolledAt = enrolledAt;
    }

    public UUID getCourseId() { return courseId; }
    public LocalDateTime getEnrolledAt() { return enrolledAt; }
}
