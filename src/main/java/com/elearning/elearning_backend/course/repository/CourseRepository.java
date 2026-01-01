package com.elearning.elearning_backend.course.repository;

import com.elearning.elearning_backend.course.entity.CourseEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CourseRepository extends JpaRepository<CourseEntity, UUID> {

    List<CourseEntity> findAllByStatus(String status);

    List<CourseEntity> findAllByInstructorId(UUID instructorId);
}
