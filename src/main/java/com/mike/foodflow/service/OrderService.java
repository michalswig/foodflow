package com.mike.foodflow.service;

import com.mike.foodflow.discount.DiscountPolicy;
import com.mike.foodflow.enums.OrderStatus;
import com.mike.foodflow.model.Order;
import com.mike.foodflow.observer.OrderEventPublisher;

import java.math.BigDecimal;

public class OrderService {

    private final OrderEventPublisher publisher;

    public OrderService(OrderEventPublisher publisher) {
        this.publisher = publisher;
    }

    public BigDecimal processOrder(DiscountPolicy policy, Order order){
        return policy.apply(order);
    }
    public void changeOrderStatus(Order order, OrderStatus newStatus){
        OrderStatus oldStatus = order.getStatus();
        order.changeState(newStatus);
        publisher.notifyObservers(order, oldStatus, newStatus);
    }

}
