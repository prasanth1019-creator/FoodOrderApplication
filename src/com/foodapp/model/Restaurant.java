package com.foodapp.model;

import java.util.ArrayList;

public class Restaurant {
    private int id;
    private String name;
    private String city;
    private ArrayList<MenuItem> menu = new ArrayList<>();

    public Restaurant(int id, String name, String city) {
        this.id = id;
        this.name = name;
        this.city = city;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public void addMenuItem(MenuItem item) {
        if (findMenuItem(item.getId()) != null) {
            throw new IllegalArgumentException("Item id already exists");
        }
        menu.add(item);
    }

    public MenuItem findMenuItem(int itemId) {
        for (MenuItem item : menu) {
            if (item.getId() == itemId) {
                return item;
            }
        }
        return null;
    }

    public void showMenu() {
        System.out.println("--- " + name + " Menu ---");
        for (MenuItem item : menu) {
            item.showDetails();
        }
    }
}
