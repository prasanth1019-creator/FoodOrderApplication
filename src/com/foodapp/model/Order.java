package com.foodapp.model;

import java.util.ArrayList;

public class Order {
    private int id;
    private Customer customer;
    private ArrayList<OrderItem> items;
    private int totalAmount;
    private String status;
    private DeliveryPartner deliveryPartner;

    public Order(int id, Cart cart) {
        this.id = id;
        this.customer = cart.getCustomer();
        this.items = new ArrayList<>(cart.getItems());
        this.totalAmount = cart.getTotal();
        this.status = "PLACED";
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

    public String getStatus() {

        return status;
    }

    public void setStatus(String status) {

        this.status = status;
    }

    public DeliveryPartner getDeliveryPartner() {

        return deliveryPartner;
    }

    public void setDeliveryPartner(DeliveryPartner deliveryPartner) {

        this.deliveryPartner = deliveryPartner;
    }

    public void showDetails() {
        System.out.println("Order ID : " + id);
        System.out.println("Customer : " + customer.getName());
        for (OrderItem oi : items) {
            oi.showDetails();
        }
        System.out.println("Total    : Rs." + totalAmount);
        System.out.println("Status   : " + status);
        if (deliveryPartner != null) {
            System.out.println("Partner  : " + deliveryPartner.getName());
        }
    }
}
