package com.elearning.elearning_backend.instructor.repository;

import com.elearning.elearning_backend.instructor.entity.InstructorApplicationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface InstructorApplicationRepository
        extends JpaRepository<InstructorApplicationEntity, UUID> {

    Optional<InstructorApplicationEntity> findByUserId(UUID userId);

    List<InstructorApplicationEntity> findAllByStatus(String status);
}
