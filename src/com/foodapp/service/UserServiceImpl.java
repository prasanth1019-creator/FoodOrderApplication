package com.foodapp.service;

import com.foodapp.model.Address;
import com.foodapp.model.Customer;
import com.foodapp.model.User;
import com.foodapp.util.Validator;

import java.util.HashMap;

public class UserServiceImpl implements UserService {
    private HashMap<String, User> users = new HashMap<>();   // key = email
    private int nextUserId = 1;

    @Override
    public Customer register(String name, String phone, String email,
                             String password, Address address) {
        if (name.isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }
        if (!Validator.isValidPhone(phone)) {
            throw new IllegalArgumentException("Invalid phone number");
        }
        if (!Validator.isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email");
        }
        if (!Validator.isValidPassword(password)) {
            throw new IllegalArgumentException(
                    "Password: min 8, with capital, small letter and number");
        }
        if (users.containsKey(email.toLowerCase())) {
            throw new IllegalArgumentException("Email already registered");
        }
        Customer customer = new Customer(nextUserId, name, phone, email, password, address);
        addUser(customer);
        return customer;
    }

    @Override
    public User login(String email, String password) {
        User user = users.get(email.toLowerCase());
        if (user == null || !user.checkPassword(password)) {
            throw new IllegalArgumentException("Wrong email or password");
        }
        return user;
    }

    @Override
    public void addUser(User user) {
        users.put(user.getEmail().toLowerCase(), user);
        nextUserId = nextUserId + 1;
    }
}
