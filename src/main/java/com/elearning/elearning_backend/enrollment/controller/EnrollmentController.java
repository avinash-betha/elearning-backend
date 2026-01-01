package com.elearning.elearning_backend.enrollment.controller;

import com.elearning.elearning_backend.enrollment.dto.EnrollRequest;
import com.elearning.elearning_backend.enrollment.dto.EnrollmentResponse;
import com.elearning.elearning_backend.enrollment.service.EnrollmentService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/enrollments")
public class EnrollmentController {

    private final EnrollmentService service;

    public EnrollmentController(EnrollmentService service) {
        this.service = service;
    }

    @PreAuthorize("hasRole('STUDENT')")
    @PostMapping
    public void enroll(
            Authentication auth,
            @RequestBody EnrollRequest req
    ) {
        UUID userId = UUID.fromString(auth.getName());
        service.enroll(userId, req);
    }

    @PreAuthorize("hasRole('STUDENT')")
    @GetMapping("/me")
    public List<EnrollmentResponse> myEnrollments(Authentication auth) {
        UUID userId = UUID.fromString(auth.getName());
        return service.myEnrollments(userId);
    }

    @PreAuthorize("hasAnyRole('INSTRUCTOR','ADMIN')")
    @GetMapping("/{courseId}")
    public List<EnrollmentResponse> courseEnrollments(
            @PathVariable UUID courseId
    ) {
        return service.courseEnrollments(courseId);
    }
}
