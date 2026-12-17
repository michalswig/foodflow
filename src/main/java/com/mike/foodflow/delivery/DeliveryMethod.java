package com.mike.foodflow.delivery;

import com.mike.foodflow.model.Order;

import java.math.BigDecimal;

public interface DeliveryMethod {
    BigDecimal getCost(Order order);

    int getEstimatedMinutes();

    boolean supportsCashPayment();

    boolean supports(Order order);
}
