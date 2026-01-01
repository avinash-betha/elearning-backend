package com.elearning.elearning_backend.review.controller;

import com.elearning.elearning_backend.review.dto.ReactionRequest;
import com.elearning.elearning_backend.review.dto.ReplyRequest;
import com.elearning.elearning_backend.review.dto.ReviewRequest;
import com.elearning.elearning_backend.review.entity.CourseRatingEntity;
import com.elearning.elearning_backend.review.service.ReviewService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/courses/{courseId}/reviews")
public class ReviewController {

    private final ReviewService service;

    public ReviewController(ReviewService service) {
        this.service = service;
    }

    @GetMapping
    public List<CourseRatingEntity> reviews(@PathVariable UUID courseId) {
        return service.reviews(courseId);
    }

    @PreAuthorize("hasRole('STUDENT')")
    @PostMapping
    public void review(
            Authentication auth,
            @PathVariable UUID courseId,
            @RequestBody ReviewRequest req
    ) {
        UUID userId = UUID.fromString(auth.getName());
        service.addReview(userId, courseId, req);
    }

    @PreAuthorize("hasRole('INSTRUCTOR')")
    @PostMapping("/{reviewId}/replies")
    public void reply(
            Authentication auth,
            @PathVariable UUID reviewId,
            @RequestBody ReplyRequest req
    ) {
        UUID userId = UUID.fromString(auth.getName());
        service.reply(userId, reviewId, req);
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/{reviewId}/reactions")
    public void react(
            @PathVariable UUID reviewId,
            @RequestBody ReactionRequest req
    ) {
        service.react(reviewId, req);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{reviewId}")
    public void delete(@PathVariable UUID reviewId) {
        service.deleteReview(reviewId);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{reviewId}/replies/{replyId}")
    public void deleteReply(@PathVariable UUID replyId) {
        service.deleteReply(replyId);
    }
}
