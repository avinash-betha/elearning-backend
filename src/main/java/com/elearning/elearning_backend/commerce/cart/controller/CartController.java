package com.elearning.elearning_backend.commerce.cart.controller;

import com.elearning.elearning_backend.commerce.cart.entity.CartItemEntity;
import com.elearning.elearning_backend.commerce.cart.service.CartService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/cart")
public class CartController {

    private final CartService service;

    public CartController(CartService service) {
        this.service = service;
    }

    @PostMapping
    public void add(
            Authentication auth,
            @RequestParam UUID courseId
    ) {
        service.add(UUID.fromString(auth.getName()), courseId);
    }

    @GetMapping
    public List<CartItemEntity> list(Authentication auth) {
        return service.list(UUID.fromString(auth.getName()));
    }

    @DeleteMapping("/{courseId}")
    public void remove(
            Authentication auth,
            @PathVariable UUID courseId
    ) {
        service.remove(UUID.fromString(auth.getName()), courseId);
    }
}
