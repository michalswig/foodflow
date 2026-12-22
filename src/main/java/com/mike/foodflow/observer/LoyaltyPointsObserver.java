package com.mike.foodflow.observer;

import com.mike.foodflow.calculator.PriceCalculator;
import com.mike.foodflow.enums.OrderStatus;
import com.mike.foodflow.model.Order;

import java.math.BigDecimal;

public class LoyaltyPointsObserver implements OrderObserver {
    private int points;
    private final PriceCalculator calculator;

    public LoyaltyPointsObserver(PriceCalculator calculator) {
        this.calculator = calculator;
    }

    @Override
    public void onStatusChanged(Order order, OrderStatus oldStatus, OrderStatus newStatus) {
        int earnedPoints = 0;
        if (newStatus == OrderStatus.PAID) {
            BigDecimal price = calculator.calculate(order);
            earnedPoints = price.divide(BigDecimal.valueOf(10)).intValue();
            points = points + earnedPoints;
        }
    }

    public int getPoints() {
        return points;
    }
}
