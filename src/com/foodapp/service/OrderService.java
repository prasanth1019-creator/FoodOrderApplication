package com.foodapp.service;

import com.foodapp.model.Cart;
import com.foodapp.model.DeliveryPartner;
import com.foodapp.model.Order;
import com.foodapp.payment.Payment;

import java.util.ArrayList;
import java.util.HashMap;

public class OrderService {
    private HashMap<Integer, Order> orders = new HashMap<>();
    private ArrayList<DeliveryPartner> partners = new ArrayList<>();
    private int nextOrderId = 1001;

    public void addDeliveryPartner(DeliveryPartner partner) {

        partners.add(partner);
    }

    public Order placeOrder(Cart cart, Payment payment) {
        payment.pay(cart.getTotal());
        Order order = new Order(nextOrderId, cart);
        orders.put(nextOrderId, order);
        nextOrderId = nextOrderId + 1;
        System.out.println("Order placed. Order ID: " + order.getId());
        return order;
    }

    public Order getOrder(int orderId) {

        return orders.get(orderId);
    }

    public void startPreparing(int orderId) {
        Order order = findOrder(orderId);
        order.setStatus("PREPARING");
    }

    public void sendForDelivery(int orderId) {
        Order order = findOrder(orderId);
        for (DeliveryPartner p : partners) {
            if (p.isAvailable()) {
                p.setAvailable(false);
                order.setDeliveryPartner(p);
                order.setStatus("ON_THE_WAY");
                System.out.println("Order " + orderId + " assigned to " + p.getName());
                return;
            }
        }
        System.out.println("No delivery partner available");
    }

    public void completeDelivery(int orderId) {
        Order order = findOrder(orderId);
        if (order.getDeliveryPartner() == null) {
            throw new IllegalArgumentException("Order was not sent for delivery");
        }
        order.setStatus("DELIVERED");
        order.getDeliveryPartner().setAvailable(true);
        System.out.println("Order " + orderId + " delivered");
    }

    public void cancelOrder(int orderId) {
        Order order = findOrder(orderId);
        if (order.getStatus().equals("PLACED") || order.getStatus().equals("PREPARING")) {
            order.setStatus("CANCELLED");
            System.out.println("Order " + orderId + " cancelled");
        } else {
            System.out.println("Cannot cancel, current status: " + order.getStatus());
        }
    }

    public void showAllOrders() {
        System.out.println("--- All Orders ---");
        for (int id : orders.keySet()) {
            Order o = orders.get(id);
            System.out.println(o.getId() + " | " + o.getCustomer().getName()
                    + " | Rs." + o.getTotalAmount() + " | " + o.getStatus());
        }
    }

    private Order findOrder(int orderId) {
        Order order = orders.get(orderId);
        if (order == null) {
            throw new IllegalArgumentException("Order not found");
        }
        return order;
    }
}
