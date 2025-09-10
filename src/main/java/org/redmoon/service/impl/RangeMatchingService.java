package org.redmoon.service.impl;

import java.util.List;

import org.redmoon.enums.VehicleType;
import org.redmoon.models.Driver;
import org.redmoon.models.Location;
import org.redmoon.service.DriverService;
import org.redmoon.service.MatchingService;

public class RangeMatchingService implements MatchingService {
    private DriverService driverService;
    private static final double MATCHING_RANGE = 5.0; // km radius
    
    public RangeMatchingService(DriverService driverService) {
        this.driverService = driverService;
    }
    
    @Override
    public Driver matchDriver(Location pickupLocation, VehicleType vehicleType) {
        // Get available drivers of the requested vehicle type
        List<Driver> availableDrivers = driverService.getAvailableDrivers();
        
        // Match driver based on range and vehicle type
        for (Driver driver : availableDrivers) {
            if (driver.getType() == vehicleType && 
                isWithinRange(pickupLocation, driver.getCurrentLocation())) {
                return driver;
            }
        }
        return null;
    }
    
    private boolean isWithinRange(Location pickup, Location driverLocation) {
        // Simple distance calculation (not exact but sufficient for demo)
        double latDiff = Math.abs(pickup.getLatitude() - driverLocation.getLatitude());
        double lonDiff = Math.abs(pickup.getLongitude() - driverLocation.getLongitude());
        double distance = Math.sqrt(latDiff * latDiff + lonDiff * lonDiff) * 111; // Rough km conversion
        return distance <= MATCHING_RANGE;
    }
}
