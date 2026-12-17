package com.mike.foodflow.model;

import java.math.BigDecimal;

public abstract class MenuItem {
    public abstract  BigDecimal getPrice();
    public abstract  String getDescription();
    public abstract  int getWeight();
}
