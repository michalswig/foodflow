package com.mike.foodflow.model;

import java.math.BigDecimal;

public class Order {
    private final BigDecimal check;

    public Order(BigDecimal check) {
        this.check = check;
    }

    public BigDecimal getCheck() {
        return check;
    }
}
