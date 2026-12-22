package com.foodapp.payment;

import com.foodapp.util.Validator;

public class UpiPayment implements Payment {
    private String upiId;

    public UpiPayment(String upiId) {
        if (!Validator.isValidUpi(upiId)) {
            throw new IllegalArgumentException("Invalid UPI id");
        }
        this.upiId = upiId;
    }

    @Override
    public void pay(int amount) {
        System.out.println("Paid Rs." + amount + " using UPI (" + upiId + ")");
    }
}
