package com.mike.foodflow.discount;

import com.mike.foodflow.model.Order;

import java.math.BigDecimal;

public class FixedAmountDiscount implements DiscountPolicy {
    private final BigDecimal amount;

    public FixedAmountDiscount(BigDecimal amount) {
        this.amount = amount;
    }

    @Override
    public BigDecimal apply(Order order) {
        return order.getCheck().subtract(amount);
    }

}
