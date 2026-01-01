package com.elearning.elearning_backend.announcement.repository;

import com.elearning.elearning_backend.announcement.entity.AnnouncementReadEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AnnouncementReadRepository
        extends JpaRepository<AnnouncementReadEntity, UUID> {

    boolean existsByAnnouncementIdAndUserId(UUID announcementId, UUID userId);

    List<AnnouncementReadEntity> findAllByUserId(UUID userId);
}
