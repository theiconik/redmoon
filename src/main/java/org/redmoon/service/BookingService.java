package org.redmoon.service;

import org.redmoon.models.Booking;
import org.redmoon.models.Driver;
import org.redmoon.models.Location;
import org.redmoon.models.Rider;
import org.redmoon.enums.VehicleType;

public interface BookingService {
    Booking createBooking(Rider rider, Location pickupLocation, Location dropoffLocation,
            VehicleType vehicleType, double fare);
    Booking getBooking(Rider rider, String bookingId);
    void cancelBooking(Rider rider, String bookingId);
    void confirmBooking(Rider rider, String bookingId, Driver driver);
    void completeBooking(Rider rider, String bookingId);
}