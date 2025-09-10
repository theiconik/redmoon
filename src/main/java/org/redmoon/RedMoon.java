package org.redmoon;

import java.util.Scanner;

import org.redmoon.enums.*;
import org.redmoon.models.*;
import org.redmoon.service.*;
import org.redmoon.service.impl.*;

import java.util.List;

public class RedMoon {
    private static BookingService bookingService = new BookingServiceImpl();
    private static DriverService driverService = new DriverServiceImpl();
    private static MatchingService matchingService = new RangeMatchingService(driverService);
    private static FareService fareService = new NormalFareService();
    private static Rider currentRider;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("🌙 Welcome to RedMoon Cab Booking System!");
        
        // Create a sample rider for demo
        createSampleRider();
        
        while (true) {
            showMenu();
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    bookRide();
                    break;
                case 2:
                    viewBookings();
                    break;
                case 3:
                    cancelBooking();
                    break;
                case 4:
                    viewAvailableDrivers();
                    break;
                case 5:
                    System.out.println("👋 Thank you for using RedMoon!");
                    return;
                default:
                    System.out.println("❌ Invalid choice. Please try again.");
            }
        }
    }
    
    private static void createSampleRider() {
        currentRider = new Rider();
        currentRider.setId("R001");
        currentRider.setName("Alice Johnson");
        currentRider.setPhoneNumber("9876543210");
        currentRider.setEmail("alice@example.com");
        System.out.println("📱 Logged in as: " + currentRider.getName());
    }
    
    private static void showMenu() {
        System.out.println("\n═══════════════════════════════════");
        System.out.println("🚗 RedMoon Cab Booking System");
        System.out.println("═══════════════════════════════════");
        System.out.println("1. 🚖 Book a Ride");
        System.out.println("2. 📋 View My Bookings");
        System.out.println("3. ❌ Cancel Booking");
        System.out.println("4. 🚗 View Available Drivers");
        System.out.println("5. 🚪 Exit");
        System.out.println("═══════════════════════════════════");
        System.out.print("Please select an option (1-5): ");
    }
    
    private static void bookRide() {
        System.out.println("\n🚖 Book a New Ride");
        System.out.println("──────────────────────");
        
        // Get pickup location
        System.out.println("📍 Enter pickup location:");
        System.out.print("Latitude: ");
        double pickupLat = getDoubleInput();
        System.out.print("Longitude: ");
        double pickupLon = getDoubleInput();
        
        Location pickupLocation = new Location();
        pickupLocation.setLatitude(pickupLat);
        pickupLocation.setLongitude(pickupLon);
        
        // Get dropoff location
        System.out.println("🎯 Enter dropoff location:");
        System.out.print("Latitude: ");
        double dropoffLat = getDoubleInput();
        System.out.print("Longitude: ");
        double dropoffLon = getDoubleInput();
        
        Location dropoffLocation = new Location();
        dropoffLocation.setLatitude(dropoffLat);
        dropoffLocation.setLongitude(dropoffLon);
        
        // Select vehicle type
        System.out.println("🚗 Select vehicle type:");
        System.out.println("1. CAR");
        System.out.println("2. MOTORCYCLE");
        System.out.println("3. AUTO");
        System.out.print("Choice (1-3): ");
        
        VehicleType vehicleType = null;
        int vehicleChoice = getIntInput();
        switch (vehicleChoice) {
            case 1: vehicleType = VehicleType.CAR; break;
            case 2: vehicleType = VehicleType.MOTORCYCLE; break;
            case 3: vehicleType = VehicleType.AUTO; break;
            default:
                System.out.println("❌ Invalid vehicle type. Defaulting to CAR.");
                vehicleType = VehicleType.CAR;
        }
        
        // Calculate fare
        double fare = fareService.calculateFare(pickupLocation, dropoffLocation, vehicleType);
        System.out.println("💰 Estimated fare: ₹" + String.format("%.2f", fare));

        System.out.println("Do you want to proceed with the booking? (y/n)");
        String proceed = scanner.nextLine();
        if (proceed.equalsIgnoreCase("n")) {
            System.out.println("Cancelled.");
            return;
        }

        // Create booking
        Booking booking = bookingService.createBooking(currentRider, pickupLocation, dropoffLocation, vehicleType, fare);

        // Add a delay and giving user time to cancel if they want to, although we have a driver
        System.out.println("Press Ctrl+C to cancel the booking...");
        System.out.println("Please wait while we are finding a driver for you...");
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            bookingService.cancelBooking(currentRider, booking.getId());
            System.out.println("Booking cancelled.");
            return;
        }

        // Find driver
        Driver driver = matchingService.matchDriver(pickupLocation, vehicleType);
        if (driver == null) {
            System.out.println("😔 Sorry, no drivers available for your location and vehicle type.");
            bookingService.cancelBooking(currentRider, booking.getId());
            System.out.println("Booking cancelled.");
            return;
        }
        
        // Confirm booking with driver
        bookingService.confirmBooking(currentRider, booking.getId(), driver);
        
        System.out.println("🎉 Ride booked successfully!");
        System.out.println("🚗 Driver: " + driver.getName());
        System.out.println("📋 Booking ID: " + booking.getId());
    }
    
    private static void viewBookings() {
        System.out.println("\n📋 Your Bookings");
        System.out.println("─────────────────");
        
        if (currentRider.getBookings().isEmpty()) {
            System.out.println("📭 No bookings found.");
            return;
        }
        
        for (int i = 0; i < currentRider.getBookings().size(); i++) {
            Booking booking = currentRider.getBookings().get(i);
            System.out.println((i + 1) + ". " + formatBooking(booking));
        }
    }
    
    private static void cancelBooking() {
        System.out.println("\n❌ Cancel Booking");
        System.out.println("──────────────────");
        
        if (currentRider.getBookings().isEmpty()) {
            System.out.println("📭 No bookings to cancel.");
            return;
        }
        
        viewBookings();
        System.out.print("Enter booking number to cancel: ");
        int bookingIndex = getIntInput() - 1;
        
        if (bookingIndex >= 0 && bookingIndex < currentRider.getBookings().size()) {
            Booking booking = currentRider.getBookings().get(bookingIndex);
            bookingService.cancelBooking(currentRider, booking.getId());
        } else {
            System.out.println("❌ Invalid booking number.");
        }
    }
    
    private static void viewAvailableDrivers() {
        System.out.println("\n🚗 Available Drivers");
        System.out.println("────────────────────");
        
        List<Driver> availableDrivers = driverService.getAvailableDrivers();
        if (availableDrivers.isEmpty()) {
            System.out.println("😔 No drivers are currently available.");
            return;
        }
        
        System.out.println("Total Available Drivers: " + availableDrivers.size());
        System.out.println();
        
        // Group by vehicle type for better display
        for (VehicleType vehicleType : VehicleType.values()) {
            List<Driver> driversOfType = availableDrivers.stream()
                    .filter(driver -> driver.getType() == vehicleType)
                    .collect(java.util.stream.Collectors.toList());
                    
            if (!driversOfType.isEmpty()) {
                System.out.println("🚗 " + vehicleType + " Drivers (" + driversOfType.size() + "):");
                System.out.println("─".repeat(30));
                
                for (Driver driver : driversOfType) {
                    System.out.printf("  ID: %s | Name: %s | Phone: %s | Model: %s | License: %s%n",
                        driver.getId(), driver.getName(), driver.getPhoneNumber(), 
                        driver.getModel(), driver.getLicenseNumber());
                    System.out.printf("  Location: (%.4f, %.4f)%n%n",
                        driver.getCurrentLocation().getLatitude(),
                        driver.getCurrentLocation().getLongitude());
                }
            }
        }
    }
    
    private static String formatBooking(Booking booking) {
        return String.format("ID: %s | Status: %s | Vehicle: %s | Fare: ₹%.2f", 
                            booking.getId().substring(0, 8) + "...", 
                            booking.getBookingStatus(), 
                            booking.getVehicleType(), 
                            booking.getFare());
    }
    
    private static int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("❌ Please enter a valid number: ");
            }
        }
    }
    
    private static double getDoubleInput() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("❌ Please enter a valid number: ");
            }
        }
    }
}