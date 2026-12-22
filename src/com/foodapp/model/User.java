package com.foodapp.model;

public class User {
    private int id;
    private String name;
    private String phone;
    private String email;
    private String password;

    public User(int id, String name, String phone, String email, String password) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.password = password;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public boolean checkPassword(String input) {
        return password.equals(input);
    }

    public void showDetails() {
        System.out.println("ID      : " + id);
        System.out.println("Name    : " + name);
        System.out.println("Phone   : " + phone);
        System.out.println("Email   : " + email);
    }
}
