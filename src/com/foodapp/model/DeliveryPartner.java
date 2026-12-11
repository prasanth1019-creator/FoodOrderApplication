package com.foodapp.model;

public class DeliveryPartner extends User {
    private String vehicleNumber;
    private boolean available;

    public DeliveryPartner(int id, String name, String phone, String vehicleNumber) {
        super(id, name, phone);
        this.vehicleNumber = vehicleNumber;
        this.available = true;
    }

    public String getVehicleNumber() {

        return vehicleNumber;
    }

    public boolean isAvailable() {

        return available;
    }

    public void setAvailable(boolean available) {

        this.available = available;
    }

    @Override
    public void showDetails() {
        super.showDetails();
        System.out.println("Vehicle   : " + vehicleNumber);
        System.out.println("Available : " + available);
    }
}
