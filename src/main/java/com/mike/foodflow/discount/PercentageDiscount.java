package com.mike.foodflow.discount;

import com.mike.foodflow.model.Order;

import java.math.BigDecimal;

public class PercentageDiscount implements DiscountPolicy {
    private final BigDecimal discount;

    public PercentageDiscount(BigDecimal discount) {
        this.discount = discount;
    }

    @Override
    public BigDecimal apply(Order order) {
        return order.getCheck().multiply(discount);
    }
}
