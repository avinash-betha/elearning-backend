package com.elearning.elearning_backend.commerce.subscription.controller;

import com.elearning.elearning_backend.commerce.subscription.dto.SubscriptionRequest;
import com.elearning.elearning_backend.commerce.subscription.entity.SubscriptionEntity;
import com.elearning.elearning_backend.commerce.subscription.service.SubscriptionService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/subscriptions")
public class SubscriptionController {

    private final SubscriptionService service;

    public SubscriptionController(SubscriptionService service) {
        this.service = service;
    }

    @PostMapping
    public void subscribe(Authentication auth, @RequestBody SubscriptionRequest req) {
        service.activate(UUID.fromString(auth.getName()), req.getPlan());
    }

    @DeleteMapping("/me")
    public void cancel(Authentication auth) {
        service.cancel(UUID.fromString(auth.getName()));
    }

    @GetMapping("/me")
    public SubscriptionEntity mySubscription(Authentication auth) {
        return service.mySubscription(UUID.fromString(auth.getName()));
    }
}
