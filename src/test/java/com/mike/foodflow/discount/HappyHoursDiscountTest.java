package com.mike.foodflow.discount;

import com.mike.foodflow.delivery.DeliveryMethod;
import com.mike.foodflow.delivery.Pickup;
import com.mike.foodflow.model.Dish;
import com.mike.foodflow.model.MenuItem;
import com.mike.foodflow.model.Order;
import com.mike.foodflow.model.OrderItem;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import java.util.List;

class HappyHoursDiscountTest {
    private DiscountPolicy discount;
    private DeliveryMethod delivery;

    @BeforeEach
    void setUp() {
        delivery = new Pickup();
    }

    @Test
    void shouldApplyDiscountAtStartOfHappyHours() {
        //Given
        Clock clock = Clock.fixed(
                Instant.parse("2026-12-07T14:00:00Z"),
                ZoneId.of("UTC")
        );
        discount = new HappyHoursDiscount(clock);
        MenuItem item = new Dish("pizza", BigDecimal.valueOf(100), false, 300);
        OrderItem orderItem = new OrderItem(item, 1);
        Order order = new Order(List.of(orderItem), discount, delivery);
        //When
        BigDecimal discountAmount = discount.apply(order);
        //Then
        Assertions.assertEquals(0, discountAmount.compareTo(BigDecimal.valueOf(10)));
    }

    @Test
    void shouldNotApplyDiscountAtTheEndHappyHour(){
        //Given
        Clock clock = Clock.fixed(
                Instant.parse("2026-12-07T16:00:00Z"),
                ZoneId.of("UTC")
        );
        discount = new HappyHoursDiscount(clock);
        MenuItem item = new Dish("pizza", BigDecimal.valueOf(100), false, 300);
        OrderItem orderItem = new OrderItem(item, 1);
        Order order = new Order(List.of(orderItem), discount, delivery);
        //When
        BigDecimal discountAmount = discount.apply(order);
        //Then
        Assertions.assertEquals(0, discountAmount.compareTo(BigDecimal.ZERO));
    }

    @Test
    void shouldNotApplyDiscountBeforeHappyHours(){
        //Given
        Clock clock = Clock.fixed(
                Instant.parse("2026-12-07T13:59:00Z"),
                ZoneId.of("UTC")
        );
        discount = new HappyHoursDiscount(clock);
        MenuItem item = new Dish("pizza", BigDecimal.valueOf(100), false, 300);
        OrderItem orderItem = new OrderItem(item, 1);
        Order order = new Order(List.of(orderItem), discount, delivery);
        //When
        BigDecimal discountAmount = discount.apply(order);
        //Then
        Assertions.assertEquals(0, discountAmount.compareTo(BigDecimal.ZERO));
    }

    @Test
    void shouldApplyDiscountBeforeEndingHappyHours(){
        //Given
        Clock clock = Clock.fixed(
                Instant.parse("2026-12-07T15:59:00Z"),
                ZoneId.of("UTC")
        );
        discount = new HappyHoursDiscount(clock);
        MenuItem item = new Dish("pizza", BigDecimal.valueOf(100), false, 300);
        OrderItem orderItem = new OrderItem(item, 1);
        Order order = new Order(List.of(orderItem), discount, delivery);
        //When
        BigDecimal discountAmount = discount.apply(order);
        //Then
        Assertions.assertEquals(0, discountAmount.compareTo(BigDecimal.valueOf(10)));
    }


}