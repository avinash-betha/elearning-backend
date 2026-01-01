package com.elearning.elearning_backend.commerce.payment.service;

import com.elearning.elearning_backend.commerce.payment.entity.PaymentEntity;
import com.elearning.elearning_backend.commerce.payment.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class PaymentService {

    private final PaymentRepository repo;

    public PaymentService(PaymentRepository repo) {
        this.repo = repo;
    }

    public void create(UUID userId, BigDecimal amount) {
        PaymentEntity payment = new PaymentEntity();
        payment.setUserId(userId);
        payment.setAmount(amount);
        payment.setStatus("SUCCESS"); // mocked success
        repo.save(payment);
    }

    public List<PaymentEntity> list(UUID userId) {
        return repo.findAllByUserId(userId);
    }
}
