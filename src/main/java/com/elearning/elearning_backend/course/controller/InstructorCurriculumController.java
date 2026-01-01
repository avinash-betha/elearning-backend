package com.elearning.elearning_backend.course.controller;

import com.elearning.elearning_backend.course.dto.CreateLessonRequest;
import com.elearning.elearning_backend.course.dto.CreateSectionRequest;
import com.elearning.elearning_backend.course.service.CurriculumService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/instructor")
public class InstructorCurriculumController {

    private final CurriculumService service;

    public InstructorCurriculumController(CurriculumService service) {
        this.service = service;
    }

    @PreAuthorize("hasRole('INSTRUCTOR')")
    @PostMapping("/courses/{courseId}/sections")
    public void createSection(
            @PathVariable UUID courseId,
            @RequestBody CreateSectionRequest req
    ) {
        service.createSection(courseId, req);
    }

    @PreAuthorize("hasRole('INSTRUCTOR')")
    @PutMapping("/courses/{courseId}/sections/{sectionId}")
    public void updateSection(
            @PathVariable UUID sectionId,
            @RequestBody CreateSectionRequest req
    ) {
        service.updateSection(sectionId, req);
    }

    @PreAuthorize("hasRole('INSTRUCTOR')")
    @DeleteMapping("/courses/{courseId}/sections/{sectionId}")
    public void deleteSection(@PathVariable UUID sectionId) {
        service.deleteSection(sectionId);
    }

    @PreAuthorize("hasRole('INSTRUCTOR')")
    @PostMapping("/courses/{courseId}/sections/{sectionId}/lessons")
    public void createLesson(
            @PathVariable UUID sectionId,
            @RequestBody CreateLessonRequest req
    ) {
        service.createLesson(sectionId, req);
    }

    @PreAuthorize("hasRole('INSTRUCTOR')")
    @PutMapping("/lessons/{lessonId}")
    public void updateLesson(
            @PathVariable UUID lessonId,
            @RequestBody CreateLessonRequest req
    ) {
        service.updateLesson(lessonId, req);
    }

    @PreAuthorize("hasRole('INSTRUCTOR')")
    @DeleteMapping("/lessons/{lessonId}")
    public void deleteLesson(@PathVariable UUID lessonId) {
        service.deleteLesson(lessonId);
    }
}
