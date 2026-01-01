package com.elearning.elearning_backend.instructor.controller;

import com.elearning.elearning_backend.instructor.dto.InstructorApplicationResponse;
import com.elearning.elearning_backend.instructor.service.InstructorApplicationService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/instructor-applications")
public class InstructorApplicationController {

    private final InstructorApplicationService service;

    public InstructorApplicationController(InstructorApplicationService service) {
        this.service = service;
    }

    @PreAuthorize("hasRole('STUDENT')")
    @PostMapping
    public InstructorApplicationResponse apply(Authentication auth) {
        UUID userId = UUID.fromString(auth.getName());
        return service.apply(userId);
    }

    @PreAuthorize("hasRole('STUDENT')")
    @GetMapping("/me")
    public InstructorApplicationResponse myApplication(Authentication auth) {
        UUID userId = UUID.fromString(auth.getName());
        return service.getMyApplication(userId);
    }
}
