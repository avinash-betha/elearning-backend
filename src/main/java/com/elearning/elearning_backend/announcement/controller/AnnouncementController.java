package com.elearning.elearning_backend.announcement.controller;

import com.elearning.elearning_backend.announcement.dto.AnnouncementRequest;
import com.elearning.elearning_backend.announcement.entity.AnnouncementEntity;
import com.elearning.elearning_backend.announcement.service.AnnouncementService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/announcements")
public class AnnouncementController {

    private final AnnouncementService service;

    public AnnouncementController(AnnouncementService service) {
        this.service = service;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public void create(
            Authentication auth,
            @RequestBody AnnouncementRequest req
    ) {
        UUID adminId = UUID.fromString(auth.getName());
        service.create(adminId, req);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping
    public List<AnnouncementEntity> all() {
        return service.all();
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/unread")
    public List<AnnouncementEntity> unread(Authentication auth) {
        UUID userId = UUID.fromString(auth.getName());
        return service.unread(userId);
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/{announcementId}/read")
    public void markRead(
            Authentication auth,
            @PathVariable UUID announcementId
    ) {
        UUID userId = UUID.fromString(auth.getName());
        service.markRead(announcementId, userId);
    }
}
