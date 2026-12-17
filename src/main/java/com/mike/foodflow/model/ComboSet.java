package com.mike.foodflow.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class ComboSet extends MenuItem {
    private final List<MenuItem> menuList;

    public ComboSet(List<MenuItem> menuList) {
        this.menuList = menuList;
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal price = BigDecimal.ZERO;
        for (MenuItem menuItem : menuList) {
            price = price.add(menuItem.getPrice());
        }
        return price.multiply(BigDecimal.valueOf(0.85));
    }

    @Override
    public String getDescription() {
        List<String> dishes = new ArrayList<>();
        for (MenuItem menuItem : menuList) {
            dishes.add(menuItem.getDescription());
        }
        return String.join("\n", dishes);
    }

    @Override
    public int getWeight() {
        int result = 0;
        for (MenuItem menuItem : menuList) {
            result = result + menuItem.getWeight();
        }
        return result;
    }

}
