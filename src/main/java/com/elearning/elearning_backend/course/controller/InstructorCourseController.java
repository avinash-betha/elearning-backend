package com.elearning.elearning_backend.course.controller;

import com.elearning.elearning_backend.course.dto.CourseResponse;
import com.elearning.elearning_backend.course.dto.CreateCourseRequest;
import com.elearning.elearning_backend.course.service.CourseService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/instructor/courses")
public class InstructorCourseController {

    private final CourseService service;

    public InstructorCourseController(CourseService service) {
        this.service = service;
    }

    @PreAuthorize("hasRole('INSTRUCTOR')")
    @PostMapping
    public CourseResponse create(Authentication auth,
                                 @RequestBody CreateCourseRequest req) {
        UUID instructorId = UUID.fromString(auth.getName());
        return service.create(instructorId, req);
    }

    @PreAuthorize("hasRole('INSTRUCTOR')")
    @PutMapping("/{id}")
    public CourseResponse update(@PathVariable UUID id,
                                 @RequestBody CreateCourseRequest req) {
        return service.update(id, req);
    }

    @PreAuthorize("hasRole('INSTRUCTOR')")
    @DeleteMapping("/{id}")
    public void archive(@PathVariable UUID id) {
        service.archive(id);
    }

    @PreAuthorize("hasRole('INSTRUCTOR')")
    @PostMapping("/{id}/submit")
    public void submit(@PathVariable UUID id) {
        service.submit(id);
    }
}
