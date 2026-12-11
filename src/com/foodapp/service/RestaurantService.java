package com.foodapp.service;

import com.foodapp.model.Restaurant;

import java.util.HashMap;

public class RestaurantService {
    private HashMap<Integer, Restaurant> restaurants = new HashMap<>();

    public void addRestaurant(Restaurant restaurant) {
        restaurants.put(restaurant.getId(), restaurant);
    }

    public Restaurant getRestaurant(int id) {
        return restaurants.get(id);
    }

    public void showAllRestaurants() {
        System.out.println("--- All Restaurants ---");
        for (int id : restaurants.keySet()) {
            Restaurant r = restaurants.get(id);
            System.out.println(r.getId() + " | " + r.getName() + " | " + r.getCity());
        }
    }
}
