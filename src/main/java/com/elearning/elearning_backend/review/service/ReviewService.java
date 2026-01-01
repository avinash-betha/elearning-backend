package com.elearning.elearning_backend.review.service;

import com.elearning.elearning_backend.review.dto.ReactionRequest;
import com.elearning.elearning_backend.review.dto.ReplyRequest;
import com.elearning.elearning_backend.review.dto.ReviewRequest;
import com.elearning.elearning_backend.review.entity.CourseRatingEntity;
import com.elearning.elearning_backend.review.entity.ReviewReactionEntity;
import com.elearning.elearning_backend.review.entity.ReviewReplyEntity;
import com.elearning.elearning_backend.review.repository.CourseRatingRepository;
import com.elearning.elearning_backend.review.repository.ReviewReactionRepository;
import com.elearning.elearning_backend.review.repository.ReviewReplyRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ReviewService {

    private final CourseRatingRepository ratingRepo;
    private final ReviewReplyRepository replyRepo;
    private final ReviewReactionRepository reactionRepo;

    public ReviewService(
            CourseRatingRepository ratingRepo,
            ReviewReplyRepository replyRepo,
            ReviewReactionRepository reactionRepo
    ) {
        this.ratingRepo = ratingRepo;
        this.replyRepo = replyRepo;
        this.reactionRepo = reactionRepo;
    }

    public List<CourseRatingEntity> reviews(UUID courseId) {
        return ratingRepo.findAllByCourseId(courseId);
    }

    public void addReview(UUID userId, UUID courseId, ReviewRequest req) {
        CourseRatingEntity r = new CourseRatingEntity();
        r.setUserId(userId);
        r.setCourseId(courseId);
        r.setRating(req.getRating());
        r.setReview(req.getReview());
        ratingRepo.save(r);
    }

    public void reply(UUID userId, UUID reviewId, ReplyRequest req) {
        ReviewReplyEntity reply = new ReviewReplyEntity();
        reply.setRatingId(reviewId);
        reply.setUserId(userId);
        reply.setReply(req.getReply());
        replyRepo.save(reply);
    }

    public void react(UUID reviewId, ReactionRequest req) {
        ReviewReactionEntity reaction = new ReviewReactionEntity();
        reaction.setRatingId(reviewId);
        reaction.setReaction(req.getReaction());
        reactionRepo.save(reaction);
    }

    public void deleteReview(UUID reviewId) {
        ratingRepo.deleteById(reviewId);
    }

    public void deleteReply(UUID replyId) {
        replyRepo.deleteById(replyId);
    }
}
