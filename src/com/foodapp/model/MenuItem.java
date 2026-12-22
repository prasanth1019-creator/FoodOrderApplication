package com.foodapp.model;

public class MenuItem {
    private int id;
    private String name;
    private int price;
    private boolean available;

    public MenuItem(int id, String name, int price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be more than 0");
        }
        this.id = id;
        this.name = name;
        this.price = price;
        this.available = true;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void showDetails() {
        System.out.println(id + " | " + name + " | Rs." + price + " | Available: " + available);
    }
}