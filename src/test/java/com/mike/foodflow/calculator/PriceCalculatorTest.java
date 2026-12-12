package com.mike.foodflow.calculator;

import com.mike.foodflow.delivery.Courier;
import com.mike.foodflow.delivery.DeliveryMethod;
import com.mike.foodflow.delivery.Drone;
import com.mike.foodflow.discount.DiscountPolicy;
import com.mike.foodflow.discount.HappyHoursDiscount;
import com.mike.foodflow.model.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;

class PriceCalculatorTest {
    private PriceCalculator calculator;
    private List<OrderItem> orderItems;

    @BeforeEach
    void setUp(){
        calculator = new PriceCalculator();
        MenuItem chickenDish = new Dish("Chicken", BigDecimal.valueOf(35), false);
        MenuItem colaDrink = new Drink("Cola", BigDecimal.valueOf(70), 300);
        MenuItem comboSet = new ComboSet(List.of(chickenDish, colaDrink));
        OrderItem chickens = new OrderItem(chickenDish, 3);
        OrderItem colas = new OrderItem(colaDrink, 2);
        OrderItem combosets = new OrderItem(comboSet, 2);
        orderItems = List.of(chickens, colas, combosets);
    }

    @Test
    void shouldCalculatePriceOutsideHappyHours() {
        //Given
        DeliveryMethod delivery = new Courier();
        Clock clock = Clock.fixed(
                Instant.parse("2026-12-12T22:00:00Z"),
                ZoneOffset.UTC
        );
        DiscountPolicy discount = new HappyHoursDiscount(BigDecimal.valueOf(0.15), clock);
        Order order = new Order(orderItems, discount, delivery);
        //When, Then
        Assertions.assertEquals(0, BigDecimal.valueOf(486.5).compareTo(calculator.calculate(order)));
    }

    @Test
    void shouldCalculatePriceDuringHappyHours() {
        //Given
        DeliveryMethod delivery = new Courier();
        Clock clock = Clock.fixed(
                Instant.parse("2026-12-12T16:00:00Z"),
                ZoneOffset.UTC
        );
        DiscountPolicy discount = new HappyHoursDiscount(BigDecimal.valueOf(0.15), clock);
        Order order = new Order(orderItems, discount, delivery);
        //When, Then
        Assertions.assertEquals(0, BigDecimal.valueOf(413.5250).compareTo(calculator.calculate(order)));
    }

    @Test
    void shouldCalculatePriceDuringHappyHoursWithPaidDelivery() {
        //Given
        DeliveryMethod delivery = new Drone();
        Clock clock = Clock.fixed(
                Instant.parse("2026-12-12T16:00:00Z"),
                ZoneOffset.UTC
        );
        DiscountPolicy discount = new HappyHoursDiscount(BigDecimal.valueOf(0.15), clock);
        Order order = new Order(orderItems, discount, delivery);
        //When, Then
        Assertions.assertEquals(0, BigDecimal.valueOf(428.5250).compareTo(calculator.calculate(order)));
    }

}