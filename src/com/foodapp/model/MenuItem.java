package com.foodapp.model;

public class MenuItem {
    private int id;
    private String name;
    private int price;
    private boolean available;

    public MenuItem(int id, String name, int price) {
        this.id = id;
        this.name = name;
        if (price < 0) {
            price = 0;
        }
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

    public void setPrice(int price) {
        if (price > 0) {
            this.price = price;
        } else {
            System.out.println("Price must be more than 0");
        }
    }

    public void setAvailable(boolean available) {

        this.available = available;
    }

    public void showDetails() {
        System.out.println(id + " | " + name + " | Rs." + price + " | Available: " + available);

    }
}

