package com.elearning.elearning_backend.review.repository;

import com.elearning.elearning_backend.review.entity.ReviewReplyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ReviewReplyRepository
        extends JpaRepository<ReviewReplyEntity, UUID> {

    List<ReviewReplyEntity> findAllByRatingId(UUID ratingId);
}
