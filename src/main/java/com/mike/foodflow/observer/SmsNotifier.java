package com.mike.foodflow.observer;

import com.mike.foodflow.enums.OrderStatus;
import com.mike.foodflow.model.Order;

public class SmsNotifier implements OrderObserver{
    @Override
    public void onStatusChanged(Order order, OrderStatus oldStatus, OrderStatus newStatus) {
        String message = "SMS: Order status changed from " + oldStatus + " to " + newStatus;
        System.out.println(message);
    }
}
