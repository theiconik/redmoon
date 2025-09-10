package org.redmoon.models;

import java.util.Date;
import java.util.UUID;

import org.redmoon.enums.BookingStatus;
import org.redmoon.enums.VehicleType;

public class Booking {
    private String id;
    private String riderId;
    private String driverId;
    private String vehicleLicense;
    private VehicleType vehicleType;
    private Date bookingTimestamp;
    private BookingStatus bookingStatus;
    private Location pickupLocation;
    private Location dropoffLocation;
    private double fare;

    public Booking() {
        this.id = UUID.randomUUID().toString();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getRiderId() {
        return riderId;
    }

    public void setRiderId(String riderId) {
        this.riderId = riderId;
    }

    public String getDriverId() {
        return driverId;
    }

    public void setDriverId(String driverId) {
        this.driverId = driverId;
    }

    public String getVehicleLicense() {
        return vehicleLicense;
    }

    public void setVehicleLicense(String vehicleLicense) {
        this.vehicleLicense = vehicleLicense;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public Date getBookingTimestamp() {
        return bookingTimestamp;
    }

    public void setBookingTimestamp(Date bookingTimestamp) {
        this.bookingTimestamp = bookingTimestamp;
    }

    public BookingStatus getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(BookingStatus bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    public Location getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(Location pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public Location getDropoffLocation() {
        return dropoffLocation;
    }

    public void setDropoffLocation(Location dropoffLocation) {
        this.dropoffLocation = dropoffLocation;
    }

    public double getFare() {
        return fare;
    }

    public void setFare(double fare) {
        this.fare = fare;
    }

    @Override
    public String toString() {
        return "Booking [id=" + id + ", riderId=" + riderId + ", vehicleLicense=" + vehicleLicense + ", bookingTimestamp="
                + bookingTimestamp + ", bookingStatus=" + bookingStatus + ", pickupLocation=" + pickupLocation
                + ", dropoffLocation=" + dropoffLocation + ", fare=" + fare + "]";
    }
}
