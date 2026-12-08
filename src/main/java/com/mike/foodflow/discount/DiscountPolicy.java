package com.mike.foodflow.discount;

import com.mike.foodflow.model.Order;

import java.math.BigDecimal;

public interface DiscountPolicy {
    BigDecimal apply(Order order);
}
