package com.mike.foodflow.payment;

import com.mike.foodflow.delivery.DeliveryMethod;
import com.mike.foodflow.model.PaymentResult;

import java.math.BigDecimal;

public class CardPayment implements PaymentMethod {
    private BigDecimal balance;

    public CardPayment(BigDecimal balance) {
        this.balance = balance;
    }

    @Override
    public PaymentResult pay(BigDecimal amount) {
        if (balance.compareTo(BigDecimal.ZERO) < 0 || amount.compareTo(BigDecimal.ZERO) < 0) {
            return new PaymentResult(false);
        } else if (balance.subtract(amount).compareTo(BigDecimal.ZERO) < 0) {
            return new PaymentResult(false);
        } else {
            balance = balance.subtract(amount);
            return new PaymentResult(true);
        }
    }

    @Override
    public boolean supports(DeliveryMethod deliveryMethod) {
        return true;
    }
}
