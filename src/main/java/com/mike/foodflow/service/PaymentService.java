package com.mike.foodflow.service;

import com.mike.foodflow.model.PaymentResult;
import com.mike.foodflow.payment.PaymentMethod;

import java.math.BigDecimal;

public class PaymentService {

    public PaymentResult processPayment(PaymentMethod method, BigDecimal amount) {
        return method.pay(amount);
    }

}
