package com.mike.foodflow.state;

import com.mike.foodflow.enums.OrderStatus;

public class InPreparationState implements OrderState {
    @Override
    public boolean canTransitionTo(OrderStatus status) {
        return OrderStatus.IN_DELIVERY == status;
    }

    @Override
    public OrderState nextState(OrderStatus newStatus) {
        return new InDeliveryState();
    }

    @Override
    public OrderStatus getNextStatus() {
        return OrderStatus.IN_DELIVERY;
    }
}
