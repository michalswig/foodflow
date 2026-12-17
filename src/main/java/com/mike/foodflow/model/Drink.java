package com.mike.foodflow.model;

import java.math.BigDecimal;

public class Drink extends SingleMenuItem {

    private final double volumeMl;

    public Drink(String name, BigDecimal basePrice, double volumeMl, int weight) {
        super(name, basePrice, weight);
        this.volumeMl = volumeMl;
    }

    @Override
    public BigDecimal getPrice() {
        if(volumeMl > 500.0) return getBasePrice().multiply(BigDecimal.valueOf(1.2));
        else return getBasePrice();
    }

    @Override
    public String getDescription() {
        return getName();
    }
}
