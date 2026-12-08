package com.mike.foodflow.discount;

import com.mike.foodflow.model.Order;
import java.math.BigDecimal;

public class NoDiscount implements DiscountPolicy{
    @Override
    public BigDecimal apply(Order order) {
        return order.getCheck();
    }
}