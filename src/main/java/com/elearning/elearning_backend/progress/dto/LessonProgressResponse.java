package com.elearning.elearning_backend.progress.dto;

import java.util.UUID;

public class LessonProgressResponse {

    private UUID lessonId;
    private Integer watchedSeconds;
    private Boolean completed;

    public LessonProgressResponse(
            UUID lessonId,
            Integer watchedSeconds,
            Boolean completed
    ) {
        this.lessonId = lessonId;
        this.watchedSeconds = watchedSeconds;
        this.completed = completed;
    }

    public UUID getLessonId() { return lessonId; }
    public Integer getWatchedSeconds() { return watchedSeconds; }
    public Boolean getCompleted() { return completed; }
}
