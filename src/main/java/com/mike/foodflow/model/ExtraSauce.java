package com.mike.foodflow.model;

import java.math.BigDecimal;

public class ExtraSauce extends MenuItemDecorator {

    public ExtraSauce(MenuItem menuItem) {
        super(menuItem);
    }

    @Override
    public BigDecimal getPrice() {
        return getMenuItem().getPrice().add(BigDecimal.valueOf(3));
    }

    @Override
    public String getDescription() {
        return getMenuItem().getDescription() + " with extra sauce";
    }

    @Override
    public int getWeight() {
        return getMenuItem().getWeight() + 30;
    }
}
