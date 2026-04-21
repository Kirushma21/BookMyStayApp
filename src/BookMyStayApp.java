import java.util.*;

/**
 * BookMyStayApp
 *
 * Use Case 7: Add-On Service Selection
 * Demonstrates attaching optional services to reservations
 * without modifying booking or inventory logic.
 *
 * @author YourName
 * @version 7.0
 */

// -------- Service --------
class AddOnService {
    private String name;
    private double cost;

    public AddOnService(String name, double cost) {
        this.name = name;
        this.cost = cost;
    }

    public String getName() {
        return name;
    }

    public double getCost() {
        return cost;
    }
}

// -------- Service Manager --------
class AddOnServiceManager {

    // Map<ReservationID, List of Services>
    private Map<String, List<AddOnService>> serviceMap = new HashMap<>();

    // Add service to reservation
    public void addService(String reservationId, AddOnService service) {
        serviceMap.putIfAbsent(reservationId, new ArrayList<>());
        serviceMap.get(reservationId).add(service);

        System.out.println("Added service: " + service.getName() +
                " to Reservation ID: " + reservationId);
    }

    // Calculate total cost
    public double calculateTotalCost(String reservationId) {
        double total = 0;

        List<AddOnService> services = serviceMap.get(reservationId);

        if (services != null) {
            for (AddOnService s : services) {
                total += s.getCost();
            }
        }

        return total;
    }

    // Display services
    public void displayServices(String reservationId) {
        System.out.println("\nServices for Reservation ID: " + reservationId);

        List<AddOnService> services = serviceMap.get(reservationId);

        if (services == null || services.isEmpty()) {
            System.out.println("No services selected.");
            return;
        }

        for (AddOnService s : services) {
            System.out.println("- " + s.getName() + " ($" + s.getCost() + ")");
        }
    }
}

// -------- Main Class --------
public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("Welcome to Book My Stay Application");
        System.out.println("Hotel Booking System v7.0\n");

        AddOnServiceManager manager = new AddOnServiceManager();

        // Example reservation IDs (from UC6 concept)
        String reservation1 = "RES101";
        String reservation2 = "RES102";

        // Add services
        manager.addService(reservation1, new AddOnService("Breakfast", 20));
        manager.addService(reservation1, new AddOnService("Spa", 50));

        manager.addService(reservation2, new AddOnService("Airport Pickup", 30));

        // Display services
        manager.displayServices(reservation1);
        manager.displayServices(reservation2);

        // Show total cost
        System.out.println("\nTotal Add-On Cost for " + reservation1 + ": $" +
                manager.calculateTotalCost(reservation1));

        System.out.println("Total Add-On Cost for " + reservation2 + ": $" +
                manager.calculateTotalCost(reservation2));

        System.out.println("\nCore booking and inventory remain unchanged.");
    }
}