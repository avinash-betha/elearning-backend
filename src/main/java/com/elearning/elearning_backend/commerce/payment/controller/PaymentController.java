package com.elearning.elearning_backend.commerce.payment.controller;

import com.elearning.elearning_backend.commerce.payment.dto.PaymentRequest;
import com.elearning.elearning_backend.commerce.payment.entity.PaymentEntity;
import com.elearning.elearning_backend.commerce.payment.service.PaymentService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping
    public void pay(Authentication auth, @RequestBody PaymentRequest req) {
        service.create(UUID.fromString(auth.getName()), req.getAmount());
    }

    @GetMapping
    public List<PaymentEntity> myPayments(Authentication auth) {
        return service.list(UUID.fromString(auth.getName()));
    }
}
