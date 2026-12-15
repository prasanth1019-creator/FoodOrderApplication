package com.foodapp.model;

public class Customer extends User {
    private String address;

    public Customer(int id, String name, String phone, String address) {
        super(id, name, phone);
        this.address = address;
    }

    public String getAddress() {

        return address;
    }


    public void setAddress(String address) {
        if (address == null || address.isEmpty()) {
            System.out.println("Invalid address");
        } else {
            this.address = address;
        }
    }

    @Override
    public void showDetails() {
        super.showDetails();
        System.out.println("Address : " + address);
    }
}
