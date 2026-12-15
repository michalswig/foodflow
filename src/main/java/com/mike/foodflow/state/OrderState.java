package com.mike.foodflow.state;

import com.mike.foodflow.enums.OrderStatus;

public interface OrderState {
    boolean canTransitionTo(OrderStatus status);

    OrderState nextState(OrderStatus newStatus);

    OrderStatus getNextStatus();
}
