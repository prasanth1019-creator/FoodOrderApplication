package com.foodapp.service;

import com.foodapp.model.Address;
import com.foodapp.model.Customer;
import com.foodapp.model.User;

public interface UserService {
    Customer register(String name, String phone, String email,
                      String password, Address address);

    User login(String email, String password);

    void addUser(User user);
}