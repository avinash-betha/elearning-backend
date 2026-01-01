package com.elearning.elearning_backend.commerce.payment.dto;

import java.math.BigDecimal;

public class PaymentRequest {

    private BigDecimal amount;

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
}
