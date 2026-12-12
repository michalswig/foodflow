package com.mike.foodflow.repository;

import com.mike.foodflow.model.Order;

import java.util.Optional;

public interface OrderRepository {
    Order save(Order order);
    Optional<Order> findById(Long id);
}
