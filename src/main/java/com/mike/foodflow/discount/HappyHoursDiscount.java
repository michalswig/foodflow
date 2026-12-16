package com.mike.foodflow.discount;

import com.mike.foodflow.model.Order;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalTime;

public class HappyHoursDiscount implements DiscountPolicy {

    private static final BigDecimal DISCOUNT_RATE = BigDecimal.valueOf(0.1);
    private final Clock clock;

    public HappyHoursDiscount(Clock clock) {
        this.clock = clock;
    }


    @Override
    public BigDecimal apply(Order order) {
        BigDecimal originalPrice = order.getCheck();
        LocalTime now = LocalTime.now(clock);
        if (!now.isBefore(LocalTime.of(14, 0)) && now.isBefore(LocalTime.of(16, 0))) {
            return originalPrice.multiply(DISCOUNT_RATE);
        }
        return BigDecimal.ZERO;
    }

}
