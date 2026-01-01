package com.elearning.elearning_backend.announcement.repository;

import com.elearning.elearning_backend.announcement.entity.AnnouncementEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AnnouncementRepository
        extends JpaRepository<AnnouncementEntity, UUID> {
}
