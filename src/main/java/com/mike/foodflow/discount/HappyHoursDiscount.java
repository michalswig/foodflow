package com.mike.foodflow.discount;

import com.mike.foodflow.model.Order;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalTime;

public class HappyHoursDiscount implements DiscountPolicy {
    private final BigDecimal percentageDiscount;
    private final Clock clock;

    public HappyHoursDiscount(BigDecimal percentageDiscount, Clock clock) {
        this.percentageDiscount = percentageDiscount;
        this.clock = clock;
    }


    @Override
    public BigDecimal apply(Order order) {
        BigDecimal originalPrice = order.getCheck();
        LocalTime now = LocalTime.now(clock);
        if (!now.isBefore(LocalTime.of(15, 0)) && now.isBefore(LocalTime.of(17, 0))) {
            return originalPrice.subtract(originalPrice.multiply(percentageDiscount));
        }
        return originalPrice;
    }

}
