package org.redmoon.service.impl;

import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

import org.redmoon.enums.VehicleType;
import org.redmoon.models.Driver;
import org.redmoon.models.Location;
import org.redmoon.service.DriverService;

public class DriverServiceImpl implements DriverService {
    private List<Driver> drivers = new ArrayList<>();
    
    public DriverServiceImpl() {
        initializeDrivers();
    }
    
    private void initializeDrivers() {
        // Car drivers
        Driver driver1 = new Driver();
        driver1.setId("D001");
        driver1.setName("John Doe");
        driver1.setPhoneNumber("9876543210");
        driver1.setEmail("john.doe@example.com");
        driver1.setType(VehicleType.CAR);
        driver1.setLicenseNumber("CAR123");
        driver1.setModel("Toyota Camry");
        driver1.setAvailable(true);
        Location loc1 = new Location();
        loc1.setLatitude(12.9716);
        loc1.setLongitude(77.5946);
        driver1.setCurrentLocation(loc1);
        
        Driver driver2 = new Driver();
        driver2.setId("D002");
        driver2.setName("Mike Johnson");
        driver2.setPhoneNumber("9876543211");
        driver2.setEmail("mike.johnson@example.com");
        driver2.setType(VehicleType.CAR);
        driver2.setLicenseNumber("CAR456");
        driver2.setModel("Honda Civic");
        driver2.setAvailable(false); // Not available
        Location loc2 = new Location();
        loc2.setLatitude(12.9800);
        loc2.setLongitude(77.6000);
        driver2.setCurrentLocation(loc2);
        
        // Motorcycle drivers
        Driver driver3 = new Driver();
        driver3.setId("D003");
        driver3.setName("Jane Smith");
        driver3.setPhoneNumber("9876543212");
        driver3.setEmail("jane.smith@example.com");
        driver3.setType(VehicleType.MOTORCYCLE);
        driver3.setLicenseNumber("BIKE456");
        driver3.setModel("Honda CBR");
        driver3.setAvailable(true);
        Location loc3 = new Location();
        loc3.setLatitude(12.9716);
        loc3.setLongitude(77.5946);
        driver3.setCurrentLocation(loc3);
        
        Driver driver4 = new Driver();
        driver4.setId("D004");
        driver4.setName("Sarah Wilson");
        driver4.setPhoneNumber("9876543213");
        driver4.setEmail("sarah.wilson@example.com");
        driver4.setType(VehicleType.MOTORCYCLE);
        driver4.setLicenseNumber("BIKE789");
        driver4.setModel("Yamaha R15");
        driver4.setAvailable(true);
        Location loc4 = new Location();
        loc4.setLatitude(12.9650);
        loc4.setLongitude(77.5900);
        driver4.setCurrentLocation(loc4);
        
        // Auto drivers
        Driver driver5 = new Driver();
        driver5.setId("D005");
        driver5.setName("Bob Wilson");
        driver5.setPhoneNumber("9876543214");
        driver5.setEmail("bob.wilson@example.com");
        driver5.setType(VehicleType.AUTO);
        driver5.setLicenseNumber("AUTO789");
        driver5.setModel("Bajaj Auto");
        driver5.setAvailable(true);
        Location loc5 = new Location();
        loc5.setLatitude(12.9716);
        loc5.setLongitude(77.5946);
        driver5.setCurrentLocation(loc5);
        
        Driver driver6 = new Driver();
        driver6.setId("D006");
        driver6.setName("David Brown");
        driver6.setPhoneNumber("9876543215");
        driver6.setEmail("david.brown@example.com");
        driver6.setType(VehicleType.AUTO);
        driver6.setLicenseNumber("AUTO456");
        driver6.setModel("Mahindra Auto");
        driver6.setAvailable(true);
        Location loc6 = new Location();
        loc6.setLatitude(12.9780);
        loc6.setLongitude(77.5980);
        driver6.setCurrentLocation(loc6);
        
        drivers.add(driver1);
        drivers.add(driver2);
        drivers.add(driver3);
        drivers.add(driver4);
        drivers.add(driver5);
        drivers.add(driver6);
    }
    
    @Override
    public List<Driver> getAllDrivers() {
        return new ArrayList<>(drivers);
    }
    
    @Override
    public List<Driver> getAvailableDrivers() {
        return drivers.stream()
                .filter(Driver::isAvailable)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Driver> getDriversByVehicleType(VehicleType vehicleType) {
        return drivers.stream()
                .filter(driver -> driver.getType() == vehicleType)
                .collect(Collectors.toList());
    }
    
    @Override
    public Driver getDriverById(String driverId) {
        return drivers.stream()
                .filter(driver -> driver.getId().equals(driverId))
                .findFirst()
                .orElse(null);
    }
}
