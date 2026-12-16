package com.mike.foodflow.calculator;

import com.mike.foodflow.model.Order;

import java.math.BigDecimal;

public class DefaultPriceCalculator implements PriceCalculator {

    @Override
    public BigDecimal calculate(Order order) {
        BigDecimal deliveryCost = order.getDeliveryMethod().getCost(order);
        BigDecimal discount = order.getDiscountPolicy().apply(order);
        return order.getCheck().subtract(discount).add(deliveryCost);
    }

}
