package com.mike.foodflow.observer;

import com.mike.foodflow.enums.OrderStatus;
import com.mike.foodflow.model.Order;

public class KitchenDisplay implements OrderObserver{
    @Override
    public void onStatusChanged(Order order, OrderStatus oldStatus, OrderStatus newStatus) {
        if(newStatus == OrderStatus.PAID){
            System.out.println("KITCHEN: Order paid. Start preparation.");
        }
    }
}
