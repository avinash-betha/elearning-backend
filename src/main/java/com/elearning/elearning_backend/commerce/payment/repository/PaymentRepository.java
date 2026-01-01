package com.elearning.elearning_backend.commerce.payment.repository;

import com.elearning.elearning_backend.commerce.payment.entity.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface PaymentRepository
        extends JpaRepository<PaymentEntity, UUID> {

    List<PaymentEntity> findAllByUserId(UUID userId);
}
