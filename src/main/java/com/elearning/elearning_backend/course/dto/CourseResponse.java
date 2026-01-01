package com.elearning.elearning_backend.course.dto;

import java.util.UUID;

public class CourseResponse {

    private UUID id;
    private String title;
    private String description;
    private String status;

    public CourseResponse(UUID id, String title, String description, String status) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
    }

    public UUID getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }
}
