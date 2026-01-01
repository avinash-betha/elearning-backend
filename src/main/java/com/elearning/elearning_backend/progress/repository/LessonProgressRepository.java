package com.elearning.elearning_backend.progress.repository;

import com.elearning.elearning_backend.progress.entity.LessonProgressEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LessonProgressRepository
        extends JpaRepository<LessonProgressEntity, UUID> {

    List<LessonProgressEntity> findAllByUserId(UUID userId);

    Optional<LessonProgressEntity> findByUserIdAndLessonId(UUID userId, UUID lessonId);
}
