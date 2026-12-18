package com.foodapp.model;

public class User {
    private int id;
    private String name;
    private String phone;

    public User(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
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

    public void setPhone(String phone) {
        if (phone == null || phone.isEmpty()) {
            System.out.println("Invalid phone");
        } else {
            this.phone = phone;
        }
    }

    public void showDetails() {
        System.out.println("ID    : " + id);
        System.out.println("Name  : " + name);
        System.out.println("Phone : " + phone);
    }
}
