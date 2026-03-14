package com.uber;

import java.util.Scanner;

import com.uber.model.*;
import com.uber.service.*;

public class Main {

    private static RiderService riderService = new RiderService();
    private static DriverService driverService = new DriverService();
    private static TripService tripService = new TripService();

    private static Trip currentTrip = null;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n=========== UBER RIDE SHARING SYSTEM ===========");
            System.out.println("1. Register Rider");
            System.out.println("2. Register Driver");
            System.out.println("3. Update Rider Location");
            System.out.println("4. Update Driver Location");
            System.out.println("5. Book Ride");
            System.out.println("6. End Ride");
            System.out.println("7. View All Trips");
            System.out.println("8. View Rider Trip History");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

            case 1:
                registerRider(sc);
                break;

            case 2:
                registerDriver(sc);
                break;

            case 3:
                updateRiderLocation(sc);
                break;

            case 4:
                updateDriverLocation(sc);
                break;

            case 5:
                bookRide(sc);
                break;

            case 6:
                endRide();
                break;

            case 7:
                viewAllTrips();
                break;
            case 8:
                viewRiderHistory(sc);
                break;
            case 9:
                System.out.println("Thank you for using Uber System!");
                break;

            default:
                System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 8);

        sc.close();
    }

    // ========== MENU METHODS ==========

    private static void registerRider(Scanner sc) {
        System.out.print("Enter Rider ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Rider Name: ");
        String name = sc.nextLine();

        System.out.print("Enter location X: ");
        double x = sc.nextDouble();

        System.out.print("Enter location Y: ");
        double y = sc.nextDouble();

        Rider rider = new Rider(id, name, new Location(x, y));
        riderService.registerRider(rider);
        System.out.println("Rider registered successfully!");
    }

    private static void registerDriver(Scanner sc) {
        System.out.print("Enter Driver ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Driver Name: ");
        String name = sc.nextLine();

        System.out.print("Enter location X: ");
        double x = sc.nextDouble();

        System.out.print("Enter location Y: ");
        double y = sc.nextDouble();

        Driver driver = new Driver(id, name, new Location(x, y));
        driverService.registerDriver(driver);
        System.out.println("Driver registered successfully!");
    }

    private static void updateRiderLocation(Scanner sc) {
        System.out.print("Enter Rider ID: ");
        int id = sc.nextInt();

        System.out.print("Enter new X: ");
        double x = sc.nextDouble();

        System.out.print("Enter new Y: ");
        double y = sc.nextDouble();

        riderService.updateLocation(id, new Location(x, y));
        System.out.println("Rider location updated.");
    }

    private static void updateDriverLocation(Scanner sc) {
        System.out.print("Enter Driver ID: ");
        int id = sc.nextInt();

        System.out.print("Enter new X: ");
        double x = sc.nextDouble();

        System.out.print("Enter new Y: ");
        double y = sc.nextDouble();

        driverService.updateLocation(id, new Location(x, y));
        System.out.println("Driver location updated.");
    }

    private static void bookRide(Scanner sc) {
        System.out.print("Enter Rider ID: ");
        int riderId = sc.nextInt();

        Rider rider = riderService.getRider(riderId);
        if (rider == null) {
            System.out.println("Rider not found!");
            return;
        }

        System.out.print("Enter Destination X: ");
        double dx = sc.nextDouble();

        System.out.print("Enter Destination Y: ");
        double dy = sc.nextDouble();

        currentTrip = tripService.bookRide(rider, new Location(dx, dy));

        if (currentTrip != null) {
            System.out.println("Ride Booked Successfully!");
            System.out.println("Driver Assigned: " + currentTrip.getDriver().getName());
            System.out.println("Fare: ₹" + currentTrip.getFare());
        }
    }

    private static void endRide() {
        if (currentTrip == null) {
            System.out.println("No active trip!");
            return;
        }

        tripService.endTrip(currentTrip);
        System.out.println("Ride Ended Successfully! Total Fare: ₹" + currentTrip.getFare());

        currentTrip = null; // reset current ride
    }

    private static void viewAllTrips() {
        System.out.println("Trip listing is currently supported inside TripDAO. You may add getAllTrips() in service layer if needed.");
        System.out.println("Add enhancements if required.");
    }
    
    private static void viewRiderHistory(Scanner sc) {
        System.out.print("Enter Rider ID: ");
        int riderId = sc.nextInt();

        var trips = tripService.getTripsByRider(riderId);

        if (trips.isEmpty()) {
            System.out.println("No trips found for this rider.");
            return;
        }

        System.out.println("=== Trip History for Rider ID " + riderId + " ===");

        for (Trip t : trips) {
            System.out.println("---------------------------------------");
            System.out.println("Trip ID: " + t.getId());
            System.out.println("Driver: " + t.getDriver().getName());
            System.out.println("Source: (" + t.getSrc().getX() + "," + t.getSrc().getY() + ")");
            System.out.println("Destination: (" + t.getDest().getX() + "," + t.getDest().getY() + ")");
            System.out.println("Fare: ₹" + t.getFare());
            System.out.println("Start Time: " + t.getStartTime());
            System.out.println("End Time: " + t.getEndTime());
        }
    }

}
