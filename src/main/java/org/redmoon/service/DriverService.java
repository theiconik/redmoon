package org.redmoon.service;

import java.util.List;

import org.redmoon.enums.VehicleType;
import org.redmoon.models.Driver;

public interface DriverService {
    List<Driver> getAllDrivers();
    List<Driver> getAvailableDrivers();
    List<Driver> getDriversByVehicleType(VehicleType vehicleType);
    Driver getDriverById(String driverId);
}
