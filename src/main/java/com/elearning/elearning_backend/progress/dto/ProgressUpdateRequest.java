package com.elearning.elearning_backend.progress.dto;

public class ProgressUpdateRequest {

    private Integer watchedSeconds;
    private Boolean completed;

    public Integer getWatchedSeconds() { return watchedSeconds; }
    public void setWatchedSeconds(Integer watchedSeconds) {
        this.watchedSeconds = watchedSeconds;
    }

    public Boolean getCompleted() { return completed; }
    public void setCompleted(Boolean completed) { this.completed = completed; }
}
