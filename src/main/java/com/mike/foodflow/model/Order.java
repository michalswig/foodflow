package com.mike.foodflow.model;

import com.mike.foodflow.delivery.DeliveryMethod;
import com.mike.foodflow.discount.DiscountPolicy;
import com.mike.foodflow.enums.OrderStatus;
import com.mike.foodflow.state.NewState;
import com.mike.foodflow.state.OrderState;

import java.math.BigDecimal;
import java.util.List;

public class Order {

    private Long id;
    private final List<OrderItem> items;
    private final DiscountPolicy discountPolicy;
    private final DeliveryMethod deliveryMethod;
    private OrderState state;
    private OrderStatus status;

    public Order(List<OrderItem> items, DiscountPolicy discountPolicy, DeliveryMethod deliveryMethod) {
        this.items = List.copyOf(items);
        this.discountPolicy = discountPolicy;
        this.deliveryMethod = deliveryMethod;
        this.status = OrderStatus.NEW;
        this.state = new NewState();
    }

    public void assignId(Long id) {
        if (this.id == null && id != null) {
            this.id = id;
        } else {
            throw new IllegalStateException();
        }
    }

    public int getTotalWeight() {
        return items.stream()
                .mapToInt(i -> i.menuItem().getWeight() * i.quantity())
                .sum();
    }

    public BigDecimal getCheck() {
        return items.stream()
                .map(x -> x.menuItem().getPrice().multiply(BigDecimal.valueOf(x.quantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void setStatus(OrderStatus newStatus) {
        switch (this.status) {
            case NEW -> {
                if (newStatus == OrderStatus.PAID) {
                    this.status = OrderStatus.PAID;
                } else {
                    throw new IllegalStateException("Invalid status change");
                }
            }
            case PAID -> {
                if (newStatus == OrderStatus.IN_PREPARATION) {
                    this.status = OrderStatus.IN_PREPARATION;
                } else {
                    throw new IllegalStateException("Invalid status change");
                }
            }
            case IN_PREPARATION -> {
                if (newStatus == OrderStatus.IN_DELIVERY) {
                    this.status = OrderStatus.IN_DELIVERY;
                } else {
                    throw new IllegalStateException("Invalid status change");
                }
            }
            case IN_DELIVERY -> {
                if (newStatus == OrderStatus.DELIVERED) {
                    this.status = OrderStatus.DELIVERED;
                } else {
                    throw new IllegalStateException("Invalid status change");
                }
            }
            case DELIVERED, CANCELLED -> throw new IllegalStateException("Invalid status change");
        }
    }

    public void changeState(OrderStatus newStatus) {
        if (this.state.canTransitionTo(newStatus)) {
            this.state = this.state.nextState(newStatus);
            this.status = newStatus;
        } else {
            throw new IllegalStateException("Invalid status change");
        }
    }

    public OrderStatus getNextStatus() {
        return this.state.getNextStatus();
    }

    public OrderStatus getStatus() {
        return this.status;
    }

    public Long getId() {
        return this.id;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public DiscountPolicy getDiscountPolicy() {
        return discountPolicy;
    }

    public DeliveryMethod getDeliveryMethod() {
        return deliveryMethod;
    }

    public OrderState getState() {
        return state;
    }
}

