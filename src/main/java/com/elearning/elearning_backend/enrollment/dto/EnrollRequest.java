package com.elearning.elearning_backend.enrollment.dto;

import java.util.UUID;

public class EnrollRequest {

    private UUID courseId;

    public UUID getCourseId() { return courseId; }
    public void setCourseId(UUID courseId) { this.courseId = courseId; }
}
