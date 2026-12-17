package com.mike.foodflow.service;

import com.mike.foodflow.calculator.DefaultPriceCalculator;
import com.mike.foodflow.calculator.PriceCalculator;
import com.mike.foodflow.delivery.DeliveryMethod;
import com.mike.foodflow.delivery.Drone;
import com.mike.foodflow.enums.OrderStatus;
import com.mike.foodflow.model.Order;
import com.mike.foodflow.model.PaymentResult;
import com.mike.foodflow.observer.OrderObserver;
import com.mike.foodflow.payment.PaymentMethod;
import com.mike.foodflow.repository.OrderRepository;

import java.math.BigDecimal;
import java.util.List;

public class OrderService {

    private final OrderRepository repository;
    private final PriceCalculator calculator;
    private final List<OrderObserver> observers;

    public OrderService(OrderRepository repository, PriceCalculator calculator, List<OrderObserver> observers) {
        this.repository = repository;
        this.calculator = calculator;
        this.observers = observers;
    }

    public Order placeOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("order can not be null");
        }
        if (!order.getDeliveryMethod().supports(order)){
            throw new IllegalArgumentException("Delivery method does not support this order");
        }
        return repository.save(order);
    }

    public boolean checkout(Long id, PaymentMethod paymentMethod) {
        Order order = getOrder(id);
        if (order.getStatus() != OrderStatus.NEW) {
            throw new IllegalStateException("wrong status");
        }
        if (!paymentMethod.supports(order.getDeliveryMethod())) {
            throw new IllegalArgumentException(
                    "Payment method is not compatible with delivery method"
            );
        }
        BigDecimal totalPrice = calculator.calculate(order);
        PaymentResult paymentResult = paymentMethod.pay(totalPrice);
        if (paymentResult.isSuccess()) {
            changeOrderStatus(order, OrderStatus.PAID);
        }
        return paymentResult.isSuccess();
    }

    public void advanceStatus(Long id) {
        Order order = getOrder(id);
        OrderStatus nextStatus = order.getNextStatus();
        changeOrderStatus(order, nextStatus);
    }

    public void cancel(Long id) {
        Order order = getOrder(id);
        changeOrderStatus(order, OrderStatus.CANCELLED);
    }

    private void changeOrderStatus(Order order, OrderStatus nextStatus) {
        OrderStatus currentStatus = order.getStatus();
        order.changeState(nextStatus);
        repository.save(order);
        notifyObservers(order, currentStatus, nextStatus);
    }

    private Order getOrder(Long id) {
        return repository.findById(id).orElseThrow(IllegalArgumentException::new);
    }

    private void notifyObservers(Order order, OrderStatus oldStatus, OrderStatus newStatus) {
        for (OrderObserver observer : observers) {
            observer.onStatusChanged(order, oldStatus, newStatus);
        }
    }


}
