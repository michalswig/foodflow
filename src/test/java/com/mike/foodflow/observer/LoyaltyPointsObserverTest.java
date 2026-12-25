package com.mike.foodflow.observer;

import com.mike.foodflow.calculator.DefaultPriceCalculator;
import com.mike.foodflow.calculator.PriceCalculator;
import com.mike.foodflow.delivery.DeliveryMethod;
import com.mike.foodflow.delivery.Pickup;
import com.mike.foodflow.discount.DiscountPolicy;
import com.mike.foodflow.discount.NoDiscount;
import com.mike.foodflow.enums.OrderStatus;
import com.mike.foodflow.model.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

class LoyaltyPointsObserverTest {
    private LoyaltyPointsObserver pointsObserver;
    private DiscountPolicy discount;
    private DeliveryMethod delivery;

    @BeforeEach
    void setUp(){
        PriceCalculator calculator = new DefaultPriceCalculator();
        pointsObserver = new LoyaltyPointsObserver(calculator);
        discount = new NoDiscount();
        delivery = new Pickup();
    }

    @Test
    void shouldGivePointsWhenOrderIsPaid() {
        //Given
        MenuItem item = new Dish("pizza", BigDecimal.valueOf(85.58), false, 300);
        OrderItem orderItem = new OrderItem(item, 1);
        Order order = new Order(List.of(orderItem), discount, delivery);
        //When
        pointsObserver.onStatusChanged(order, OrderStatus.NEW, OrderStatus.PAID);
        int points = pointsObserver.getPoints();
        //Then
        Assertions.assertEquals(8, points);
    }

    @Test
    void shouldNotGivePointsWhenOrderIsCancelled(){
        //Given
        MenuItem item = new Dish("pizza", BigDecimal.valueOf(85.58), false, 300);
        OrderItem orderItem = new OrderItem(item, 1);
        Order order = new Order(List.of(orderItem), discount, delivery);
        //When
        pointsObserver.onStatusChanged(order, OrderStatus.NEW, OrderStatus.CANCELLED);
        int points = pointsObserver.getPoints();
        //Then
        Assertions.assertEquals(0, points);
    }

    @Test
    void shouldAddPointsForManyOrders(){
        //Given
        MenuItem item = new Dish("pizza", BigDecimal.valueOf(85.58), false, 300);
        OrderItem orderItem = new OrderItem(item, 1);
        MenuItem itemTwo = new Dish("pizzaTwo", BigDecimal.valueOf(85.58), false, 300);
        OrderItem orderItemTwo = new OrderItem(itemTwo, 1);
        Order order = new Order(List.of(orderItem), discount, delivery);
        Order orderTwo = new Order(List.of(orderItemTwo), discount, delivery);
        //When
        pointsObserver.onStatusChanged(order, OrderStatus.NEW, OrderStatus.PAID);
        pointsObserver.onStatusChanged(orderTwo, OrderStatus.NEW, OrderStatus.PAID);
        int points = pointsObserver.getPoints();
        //Then
        Assertions.assertEquals(16, points);
    }

}