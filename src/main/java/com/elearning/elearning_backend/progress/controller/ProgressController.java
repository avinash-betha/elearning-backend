package com.elearning.elearning_backend.progress.controller;

import com.elearning.elearning_backend.progress.dto.LessonProgressResponse;
import com.elearning.elearning_backend.progress.dto.ProgressUpdateRequest;
import com.elearning.elearning_backend.progress.service.ProgressService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/progress")
public class ProgressController {

    private final ProgressService service;

    public ProgressController(ProgressService service) {
        this.service = service;
    }

    @PreAuthorize("hasRole('STUDENT')")
    @GetMapping("/{courseId}")
    public List<LessonProgressResponse> progress(
            Authentication auth,
            @PathVariable UUID courseId
    ) {
        UUID userId = UUID.fromString(auth.getName());
        return service.progress(userId);
    }

    @PreAuthorize("hasRole('STUDENT')")
    @PutMapping("/{courseId}/lessons/{lessonId}")
    public void update(
            Authentication auth,
            @PathVariable UUID lessonId,
            @RequestBody ProgressUpdateRequest req
    ) {
        UUID userId = UUID.fromString(auth.getName());
        service.update(userId, lessonId, req);
    }
}
