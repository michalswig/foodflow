package com.mike.foodflow.state;

import com.mike.foodflow.enums.OrderStatus;

public class PaidState implements OrderState {
    @Override
    public boolean canTransitionTo(OrderStatus newStatus) {
        return OrderStatus.IN_PREPARATION == newStatus;
    }

    @Override
    public OrderState nextState(OrderStatus newStatus) {
        return new InPreparationState();
    }

    @Override
    public OrderStatus getNextStatus() {
        return OrderStatus.IN_PREPARATION;
    }
}
