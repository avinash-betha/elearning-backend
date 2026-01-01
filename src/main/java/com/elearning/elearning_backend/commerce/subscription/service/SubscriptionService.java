package com.elearning.elearning_backend.commerce.subscription.service;

import com.elearning.elearning_backend.commerce.subscription.entity.SubscriptionEntity;
import com.elearning.elearning_backend.commerce.subscription.repository.SubscriptionRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class SubscriptionService {

    private final SubscriptionRepository repo;

    public SubscriptionService(SubscriptionRepository repo) {
        this.repo = repo;
    }

    public void activate(UUID userId, String plan) {
        SubscriptionEntity sub = repo.findByUserId(userId)
                .orElse(new SubscriptionEntity());

        sub.setUserId(userId);
        sub.setPlan(plan);
        sub.setActive(true);

        repo.save(sub);
    }

    public void cancel(UUID userId) {
        repo.findByUserId(userId).ifPresent(sub -> {
            sub.setActive(false);
            repo.save(sub);
        });
    }

    public SubscriptionEntity mySubscription(UUID userId) {
        return repo.findByUserId(userId).orElse(null);
    }
}
