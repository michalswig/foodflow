package com.mike.foodflow.calculator;

import com.mike.foodflow.model.Order;

import java.math.BigDecimal;

public interface PriceCalculator {
    BigDecimal calculate(Order order);
}
