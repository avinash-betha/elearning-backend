package com.elearning.elearning_backend.admin.controller;

import com.elearning.elearning_backend.instructor.dto.InstructorApplicationResponse;
import com.elearning.elearning_backend.instructor.service.InstructorApplicationService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/admin/instructor-applications")
public class AdminInstructorApplicationController {

    private final InstructorApplicationService service;

    public AdminInstructorApplicationController(InstructorApplicationService service) {
        this.service = service;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<InstructorApplicationResponse> pending() {
        return service.getPendingApplications();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{userId}/approve")
    public void approve(@PathVariable UUID userId) {
        service.approve(userId);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{userId}/reject")
    public void reject(@PathVariable UUID userId) {
        service.reject(userId);
    }
}
