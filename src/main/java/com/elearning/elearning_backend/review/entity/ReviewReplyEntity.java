package com.elearning.elearning_backend.review.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "review_replies")
public class ReviewReplyEntity {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "rating_id", nullable = false)
    private UUID ratingId;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column
    private String reply;

    public UUID getId() { return id; }

    public UUID getRatingId() { return ratingId; }
    public void setRatingId(UUID ratingId) { this.ratingId = ratingId; }

    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }

    public String getReply() { return reply; }
    public void setReply(String reply) { this.reply = reply; }
}
