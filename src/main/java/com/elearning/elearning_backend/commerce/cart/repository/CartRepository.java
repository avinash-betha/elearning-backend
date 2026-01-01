package com.elearning.elearning_backend.commerce.cart.repository;

import com.elearning.elearning_backend.commerce.cart.entity.CartItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CartRepository extends JpaRepository<CartItemEntity, UUID> {

    List<CartItemEntity> findAllByUserId(UUID userId);

    void deleteByUserIdAndCourseId(UUID userId, UUID courseId);
}
