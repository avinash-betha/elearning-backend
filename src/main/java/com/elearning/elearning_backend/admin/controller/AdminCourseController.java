package com.elearning.elearning_backend.admin.controller;

import com.elearning.elearning_backend.course.dto.CourseResponse;
import com.elearning.elearning_backend.course.service.CourseService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/admin/course-submissions")
public class AdminCourseController {

    private final CourseService service;

    public AdminCourseController(CourseService service) {
        this.service = service;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<CourseResponse> submissions() {
        return service.submissions();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{id}/approve")
    public void approve(@PathVariable UUID id) {
        service.approve(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{id}/reject")
    public void reject(@PathVariable UUID id) {
        service.reject(id);
    }
}
