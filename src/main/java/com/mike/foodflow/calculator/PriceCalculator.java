package com.mike.foodflow.calculator;

import com.mike.foodflow.model.Order;

import java.math.BigDecimal;

public class PriceCalculator {


    public BigDecimal calculate(Order order) {
        BigDecimal deliveryCost = order.getDeliveryMethod().getCost(order);
        BigDecimal finalPrice = order.getDiscountPolicy().apply(order);
        finalPrice = finalPrice.add(deliveryCost);
        return finalPrice;
    }

}
