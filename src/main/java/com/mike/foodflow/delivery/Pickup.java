package com.mike.foodflow.delivery;

import com.mike.foodflow.model.Order;

import java.math.BigDecimal;

public class Pickup implements DeliveryMethod {
    @Override
    public BigDecimal getCost(Order order) {
        return BigDecimal.ZERO;
    }

    @Override
    public int getEstimatedMinutes() {
        return 0;
    }

    @Override
    public boolean supportsCashPayment() {
        return true;
    }

    @Override
    public boolean supports(Order order) {
        return true;
    }
}
