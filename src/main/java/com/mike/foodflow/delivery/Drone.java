package com.mike.foodflow.delivery;

import com.mike.foodflow.model.Order;

import java.math.BigDecimal;

public class Drone implements DeliveryMethod, Trackable {
    @Override
    public BigDecimal getCost(Order order) {
        return BigDecimal.valueOf(15);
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
    public void getTrackingInfo() {

    }

    @Override
    public boolean supports(Order order) {
        return order.getTotalWeight() <= 2000;
    }

}
