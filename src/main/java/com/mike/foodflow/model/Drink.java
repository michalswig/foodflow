package com.mike.foodflow.model;

import java.math.BigDecimal;

public class Drink extends SingleMenuItem {

    private final double volumeMl;

    public Drink(String name, BigDecimal basePrice, double volumeMl) {
        super(name, basePrice);
        this.volumeMl = volumeMl;
    }

    @Override
    public BigDecimal getPrice() {
        if(volumeMl > 500.0) return basePrice.multiply(BigDecimal.valueOf(1.2));
        else return basePrice;
    }

    @Override
    public String getDescription() {
        return name;
    }
}
