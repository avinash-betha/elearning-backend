package com.elearning.elearning_backend.announcement.service;

import com.elearning.elearning_backend.announcement.dto.AnnouncementRequest;
import com.elearning.elearning_backend.announcement.entity.AnnouncementEntity;
import com.elearning.elearning_backend.announcement.entity.AnnouncementReadEntity;
import com.elearning.elearning_backend.announcement.repository.AnnouncementReadRepository;
import com.elearning.elearning_backend.announcement.repository.AnnouncementRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class AnnouncementService {

    private final AnnouncementRepository announcementRepo;
    private final AnnouncementReadRepository readRepo;

    public AnnouncementService(
            AnnouncementRepository announcementRepo,
            AnnouncementReadRepository readRepo
    ) {
        this.announcementRepo = announcementRepo;
        this.readRepo = readRepo;
    }

    public void create(UUID adminId, AnnouncementRequest req) {
        AnnouncementEntity a = new AnnouncementEntity();
        a.setTitle(req.getTitle());
        a.setContent(req.getContent());
        a.setCreatedBy(adminId);
        announcementRepo.save(a);
    }

    public List<AnnouncementEntity> all() {
        return announcementRepo.findAll();
    }

    public List<AnnouncementEntity> unread(UUID userId) {
        List<UUID> readIds = readRepo.findAllByUserId(userId)
                .stream()
                .map(AnnouncementReadEntity::getAnnouncementId)
                .collect(Collectors.toList());

        return announcementRepo.findAll()
                .stream()
                .filter(a -> !readIds.contains(a.getId()))
                .collect(Collectors.toList());
    }

    public void markRead(UUID announcementId, UUID userId) {
        if (!readRepo.existsByAnnouncementIdAndUserId(announcementId, userId)) {
            AnnouncementReadEntity read = new AnnouncementReadEntity();
            read.setAnnouncementId(announcementId);
            read.setUserId(userId);
            readRepo.save(read);
        }
    }
}
