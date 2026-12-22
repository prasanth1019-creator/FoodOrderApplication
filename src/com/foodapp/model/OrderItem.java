package com.foodapp.model;

public class OrderItem {
    private MenuItem menuItem;
    private int quantity;

    public OrderItem(MenuItem menuItem, int quantity) {
        this.menuItem = menuItem;
        this.quantity = quantity;
    }

    public int getTotal() {
        return menuItem.getPrice() * quantity;
    }

    public void showDetails() {
        System.out.println(menuItem.getName() + " x " + quantity + " = Rs." + getTotal());
    }
}
