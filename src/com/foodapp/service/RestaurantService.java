package com.foodapp.service;

import com.foodapp.model.Restaurant;

public interface RestaurantService {
    void addRestaurant(Restaurant restaurant);

    Restaurant getRestaurant(int id);

    void showAllRestaurants();
}
