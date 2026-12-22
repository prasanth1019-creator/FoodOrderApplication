package com.foodapp.model;

public class Address {
    private String text;

    public Address(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public boolean contains(String keyword) {
        return text.toLowerCase().contains(keyword.toLowerCase());
    }
}
