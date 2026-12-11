package com.mike.foodflow.observer;

import com.mike.foodflow.enums.OrderStatus;
import com.mike.foodflow.model.Order;

public interface OrderObserver {
    void onStatusChanged(Order order, OrderStatus oldStatus, OrderStatus newStatus);
}
