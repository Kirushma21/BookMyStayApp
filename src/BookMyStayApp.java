import java.util.*;

/**
 * BookMyStayApp
 *
 * Use Case 9: Error Handling & Validation
 * Demonstrates validation, custom exceptions, and safe system behavior.
 *
 * @author YourName
 * @version 9.0
 */

// -------- Custom Exception --------
class InvalidBookingException extends Exception {
    public InvalidBookingException(String message) {
        super(message);
    }
}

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

// -------- Inventory --------
class RoomInventory {
    private Map<String, Integer> inventory = new HashMap<>();

    public RoomInventory() {
        inventory.put("Single Room", 2);
        inventory.put("Double Room", 1);
        inventory.put("Suite Room", 0); // No availability
    }

    public int getAvailability(String type) {
        return inventory.getOrDefault(type, -1);
    }

    public void reduceAvailability(String type) throws InvalidBookingException {
        int current = getAvailability(type);

        if (current <= 0) {
            throw new InvalidBookingException("No rooms available for " + type);
        }

        inventory.put(type, current - 1);
    }
}

// -------- Validator --------
class BookingValidator {

    private static final List<String> VALID_ROOM_TYPES =
            Arrays.asList("Single Room", "Double Room", "Suite Room");

    public static void validate(Reservation r, RoomInventory inventory)
            throws InvalidBookingException {

        // Validate guest name
        if (r.getGuestName() == null || r.getGuestName().trim().isEmpty()) {
            throw new InvalidBookingException("Guest name cannot be empty");
        }

        // Validate room type
        if (!VALID_ROOM_TYPES.contains(r.getRoomType())) {
            throw new InvalidBookingException("Invalid room type: " + r.getRoomType());
        }

        // Validate availability
        if (inventory.getAvailability(r.getRoomType()) <= 0) {
            throw new InvalidBookingException("Room not available: " + r.getRoomType());
        }
    }
}

// -------- Booking Service --------
class BookingService {

    private RoomInventory inventory;

    public BookingService(RoomInventory inventory) {
        this.inventory = inventory;
    }

    public void processBooking(Reservation r) {

        try {
            // Validate first (fail-fast)
            BookingValidator.validate(r, inventory);

            // Allocate room
            inventory.reduceAvailability(r.getRoomType());

            System.out.println("Booking SUCCESS for " + r.getGuestName() +
                    " (" + r.getRoomType() + ")");

        } catch (InvalidBookingException e) {
            // Graceful error handling
            System.out.println("Booking FAILED for " + r.getGuestName() +
                    ": " + e.getMessage());
        }
    }
}

// -------- Main Class --------
public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("Welcome to Book My Stay Application");
        System.out.println("Hotel Booking System v9.0\n");

        RoomInventory inventory = new RoomInventory();
        BookingService service = new BookingService(inventory);

        // Valid booking
        service.processBooking(new Reservation("Alice", "Single Room"));

        // Invalid room type
        service.processBooking(new Reservation("Bob", "Luxury Room"));

        // No availability
        service.processBooking(new Reservation("Charlie", "Suite Room"));

        // Empty name
        service.processBooking(new Reservation("", "Double Room"));

        System.out.println("\nSystem continues running safely after errors.");
    }
}