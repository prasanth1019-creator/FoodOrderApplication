package com.foodapp.model;

public class Discount {
    private String code;
    private int percent;
    private int minimumAmount;

    public Discount(String code, int percent, int minimumAmount) {
        this.code = code;
        this.percent = percent;
        this.minimumAmount = minimumAmount;
    }

    public String getCode() {
        return code;
    }

    public int calculate(int amount) {
        if (amount < minimumAmount) {
            return 0;
        }
        return amount * percent / 100;
    }

    public String getDescription() {
        return code + " - " + percent + "% off (minimum Rs." + minimumAmount + ")";
    }
}
