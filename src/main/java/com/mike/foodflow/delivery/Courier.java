package com.mike.foodflow.delivery;

import com.mike.foodflow.model.Order;

import java.math.BigDecimal;

public class Courier implements DeliveryMethod, Trackable {
    @Override
    public BigDecimal getCost(Order order) {
        if (order.getCheck().compareTo(BigDecimal.valueOf(100)) > 0) {
            return BigDecimal.ZERO;
        }
        return BigDecimal.valueOf(8);
    }

    @Override
    public int getEstimatedMinutes() {
        return 0;
    }

    @Override
    public boolean supportsCashPayment() {
        return false;
    }

    @Override
    public boolean supports(Order order) {
        return true;
    }

    @Override
    public void getTrackingInfo() {

    }
}
