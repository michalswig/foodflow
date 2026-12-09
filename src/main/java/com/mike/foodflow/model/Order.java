package com.mike.foodflow.model;

import com.mike.foodflow.delivery.DeliveryMethod;
import com.mike.foodflow.discount.DiscountPolicy;
import com.mike.foodflow.enums.OrderStatus;

import java.math.BigDecimal;
import java.util.List;

public class Order {

    private final List<OrderItem> items;
    private final DiscountPolicy discountPolicy;
    private final DeliveryMethod deliveryMethod;
    private OrderStatus status;

    public Order(List<OrderItem> items, DiscountPolicy discountPolicy, DeliveryMethod deliveryMethod) {
        this.items = List.copyOf(items);
        this.discountPolicy = discountPolicy;
        this.deliveryMethod = deliveryMethod;
        this.status = OrderStatus.NEW;
    }

    public BigDecimal getCheck() {
        return items.stream()
                .map(x-> x.menuItem().getPrice().multiply(BigDecimal.valueOf(x.quantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
