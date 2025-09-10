package org.redmoon.service;

import org.redmoon.enums.VehicleType;
import org.redmoon.models.Location;


public interface FareService {
    double calculateFare(Location pickupLocation, Location dropoffLocation, VehicleType vehicleType);
}
