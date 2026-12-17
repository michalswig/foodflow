package com.mike.foodflow.model;

import java.math.BigDecimal;

public abstract class SingleMenuItem extends MenuItem {
    private final BigDecimal basePrice;
    private final String name;
    private final int weight;

    public SingleMenuItem(String name, BigDecimal basePrice, int weight) {
        this.name = name;
        this.basePrice = basePrice;
        this.weight = weight;
    }

    @Override
    public int getWeight() {
        return weight;
    }

    public BigDecimal getBasePrice() {
        return basePrice;
    }

    public String getName() {
        return name;
    }
}
