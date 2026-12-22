package com.foodapp.model;

import java.util.ArrayList;

public class Cart {
    private Customer customer;
    private ArrayList<OrderItem> items = new ArrayList<>();
    private Discount discount;          // mudhalla null
    private Address deliveryAddress;

    public Cart(Customer customer) {
        this.customer = customer;
        this.deliveryAddress = customer.getAddress();
    }

    public Customer getCustomer() {
        return customer;
    }

    public ArrayList<OrderItem> getItems() {
        return items;
    }

    public Address getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(Address deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public void applyDiscount(Discount discount) {
        this.discount = discount;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void addItem(MenuItem menuItem, int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
        if (!menuItem.isAvailable()) {
            throw new IllegalArgumentException("Item is not available");
        }
        items.add(new OrderItem(menuItem, quantity));
    }

    public int getSubTotal() {
        int total = 0;
        for (OrderItem oi : items) {
            total = total + oi.getTotal();
        }
        return total;
    }

    public int getDiscountAmount() {
        if (discount == null) {
            return 0;
        }
        return discount.calculate(getSubTotal());
    }

    public int getTotal() {
        return getSubTotal() - getDiscountAmount();
    }

    public void showCart() {
        System.out.println("--- " + customer.getName() + "'s Cart ---");
        for (OrderItem oi : items) {
            oi.showDetails();
        }
        System.out.println("Sub total : Rs." + getSubTotal());
        System.out.println("Discount  : Rs." + getDiscountAmount());
        System.out.println("Total     : Rs." + getTotal());
        System.out.println("Deliver to:");
        System.out.println(deliveryAddress.getText());
    }
}
