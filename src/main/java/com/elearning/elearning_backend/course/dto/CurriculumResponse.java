package com.elearning.elearning_backend.course.dto;

import java.util.List;
import java.util.UUID;

public class CurriculumResponse {

    private UUID sectionId;
    private String title;
    private Integer position;
    private List<LessonResponse> lessons;

    public CurriculumResponse(
            UUID sectionId,
            String title,
            Integer position,
            List<LessonResponse> lessons
    ) {
        this.sectionId = sectionId;
        this.title = title;
        this.position = position;
        this.lessons = lessons;
    }

    public UUID getSectionId() { return sectionId; }
    public String getTitle() { return title; }
    public Integer getPosition() { return position; }
    public List<LessonResponse> getLessons() { return lessons; }
}
