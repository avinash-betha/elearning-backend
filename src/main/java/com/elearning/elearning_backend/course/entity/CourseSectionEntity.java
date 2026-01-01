package com.elearning.elearning_backend.course.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "course_sections")
public class CourseSectionEntity {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "course_id", nullable = false)
    private UUID courseId;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private Integer position;

    public UUID getId() { return id; }

    public UUID getCourseId() { return courseId; }
    public void setCourseId(UUID courseId) { this.courseId = courseId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Integer getPosition() { return position; }
    public void setPosition(Integer position) { this.position = position; }
}
