package com.mike.foodflow.service;

import com.mike.foodflow.calculator.DefaultPriceCalculator;
import com.mike.foodflow.delivery.Courier;
import com.mike.foodflow.delivery.DeliveryMethod;
import com.mike.foodflow.delivery.Drone;
import com.mike.foodflow.delivery.Pickup;
import com.mike.foodflow.discount.DiscountPolicy;
import com.mike.foodflow.discount.HappyHoursDiscount;
import com.mike.foodflow.enums.OrderStatus;
import com.mike.foodflow.model.Dish;
import com.mike.foodflow.model.MenuItem;
import com.mike.foodflow.model.Order;
import com.mike.foodflow.model.OrderItem;
import com.mike.foodflow.observer.OrderObserver;
import com.mike.foodflow.payment.CardPayment;
import com.mike.foodflow.payment.CashPayment;
import com.mike.foodflow.payment.PaymentMethod;
import com.mike.foodflow.repository.InMemoryOrder;
import com.mike.foodflow.repository.OrderRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {

    private OrderRepository repository;
    private DefaultPriceCalculator calculator;
    private List<OrderObserver> observers;
    private OrderService orderService;

    @BeforeEach
    void setUp() {
        repository = new InMemoryOrder();
        calculator = new DefaultPriceCalculator();
        observers = new ArrayList<>();
        orderService = new OrderService(repository, calculator, observers);
    }

    @Test
    void shouldPlaceOrderAndAssignId() {
        //Given
        List<OrderItem> items = List.of();
        Clock clock = Clock.fixed(
                Instant.parse("2026-12-12T16:00:00Z"),
                ZoneOffset.UTC
        );
        DiscountPolicy discountPolicy = new HappyHoursDiscount(clock);
        DeliveryMethod deliveryMethod = new Drone();
        Order order = new Order(items, discountPolicy, deliveryMethod);
        //When
        Order savedOrder = orderService.placeOrder(order);
        //Then
        Order savedOrderFromRepo = repository.findById(savedOrder.getId()).orElseThrow(IllegalArgumentException::new);
        assertEquals(1L, savedOrder.getId());
        assertEquals(OrderStatus.NEW, savedOrder.getStatus());
        assertEquals(savedOrder, savedOrderFromRepo);
    }

    @Test
    void shouldThrowExceptionWhenPlacingNullOrder() {
        //Given
        Order order = null;
        //When Then
        assertThrows(IllegalArgumentException.class, () -> orderService.placeOrder(order));
    }

    @Test
    void shouldChangeStatusToPaidWhenPaymentSucceeds() {
        //Given
        MenuItem chickenDish = new Dish("Chicken", BigDecimal.valueOf(35), false, 1500);
        List<OrderItem> items = List.of(new OrderItem(chickenDish, 2));
        Clock clock = Clock.fixed(
                Instant.parse("2026-12-12T16:00:00Z"),
                ZoneOffset.UTC
        );
        DiscountPolicy discountPolicy = new HappyHoursDiscount(clock);
        DeliveryMethod deliveryMethod = new Pickup();
        Order order = new Order(items, discountPolicy, deliveryMethod);
        Order savedOrder = orderService.placeOrder(order);
        //When
        boolean checkout = orderService.checkout(savedOrder.getId(), new CashPayment());
        //Then
        assertTrue(checkout);
        assertEquals(OrderStatus.PAID, savedOrder.getStatus());
    }

    @Test
    void shouldKeepNewStatusWhenPaymentFails() {
        //Given
        MenuItem chickenDish = new Dish("Chicken", BigDecimal.valueOf(35), false, 700);
        List<OrderItem> items = List.of(new OrderItem(chickenDish, 2));
        Clock clock = Clock.fixed(
                Instant.parse("2026-12-12T16:00:00Z"),
                ZoneOffset.UTC
        );
        DiscountPolicy discountPolicy = new HappyHoursDiscount(clock);
        DeliveryMethod deliveryMethod = new Drone();
        Order order = new Order(items, discountPolicy, deliveryMethod);
        Order savedOrder = orderService.placeOrder(order);
        //When
        PaymentMethod method = new CardPayment(BigDecimal.ZERO);
        boolean checkout = orderService.checkout(savedOrder.getId(), method);
        //Then
        assertFalse(checkout);
        assertEquals(OrderStatus.NEW, savedOrder.getStatus());
    }

    @Test
    void shouldThrowExceptionWhenOrderIsAlreadyPaid() {
        //Given
        MenuItem chickenDish = new Dish("Chicken", BigDecimal.valueOf(35), false, 1500);
        List<OrderItem> items = List.of(new OrderItem(chickenDish, 2));
        Clock clock = Clock.fixed(
                Instant.parse("2026-12-12T16:00:00Z"),
                ZoneOffset.UTC
        );
        DiscountPolicy discountPolicy = new HappyHoursDiscount(clock);
        DeliveryMethod deliveryMethod = new Pickup();
        Order order = new Order(items, discountPolicy, deliveryMethod);
        Order savedOrder = orderService.placeOrder(order);
        orderService.checkout(savedOrder.getId(), new CashPayment());
        //When, Then
        assertThrows(IllegalStateException.class, () -> orderService.checkout(savedOrder.getId(), new CashPayment()));
    }

    @Test
    void shouldRejectCashPaymentWithCourierDelivery() {
        //Given
        MenuItem chickenDish = new Dish("Chicken", BigDecimal.valueOf(35), false, 1500);
        List<OrderItem> items = List.of(new OrderItem(chickenDish, 2));
        Clock clock = Clock.fixed(
                Instant.parse("2026-12-12T16:00:00Z"),
                ZoneOffset.UTC
        );
        DiscountPolicy discountPolicy = new HappyHoursDiscount(clock);
        DeliveryMethod deliveryMethod = new Courier();
        Order order = new Order(items, discountPolicy, deliveryMethod);
        Order savedOrder = orderService.placeOrder(order);
        //When, Then
        assertThrows(IllegalArgumentException.class, () -> orderService.checkout(savedOrder.getId(), new CashPayment()));
        assertEquals(OrderStatus.NEW, savedOrder.getStatus());
    }

    @Test
    void shouldAcceptOrderBelowWeightLimit() {
        //Given
        MenuItem chickenDish = new Dish("Chicken", BigDecimal.valueOf(35), false, 1999);
        List<OrderItem> items = List.of(new OrderItem(chickenDish, 1));
        Clock clock = Clock.fixed(
                Instant.parse("2026-12-12T16:00:00Z"),
                ZoneOffset.UTC
        );
        DiscountPolicy discountPolicy = new HappyHoursDiscount(clock);
        DeliveryMethod deliveryMethod = new Drone();
        Order order = new Order(items, discountPolicy, deliveryMethod);
        //When
        Order placeOrder = orderService.placeOrder(order);
        // Then
        Assertions.assertEquals(1999, placeOrder.getTotalWeight());
    }

    @Test
    void shouldAcceptOrderAtWeightLimit() {
        //Given
        MenuItem chickenDish = new Dish("Chicken", BigDecimal.valueOf(35), false, 2000);
        List<OrderItem> items = List.of(new OrderItem(chickenDish, 1));
        Clock clock = Clock.fixed(
                Instant.parse("2026-12-12T16:00:00Z"),
                ZoneOffset.UTC
        );
        DiscountPolicy discountPolicy = new HappyHoursDiscount(clock);
        DeliveryMethod deliveryMethod = new Drone();
        Order order = new Order(items, discountPolicy, deliveryMethod);
        //When
        Order placeOrder = orderService.placeOrder(order);
        // Then
        Assertions.assertEquals(2000, placeOrder.getTotalWeight());

    }

    @Test
    void shouldRejectOrderAboveWeightLimit() {
        //Given
        MenuItem chickenDish = new Dish("Chicken", BigDecimal.valueOf(35), false, 2001);
        List<OrderItem> items = List.of(new OrderItem(chickenDish, 1));
        Clock clock = Clock.fixed(
                Instant.parse("2026-12-12T16:00:00Z"),
                ZoneOffset.UTC
        );
        DiscountPolicy discountPolicy = new HappyHoursDiscount(clock);
        DeliveryMethod deliveryMethod = new Drone();
        Order order = new Order(items, discountPolicy, deliveryMethod);
        //When, Then
        assertThrows(IllegalArgumentException.class, () -> orderService.placeOrder(order));
    }

}