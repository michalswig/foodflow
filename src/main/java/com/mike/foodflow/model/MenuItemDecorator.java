package com.mike.foodflow.model;

public abstract class MenuItemDecorator extends MenuItem {
    private final MenuItem menuItem;

    public MenuItemDecorator(MenuItem menuItem) {
        this.menuItem = menuItem;
    }

    protected MenuItem getMenuItem() {
        return menuItem;
    }
}
