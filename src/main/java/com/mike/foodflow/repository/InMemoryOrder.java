package com.mike.foodflow.repository;

import com.mike.foodflow.model.Order;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class InMemoryOrder implements OrderRepository {

    private final Map<Long, Order> orders = new HashMap<>();
    private long orderIdCounter = 0;

    @Override
    public Order save(Order order) {
        if(order.getId() == null){
            orderIdCounter++;
            order.assignId(orderIdCounter);
        }
        orders.put(order.getId(), order);
        return order;
    }

    @Override
    public Optional<Order> findById(Long id) {
        return Optional.ofNullable(orders.get(id));
    }

}
