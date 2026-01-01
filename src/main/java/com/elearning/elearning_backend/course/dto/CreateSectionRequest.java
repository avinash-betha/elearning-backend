package com.elearning.elearning_backend.course.dto;

public class CreateSectionRequest {

    private String title;
    private Integer position;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Integer getPosition() { return position; }
    public void setPosition(Integer position) { this.position = position; }
}
