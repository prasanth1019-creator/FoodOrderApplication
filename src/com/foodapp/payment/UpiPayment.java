package com.foodapp.payment;

public class UpiPayment implements Payment {
    private String upiId;

    public UpiPayment(String upiId) {

        this.upiId = upiId;
    }

    public void pay(int amount) {

        System.out.println("Paid Rs." + amount + " using UPI (" + upiId + ")");
    }
}
