package com.foodapp.model;

import java.util.ArrayList;

public class Order {
    private int id;
    private Customer customer;
    private ArrayList<OrderItem> items;
    private int totalAmount;
    private Address deliveryAddress;
    private OrderStatus status;
    private DeliveryHero deliveryHero;

    public Order(int id, Cart cart) {
        this.id = id;
        this.customer = cart.getCustomer();
        this.items = new ArrayList<>(cart.getItems());
        this.totalAmount = cart.getTotal();
        this.deliveryAddress = cart.getDeliveryAddress();
        this.status = OrderStatus.PLACED;
    }

    public int getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public int getTotalAmount() {
        return totalAmount;
    }

    public Address getDeliveryAddress() {
        return deliveryAddress;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public DeliveryHero getDeliveryHero() {
        return deliveryHero;
    }

    public void setDeliveryHero(DeliveryHero deliveryHero) {
        this.deliveryHero = deliveryHero;
    }

    public void showDetails() {
        System.out.println("Order ID : " + id);
        System.out.println("Customer : " + customer.getName());
        for (OrderItem oi : items) {
            oi.showDetails();
        }
        System.out.println("Total    : Rs." + totalAmount);
        System.out.println("Status   : " + status);
        if (deliveryHero != null) {
            System.out.println("Delivery : " + deliveryHero.getName());
        }
        System.out.println("Address  :");
        System.out.println(deliveryAddress.getText());
    }
}
