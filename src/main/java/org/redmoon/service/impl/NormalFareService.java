package org.redmoon.service.impl;

import org.redmoon.enums.VehicleType;
import org.redmoon.models.Location;
import org.redmoon.service.FareService;

public class NormalFareService implements FareService {
    @Override
    public double calculateFare(Location pickupLocation, Location dropoffLocation, VehicleType vehicleType) {
        // Calculate fair based on distance and vehicle type
        switch (vehicleType) {
            case CAR:
                return 10 + (10 * (dropoffLocation.getLatitude() - pickupLocation.getLatitude())
                        * (dropoffLocation.getLongitude() - pickupLocation.getLongitude()));
            case MOTORCYCLE:
                return 5 + (5 * (dropoffLocation.getLatitude() - pickupLocation.getLatitude())
                        * (dropoffLocation.getLongitude() - pickupLocation.getLongitude()));
            case AUTO:
                return 7 + (7 * (dropoffLocation.getLatitude() - pickupLocation.getLatitude())
                        * (dropoffLocation.getLongitude() - pickupLocation.getLongitude()));
            default:
                return 0;
        }
    }
}
