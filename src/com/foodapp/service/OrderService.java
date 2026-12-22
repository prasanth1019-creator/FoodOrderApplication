package com.foodapp.service;

import com.foodapp.model.Cart;
import com.foodapp.model.Customer;
import com.foodapp.model.DeliveryHero;
import com.foodapp.model.Order;
import com.foodapp.payment.Payment;

public interface OrderService {
    void addDeliveryHero(DeliveryHero hero);

    Order placeOrder(Cart cart, Payment payment);

    void startPreparing(int orderId);

    void sendForDelivery(int orderId);

    void completeDelivery(int orderId);

    void cancelOrder(int orderId, Customer customer);

    void showAllOrders();

    void showOrdersOf(Customer customer);

    void searchByAddress(String keyword);
}
