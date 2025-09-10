package org.redmoon.models;

import org.redmoon.enums.VehicleType;

public class Driver {
    private String id;
    private String name;
    private String phoneNumber;
    private String email;
    private VehicleType type;
    private String licenseNumber;
    private String model;
    private Location currentLocation;
    private boolean isAvailable;

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public VehicleType getType() {
        return type;
    }

    public void setType(VehicleType type) {
        this.type = type;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Location getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(Location currentLocation) {
        this.currentLocation = currentLocation;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    @Override
    public String toString() {
        return "Driver [id=" + id + ", name=" + name + ", phoneNumber=" + phoneNumber + ", email=" + email + ", type="
                + type + ", licenseNumber=" + licenseNumber + ", model=" + model + ", currentLocation="
                + currentLocation.toString() + ", isAvailable=" + isAvailable + "]";
    }
}
