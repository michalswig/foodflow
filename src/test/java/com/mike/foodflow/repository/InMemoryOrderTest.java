package com.mike.foodflow.repository;

import com.mike.foodflow.delivery.DeliveryMethod;
import com.mike.foodflow.delivery.Drone;
import com.mike.foodflow.discount.DiscountPolicy;
import com.mike.foodflow.discount.HappyHoursDiscount;
import com.mike.foodflow.model.Order;
import com.mike.foodflow.model.OrderItem;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;

class InMemoryOrderTest {

    @BeforeEach
    void setUp() {
    }

    @Test
    void shouldSaveNewOrderAndAssignId() {
        //Given
        List<OrderItem> items = List.of();
        Clock clock = Clock.fixed(
                Instant.parse("2026-12-12T16:00:00Z"),
                ZoneOffset.UTC
        );
        DiscountPolicy discountPolicy = new HappyHoursDiscount(BigDecimal.valueOf(0.10), clock);
        DeliveryMethod deliveryMethod = new Drone();
        Order order = new Order(items, discountPolicy, deliveryMethod);
        InMemoryOrder repo = new InMemoryOrder();
        //When
        Order savedOrder = repo.save(order);
        //Then
        Assertions.assertNotNull(savedOrder.getId());
        Assertions.assertEquals(order, repo.findById(order.getId()).orElseThrow());
    }

    @Test
    void shouldReturnEmptyOptionalWhenOrderDoesNotExist() {
        //Given
        InMemoryOrder repo = new InMemoryOrder();
        //When
        Optional<Order> optionalOrder = repo.findById(10L);
        //Then
        Assertions.assertEquals(Optional.empty(), optionalOrder);
        Assertions.assertTrue(optionalOrder.isEmpty());
    }

    @Test
    void shouldKeepExistingIdWhenSavingOrderAgain(){
        //Given
        List<OrderItem> items = List.of();
        Clock clock = Clock.fixed(
                Instant.parse("2026-12-12T16:00:00Z"),
                ZoneOffset.UTC
        );
        DiscountPolicy discountPolicy = new HappyHoursDiscount(BigDecimal.valueOf(0.10), clock);
        DeliveryMethod deliveryMethod = new Drone();
        Order order = new Order(items, discountPolicy, deliveryMethod);
        InMemoryOrder repo = new InMemoryOrder();
        Order savedOrder = repo.save(order);
        Long orderId = order.getId();
        //When
        Order secondSavedOrder = repo.save(savedOrder);
        //Then
        Assertions.assertEquals(orderId, secondSavedOrder.getId());
    }

    @Test
    void shouldThrowExceptionWhenSavingNull(){
        //Given
        Order order = null;
        InMemoryOrder repo = new InMemoryOrder();
        //When, Then
        Assertions.assertThrows(NullPointerException.class, () -> repo.save(order));
    }

}