package com.foodapp.model;

public class Customer extends User {
    private Address address;

    public Customer(int id, String name, String phone, String email,
                    String password, Address address) {
        super(id, name, phone, email, password);
        this.address = address;
    }

    public Address getAddress() {
        return address;
    }

    @Override
    public void showDetails() {
        super.showDetails();
        System.out.println("Address :");
        System.out.println(address.getText());
    }
}
