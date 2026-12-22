package com.foodapp.payment;

public class CashPayment implements Payment {

    @Override
    public void pay(int amount) {
        System.out.println("Rs." + amount + " will be paid in cash on delivery");
    }
}
