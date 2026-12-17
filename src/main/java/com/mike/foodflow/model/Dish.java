package com.mike.foodflow.model;

import java.math.BigDecimal;

public class Dish extends SingleMenuItem {

    private final boolean isVegetarian;

    public Dish(String name, BigDecimal basePrice, boolean isVegetarian, int weight) {
        super(name, basePrice, weight);
        this.isVegetarian = isVegetarian;
    }

    public boolean isVegetarian() {
        return isVegetarian;
    }

    @Override
    public BigDecimal getPrice() {
        return getBasePrice();
    }

    @Override
    public String getDescription() {
        return getName();
    }

}
