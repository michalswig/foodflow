package com.mike.foodflow.state;

import com.mike.foodflow.enums.OrderStatus;

public class InDeliveryState implements OrderState {
    @Override
    public boolean canTransitionTo(OrderStatus status) {
        return OrderStatus.DELIVERED == status;
    }

    @Override
    public OrderState nextState(OrderStatus newStatus) {
        return new DeliveredState();
    }

    @Override
    public OrderStatus getNextStatus() {
        return OrderStatus.DELIVERED;
    }
}
