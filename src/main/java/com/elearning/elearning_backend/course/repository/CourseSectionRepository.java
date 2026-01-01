package com.elearning.elearning_backend.course.repository;

import com.elearning.elearning_backend.course.entity.CourseSectionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CourseSectionRepository
        extends JpaRepository<CourseSectionEntity, UUID> {

    List<CourseSectionEntity> findAllByCourseIdOrderByPosition(UUID courseId);
}
