package com.elearning.elearning_backend.review.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "review_reactions")
public class ReviewReactionEntity {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "rating_id", nullable = false)
    private UUID ratingId;

    @Column
    private String reaction;

    public UUID getId() { return id; }

    public UUID getRatingId() { return ratingId; }
    public void setRatingId(UUID ratingId) { this.ratingId = ratingId; }

    public String getReaction() { return reaction; }
    public void setReaction(String reaction) { this.reaction = reaction; }
}
