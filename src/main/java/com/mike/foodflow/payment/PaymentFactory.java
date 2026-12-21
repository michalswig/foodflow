package com.mike.foodflow.payment;

import java.math.BigDecimal;

public class PaymentFactory {
    public static PaymentMethod create(String paymentCode, BigDecimal account, String code) {
        return switch (paymentCode) {
            case "BLIK" -> new BlikPayment(code);
            case "CASH" -> new CashPayment();
            case "CARD" -> new CardPayment(account);
            default -> throw new IllegalArgumentException("Unexpected value: " + paymentCode);
        };
    }
}
