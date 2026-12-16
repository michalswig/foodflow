package com.mike.foodflow.payment;

import com.mike.foodflow.delivery.DeliveryMethod;
import com.mike.foodflow.model.PaymentResult;

import java.math.BigDecimal;
import java.util.Objects;

public class BlikPayment implements PaymentMethod {
    private final String code;

    public BlikPayment(String code) {
        if (code == null || !code.matches("\\d{6}")) {
            throw new IllegalArgumentException("Code should has 6 digits");
        }
        this.code = code;
    }

    @Override
    public PaymentResult pay(BigDecimal amount) {
        return new PaymentResult(amount.compareTo(BigDecimal.ZERO) > 0 && Objects.equals(code, "123456"));
    }

    @Override
    public boolean supports(DeliveryMethod deliveryMethod) {
        return true;
    }

}
