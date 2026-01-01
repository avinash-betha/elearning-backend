package com.elearning.elearning_backend.commerce.cart.service;

import com.elearning.elearning_backend.commerce.cart.entity.CartItemEntity;
import com.elearning.elearning_backend.commerce.cart.repository.CartRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CartService {

    private final CartRepository repo;

    public CartService(CartRepository repo) {
        this.repo = repo;
    }

    public void add(UUID userId, UUID courseId) {
        CartItemEntity item = new CartItemEntity();
        item.setUserId(userId);
        item.setCourseId(courseId);
        repo.save(item);
    }

    public List<CartItemEntity> list(UUID userId) {
        return repo.findAllByUserId(userId);
    }

    public void remove(UUID userId, UUID courseId) {
        repo.deleteByUserIdAndCourseId(userId, courseId);
    }
}
