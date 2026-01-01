package com.elearning.elearning_backend.course.repository;

import com.elearning.elearning_backend.course.entity.LessonEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface LessonRepository
        extends JpaRepository<LessonEntity, UUID> {

    List<LessonEntity> findAllBySectionId(UUID sectionId);
}
