package com.elearning.elearning_backend.enrollment.repository;

import com.elearning.elearning_backend.enrollment.entity.EnrollmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface EnrollmentRepository
        extends JpaRepository<EnrollmentEntity, UUID> {

    List<EnrollmentEntity> findAllByUserId(UUID userId);

    List<EnrollmentEntity> findAllByCourseId(UUID courseId);

    Optional<EnrollmentEntity> findByUserIdAndCourseId(UUID userId, UUID courseId);
}
