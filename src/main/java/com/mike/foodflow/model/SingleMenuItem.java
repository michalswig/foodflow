package com.mike.foodflow.model;

import java.math.BigDecimal;

public abstract class SingleMenuItem extends MenuItem {
    BigDecimal basePrice;
    String name;

    public SingleMenuItem(String name, BigDecimal basePrice) {
        this.name = name;
        this.basePrice = basePrice;
    }

}
