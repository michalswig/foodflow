package com.mike.foodflow.service;

import com.mike.foodflow.discount.DiscountPolicy;
import com.mike.foodflow.model.Order;

import java.math.BigDecimal;

public class OrderService {

    public BigDecimal processOrder(DiscountPolicy policy, Order order){
        return policy.apply(order);
    }

}
