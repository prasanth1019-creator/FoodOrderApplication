package com.foodapp.service;

import com.foodapp.model.Restaurant;

import java.util.HashMap;

public class RestaurantServiceImpl implements RestaurantService {
    private HashMap<Integer, Restaurant> restaurants = new HashMap<>();

    @Override
    public void addRestaurant(Restaurant restaurant) {
        if (restaurants.containsKey(restaurant.getId())) {
            throw new IllegalArgumentException("Restaurant id already exists");
        }
        restaurants.put(restaurant.getId(), restaurant);
    }

    @Override
    public Restaurant getRestaurant(int id) {
        Restaurant restaurant = restaurants.get(id);
        if (restaurant == null) {
            throw new IllegalArgumentException("Restaurant not found");
        }
        return restaurant;
    }

    @Override
    public void showAllRestaurants() {
        System.out.println("--- All Restaurants ---");
        for (Restaurant r : restaurants.values()) {
            System.out.println(r.getId() + " | " + r.getName() + " | " + r.getCity());
        }
    }
}
