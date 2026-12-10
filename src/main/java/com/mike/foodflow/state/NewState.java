package com.mike.foodflow.state;

import com.mike.foodflow.enums.OrderStatus;

public class NewState implements OrderState {
    @Override
    public boolean canTransitionTo(OrderStatus newStatus) {
        return OrderStatus.PAID == newStatus || OrderStatus.CANCELLED == newStatus;
    }

    @Override
    public OrderState nextState(OrderStatus newStatus) {
        return new PaidState();
    }
}
