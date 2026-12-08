package com.mike.foodflow.model;

import java.math.BigDecimal;

public class Dish extends SingleMenuItem {

    private final boolean isVegetarian;

    public Dish(String name, BigDecimal basePrice, boolean isVegetarian) {
        super(name, basePrice);
        this.isVegetarian = isVegetarian;
    }

    @Override
    public BigDecimal getPrice() {
        return basePrice;
    }

    @Override
    public String getDescription() {
        return name;
    }
}
