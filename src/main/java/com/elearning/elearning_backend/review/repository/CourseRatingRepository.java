package com.elearning.elearning_backend.review.repository;

import com.elearning.elearning_backend.review.entity.CourseRatingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CourseRatingRepository
        extends JpaRepository<CourseRatingEntity, UUID> {

    List<CourseRatingEntity> findAllByCourseId(UUID courseId);
}
