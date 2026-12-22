package com.foodapp.service;

import com.foodapp.model.Cart;
import com.foodapp.model.Customer;
import com.foodapp.model.DeliveryHero;
import com.foodapp.model.Order;
import com.foodapp.model.OrderStatus;
import com.foodapp.payment.Payment;

import java.util.ArrayList;
import java.util.HashMap;

public class OrderServiceImpl implements OrderService {
    private HashMap<Integer, Order> orders = new HashMap<>();
    private ArrayList<DeliveryHero> heroes = new ArrayList<>();
    private int nextOrderId = 1001;

    @Override
    public void addDeliveryHero(DeliveryHero hero) {
        heroes.add(hero);
    }

    @Override
    public Order placeOrder(Cart cart, Payment payment) {
        if (cart.isEmpty()) {
            throw new IllegalArgumentException("Cart is empty");
        }
        payment.pay(cart.getTotal());
        Order order = new Order(nextOrderId, cart);
        orders.put(nextOrderId, order);
        nextOrderId = nextOrderId + 1;
        System.out.println("Order placed. Order ID: " + order.getId());
        return order;
    }

    @Override
    public void startPreparing(int orderId) {
        Order order = findOrder(orderId);
        checkStatus(order, OrderStatus.PLACED);
        order.setStatus(OrderStatus.PREPARING);
        System.out.println("Order " + orderId + " is preparing");
    }

    @Override
    public void sendForDelivery(int orderId) {
        Order order = findOrder(orderId);
        checkStatus(order, OrderStatus.PREPARING);
        for (DeliveryHero hero : heroes) {
            if (hero.isAvailable()) {
                hero.setAvailable(false);
                order.setDeliveryHero(hero);
                order.setStatus(OrderStatus.ON_THE_WAY);
                System.out.println("Order " + orderId + " assigned to " + hero.getName());
                return;
            }
        }
        System.out.println("No delivery hero available");
    }

    @Override
    public void completeDelivery(int orderId) {
        Order order = findOrder(orderId);
        checkStatus(order, OrderStatus.ON_THE_WAY);
        order.setStatus(OrderStatus.DELIVERED);
        order.getDeliveryHero().setAvailable(true);
        System.out.println("Order " + orderId + " delivered");
    }

    @Override
    public void cancelOrder(int orderId, Customer customer) {
        Order order = findOrder(orderId);
        if (order.getCustomer() != customer) {
            throw new IllegalArgumentException("This is not your order");
        }
        if (order.getStatus() != OrderStatus.PLACED
                && order.getStatus() != OrderStatus.PREPARING) {
            throw new IllegalArgumentException("Cannot cancel, status: " + order.getStatus());
        }
        order.setStatus(OrderStatus.CANCELLED);
        System.out.println("Order " + orderId + " cancelled");
    }

    @Override
    public void showAllOrders() {
        System.out.println("--- All Orders ---");
        for (Order o : orders.values()) {
            printLine(o);
        }
    }

    @Override
    public void showOrdersOf(Customer customer) {
        System.out.println("--- My Orders ---");
        for (Order o : orders.values()) {
            if (o.getCustomer() == customer) {
                printLine(o);
            }
        }
    }

    @Override
    public void searchByAddress(String keyword) {
        boolean found = false;
        for (Order o : orders.values()) {
            if (o.getDeliveryAddress().contains(keyword)) {
                o.showDetails();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No orders found for " + keyword);
        }
    }

    private void printLine(Order o) {
        System.out.println(o.getId() + " | " + o.getCustomer().getName()
                + " | Rs." + o.getTotalAmount() + " | " + o.getStatus());
    }

    private Order findOrder(int orderId) {
        Order order = orders.get(orderId);
        if (order == null) {
            throw new IllegalArgumentException("Order not found");
        }
        return order;
    }

    private void checkStatus(Order order, OrderStatus needed) {
        if (order.getStatus() != needed) {
            throw new IllegalArgumentException(
                    "Order status must be " + needed + ", now: " + order.getStatus());
        }
    }
}
