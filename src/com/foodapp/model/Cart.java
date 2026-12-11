package com.foodapp.model;

import java.util.ArrayList;

public class Cart {
    private Customer customer;
    private ArrayList<OrderItem> items = new ArrayList<>();

    public Cart(Customer customer) {

        this.customer = customer;
    }

    public Customer getCustomer() {

        return customer;
    }

    public ArrayList<OrderItem> getItems() {

        return items;
    }

    public void addItem(MenuItem menuItem, int quantity) {
        OrderItem orderItem = new OrderItem(menuItem, quantity);
        items.add(orderItem);
    }

    public int getTotal() {
        int total = 0;
        for (OrderItem oi : items) {
            total = total + oi.getTotal();
        }
        return total;
    }

    public void showCart() {
        System.out.println("--- " + customer.getName() + "'s Cart ---");
        for (OrderItem oi : items) {
            oi.showDetails();
        }
        System.out.println("Total : Rs." + getTotal());
    }
}
