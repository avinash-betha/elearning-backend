package com.elearning.elearning_backend.review.repository;

import com.elearning.elearning_backend.review.entity.ReviewReactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ReviewReactionRepository
        extends JpaRepository<ReviewReactionEntity, UUID> {
}
