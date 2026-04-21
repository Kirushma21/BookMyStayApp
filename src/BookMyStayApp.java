import java.util.HashMap;
import java.util.Map;

/**
 * UseCase4RoomSearch
 *
 * Demonstrates read-only room search functionality.
 * Filters and displays only available rooms without modifying inventory.
 *
 * @author YourName
 * @version 4.0
 */

// ----------- Room Domain -----------
abstract class Room {
    String type;
    double price;

    public Room(String type, double price) {
        this.type = type;
        this.price = price;
    }

    public void displayDetails() {
        System.out.println("Room Type: " + type);
        System.out.println("Price: $" + price);
    }
}

class SingleRoom extends Room {
    public SingleRoom() {
        super("Single Room", 100);
    }
}

class DoubleRoom extends Room {
    public DoubleRoom() {
        super("Double Room", 180);
    }
}

class SuiteRoom extends Room {
    public SuiteRoom() {
        super("Suite Room", 300);
    }
}

// ----------- Inventory (Read Only Use) -----------
class RoomInventory {
    private HashMap<String, Integer> inventory;

    public RoomInventory() {
        inventory = new HashMap<>();
        inventory.put("Single Room", 5);
        inventory.put("Double Room", 0); // example unavailable
        inventory.put("Suite Room", 2);
    }

    public int getAvailability(String type) {
        return inventory.getOrDefault(type, 0);
    }

    public Map<String, Integer> getAllInventory() {
        return inventory;
    }
}

// ----------- Search Service -----------
class RoomSearchService {

    public void searchAvailableRooms(RoomInventory inventory) {

        System.out.println("---- Available Rooms ----\n");

        for (Map.Entry<String, Integer> entry : inventory.getAllInventory().entrySet()) {

            String type = entry.getKey();
            int available = entry.getValue();

            // Filter unavailable rooms
            if (available > 0) {

                Room room = null;

                if (type.equals("Single Room")) {
                    room = new SingleRoom();
                } else if (type.equals("Double Room")) {
                    room = new DoubleRoom();
                } else if (type.equals("Suite Room")) {
                    room = new SuiteRoom();
                }

                if (room != null) {
                    room.displayDetails();
                    System.out.println("Available: " + available + "\n");
                }
            }
        }
    }
}

// ----------- Main Class -----------
public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("Welcome to Book My Stay Application");
        System.out.println("Hotel Booking System v4.0\n");

        RoomInventory inventory = new RoomInventory();
        RoomSearchService searchService = new RoomSearchService();

        // Read-only search
        searchService.searchAvailableRooms(inventory);

        System.out.println("Search Completed. No changes made to inventory.");
    }
}