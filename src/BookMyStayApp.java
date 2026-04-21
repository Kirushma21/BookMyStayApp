import java.util.*;

/**
 * BookMyStayApp
 *
 * Use Case 6: Reservation Confirmation & Room Allocation
 * Demonstrates FIFO processing + unique room allocation + inventory update.
 *
 * @author YourName
 * @version 6.0
 */

// -------- Reservation --------
class Reservation {
    private String guestName;
    private String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }
}

// -------- Booking Queue (FIFO) --------
class BookingQueue {
    private Queue<Reservation> queue = new LinkedList<>();

    public void addRequest(Reservation r) {
        queue.add(r);
    }

    public Reservation getNextRequest() {
        return queue.poll(); // FIFO
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}

// -------- Inventory --------
class RoomInventory {
    private Map<String, Integer> inventory = new HashMap<>();

    public RoomInventory() {
        inventory.put("Single Room", 2);
        inventory.put("Double Room", 1);
        inventory.put("Suite Room", 1);
    }

    public int getAvailability(String type) {
        return inventory.getOrDefault(type, 0);
    }

    public void reduceAvailability(String type) {
        inventory.put(type, inventory.get(type) - 1);
    }

    public void displayInventory() {
        System.out.println("\nUpdated Inventory:");
        for (Map.Entry<String, Integer> e : inventory.entrySet()) {
            System.out.println(e.getKey() + " : " + e.getValue());
        }
    }
}

// -------- Booking Service --------
class BookingService {

    private Set<String> allocatedRoomIds = new HashSet<>();
    private Map<String, Set<String>> roomAllocations = new HashMap<>();

    // Generate unique room ID
    private String generateRoomId(String roomType, int number) {
        return roomType.substring(0, 2).toUpperCase() + number;
    }

    public void processBookings(BookingQueue queue, RoomInventory inventory) {

        int counter = 1;

        while (!queue.isEmpty()) {

            Reservation req = queue.getNextRequest();
            String type = req.getRoomType();

            System.out.println("\nProcessing request for " + req.getGuestName());

            if (inventory.getAvailability(type) > 0) {

                String roomId;

                // Ensure unique room ID
                do {
                    roomId = generateRoomId(type, counter++);
                } while (allocatedRoomIds.contains(roomId));

                allocatedRoomIds.add(roomId);

                // Map room type → allocated IDs
                roomAllocations.putIfAbsent(type, new HashSet<>());
                roomAllocations.get(type).add(roomId);

                // Reduce inventory
                inventory.reduceAvailability(type);

                System.out.println("Booking CONFIRMED for " + req.getGuestName());
                System.out.println("Room Type: " + type);
                System.out.println("Allocated Room ID: " + roomId);

            } else {
                System.out.println("Booking FAILED for " + req.getGuestName() + " (No availability)");
            }
        }
    }
}

// -------- Main Class --------
public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("Welcome to Book My Stay Application");
        System.out.println("Hotel Booking System v6.0\n");

        BookingQueue queue = new BookingQueue();
        RoomInventory inventory = new RoomInventory();
        BookingService service = new BookingService();

        // Add booking requests
        queue.addRequest(new Reservation("Alice", "Single Room"));
        queue.addRequest(new Reservation("Bob", "Single Room"));
        queue.addRequest(new Reservation("Charlie", "Single Room")); // should fail
        queue.addRequest(new Reservation("David", "Suite Room"));

        // Process bookings
        service.processBookings(queue, inventory);

        // Show updated inventory
        inventory.displayInventory();
    }
}