package com.elearning.elearning_backend.course.dto;

import java.util.UUID;

public class LessonResponse {

    private UUID id;
    private String title;
    private String contentType;
    private Integer durationSeconds;

    public LessonResponse(
            UUID id,
            String title,
            String contentType,
            Integer durationSeconds
    ) {
        this.id = id;
        this.title = title;
        this.contentType = contentType;
        this.durationSeconds = durationSeconds;
    }

    public UUID getId() { return id; }
    public String getTitle() { return title; }
    public String getContentType() { return contentType; }
    public Integer getDurationSeconds() { return durationSeconds; }
}
