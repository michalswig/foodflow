package com.mike.foodflow.observer;

import com.mike.foodflow.enums.OrderStatus;
import com.mike.foodflow.model.Order;

import java.util.ArrayList;
import java.util.List;

public class OrderEventPublisher {
    private final List<OrderObserver> observers;

    public OrderEventPublisher() {
        this.observers = new ArrayList<>();
    }

    public void addObserver(OrderObserver observer) {
        observers.add(observer);
    }

    public void notifyObservers(Order order, OrderStatus oldStatus, OrderStatus newStatus) {
        for (OrderObserver observer : observers) {
            observer.onStatusChanged(order, oldStatus, newStatus);
        }
    }

}
