package com.mike.foodflow.payment;

import com.mike.foodflow.delivery.DeliveryMethod;
import com.mike.foodflow.model.PaymentResult;

import java.math.BigDecimal;

public class BlikPayment implements PaymentMethod {
    private final String code;

    public BlikPayment(String code) {
        if (code == null || !code.matches("\\d{6}")) {
            throw new IllegalArgumentException("Code must contain exactly 6 digits");
        }
        this.code = code;
    }

    @Override
    public PaymentResult pay(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            return new PaymentResult(false, "Invalid payment amount");
        }
        if (!"123456".equals(code)) {
            return new PaymentResult(false, "Invalid BLIK code");
        }
        return new PaymentResult(true, "Payment successful");
    }

    @Override
    public boolean supports(DeliveryMethod deliveryMethod) {
        return true;
    }
}
