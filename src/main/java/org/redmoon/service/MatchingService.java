package org.redmoon.service;

import org.redmoon.enums.VehicleType;
import org.redmoon.models.Driver;
import org.redmoon.models.Location;

public interface MatchingService {
    Driver matchDriver(Location pickupLocation, VehicleType vehicleType);
}
