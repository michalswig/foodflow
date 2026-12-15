package com.mike.foodflow.state;

import com.mike.foodflow.enums.OrderStatus;

public class DeliveredState implements OrderState{
    @Override
    public boolean canTransitionTo(OrderStatus status) {
        return false;
    }

    @Override
    public OrderState nextState(OrderStatus newStatus) {
        throw new IllegalStateException("Invalid status change");
    }

    @Override
    public OrderStatus getNextStatus() {
        throw new IllegalStateException("Order has no next status");
    }
}
