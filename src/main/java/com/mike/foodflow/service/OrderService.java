package com.mike.foodflow.service;

import com.mike.foodflow.calculator.PriceCalculator;
import com.mike.foodflow.discount.DiscountPolicy;
import com.mike.foodflow.enums.OrderStatus;
import com.mike.foodflow.model.Order;
import com.mike.foodflow.observer.OrderEventPublisher;
import com.mike.foodflow.observer.OrderObserver;
import com.mike.foodflow.repository.OrderRepository;

import java.math.BigDecimal;
import java.util.List;

public class OrderService {

    private final OrderRepository repository;
    private final PriceCalculator calculator;
    private final List<OrderObserver> observers;

    public OrderService(OrderRepository repository, PriceCalculator calculator, List<OrderObserver> observers) {
        this.repository = repository;
        this.calculator = calculator;
        this.observers = observers;
    }


}
