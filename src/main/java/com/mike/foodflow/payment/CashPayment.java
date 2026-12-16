package com.mike.foodflow.payment;

import com.mike.foodflow.delivery.DeliveryMethod;
import com.mike.foodflow.model.PaymentResult;

import java.math.BigDecimal;

public class CashPayment implements PaymentMethod {
    @Override
    public PaymentResult pay(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) > 0) {
            return new PaymentResult(true, "Payment successful");
        } else {
            return new PaymentResult(false, "Invalid payment amount");
        }

    }

    @Override
    public boolean supports(DeliveryMethod deliveryMethod) {
        return deliveryMethod.supportsCashPayment();
    }
}
