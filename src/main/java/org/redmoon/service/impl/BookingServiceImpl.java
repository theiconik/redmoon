package org.redmoon.service.impl;

import java.util.Date;

import org.redmoon.service.BookingService;
import org.redmoon.enums.BookingStatus;
import org.redmoon.enums.VehicleType;
import org.redmoon.models.Booking;
import org.redmoon.models.Driver;
import org.redmoon.models.Location;
import org.redmoon.models.Rider;

public class BookingServiceImpl implements BookingService {
    @Override
    public Booking createBooking(Rider rider, Location pickupLocation, Location dropoffLocation,
            VehicleType vehicleType, double fare) {
        // Create a new booking
        Booking booking = new Booking();
        booking.setRiderId(rider.getId());
        booking.setPickupLocation(pickupLocation);
        booking.setDropoffLocation(dropoffLocation);
        booking.setVehicleType(vehicleType);
        booking.setBookingStatus(BookingStatus.PENDING);
        booking.setBookingTimestamp(new Date());
        booking.setFare(fare);

        // Add booking to rider history
        rider.getBookings().add(booking);
        System.out.println(" ✅ Booking created successfully with id: " + booking.getId());

        return booking;
    }

    @Override
    public Booking getBooking(Rider rider, String bookingId) {
        // Get booking from rider history
        return rider.getBookings().stream()
                .filter(booking -> booking.getId().equals(bookingId))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void cancelBooking(Rider rider, String bookingId) {
        // Cancel booking
        Booking booking = getBooking(rider, bookingId);
        if (booking.getBookingStatus().equals(BookingStatus.PENDING)) {
            booking.setBookingStatus(BookingStatus.CANCELLED);
            System.out.println(" ❌ Booking cancelled successfully with id: " + booking.getId());
        } else {
            System.out.println("⚠️ Booking is not pending, cannot be cancelled");
        }
    }

    @Override
    public void confirmBooking(Rider rider, String bookingId, Driver driver) {
        // Confirm booking
        Booking booking = getBooking(rider, bookingId);
        booking.setBookingStatus(BookingStatus.CONFIRMED);
        booking.setVehicleLicense(driver.getLicenseNumber());
        booking.setDriverId(driver.getId());
        System.out.println(" ✅ Booking confirmed successfully for booking id: " + booking.getId() + " with driver id: "
                + driver.getId() + " and vehicle license: " + driver.getLicenseNumber());
    }

    @Override
    public void completeBooking(Rider rider, String bookingId) {
        // Complete booking
        Booking booking = getBooking(rider, bookingId);
        booking.setBookingStatus(BookingStatus.COMPLETED);
        System.out.println(" ✅ Booking completed successfully for booking id: " + booking.getId());
    }
}
