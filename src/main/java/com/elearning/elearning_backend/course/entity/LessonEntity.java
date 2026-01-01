package com.elearning.elearning_backend.course.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "lessons")
public class LessonEntity {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "section_id", nullable = false)
    private UUID sectionId;

    @Column(nullable = false)
    private String title;

    @Column(name = "content_type")
    private String contentType;

    @Column(name = "duration_seconds")
    private Integer durationSeconds;

    public UUID getId() { return id; }

    public UUID getSectionId() { return sectionId; }
    public void setSectionId(UUID sectionId) { this.sectionId = sectionId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContentType() { return contentType; }
    public void setContentType(String contentType) { this.contentType = contentType; }

    public Integer getDurationSeconds() { return durationSeconds; }
    public void setDurationSeconds(Integer durationSeconds) {
        this.durationSeconds = durationSeconds;
    }
}
