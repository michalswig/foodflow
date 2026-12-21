package com.mike.foodflow.model;

import java.math.BigDecimal;

public class ExtraCheese extends MenuItemDecorator {

    public ExtraCheese(MenuItem menuItem) {
        super(menuItem);
    }

    @Override
    public BigDecimal getPrice() {
        return getMenuItem().getPrice().add(BigDecimal.valueOf(5));
    }

    @Override
    public String getDescription() {
        return getMenuItem().getDescription() + " with extra cheese";
    }

    @Override
    public int getWeight() {
        return getMenuItem().getWeight() + 50;
    }
}
