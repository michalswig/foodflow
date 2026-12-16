package com.mike.foodflow.payment;

import com.mike.foodflow.delivery.DeliveryMethod;
import com.mike.foodflow.model.PaymentResult;

import java.math.BigDecimal;

public class CashPayment implements PaymentMethod {
    @Override
    public PaymentResult pay(BigDecimal amount) {
        return new PaymentResult(amount.compareTo(BigDecimal.ZERO) > 0);
    }

    @Override
    public boolean supports(DeliveryMethod deliveryMethod) {
        return deliveryMethod.supportsCashPayment();
    }
}