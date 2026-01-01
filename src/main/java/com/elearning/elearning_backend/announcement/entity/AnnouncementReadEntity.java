package com.elearning.elearning_backend.announcement.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "announcement_reads")
public class AnnouncementReadEntity {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "announcement_id", nullable = false)
    private UUID announcementId;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(name = "read_at")
    private LocalDateTime readAt = LocalDateTime.now();

    public UUID getId() { return id; }

    public UUID getAnnouncementId() { return announcementId; }
    public void setAnnouncementId(UUID announcementId) {
        this.announcementId = announcementId;
    }

    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public LocalDateTime getReadAt() { return readAt; }
}
