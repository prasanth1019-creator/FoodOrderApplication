package com.foodapp.model;

public class Admin extends User {

    public Admin(int id, String name, String phone, String email, String password) {
        super(id, name, phone, email, password);
    }

    @Override
    public void showDetails() {
        System.out.println("Role    : Admin");
        super.showDetails();
    }
}
