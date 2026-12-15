package com.mike.foodflow.state;

import com.mike.foodflow.enums.OrderStatus;

public class NewState implements OrderState {
    @Override
    public boolean canTransitionTo(OrderStatus newStatus) {
        return OrderStatus.PAID == newStatus || OrderStatus.CANCELLED == newStatus;
    }

    @Override
    public OrderState nextState(OrderStatus newStatus) {
        if (newStatus == OrderStatus.PAID) {
            return new PaidState();
        } else if (newStatus == OrderStatus.CANCELLED) {
            return new CancelledState();
        } else {
            throw new IllegalStateException("no new status available");
        }
    }

    @Override
    public OrderStatus getNextStatus() {
        throw new IllegalStateException("no next status available");
    }

}
