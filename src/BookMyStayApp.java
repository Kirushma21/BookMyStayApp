import java.util.*;

/**
 * BookMyStayApp
 *
 * Use Case 8: Booking History & Reporting
 * Demonstrates storing confirmed bookings and generating reports.
 *
 * @author YourName
 * @version 8.0
 */

// -------- Reservation --------
class Reservation {
    private String reservationId;
    private String guestName;
    private String roomType;

    public Reservation(String reservationId, String guestName, String roomType) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getReservationId() {
        return reservationId;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    public void display() {
        System.out.println("ID: " + reservationId +
                " | Guest: " + guestName +
                " | Room: " + roomType);
    }
}

// -------- Booking History --------
class BookingHistory {

    private List<Reservation> history = new ArrayList<>();

    // Add confirmed booking
    public void addReservation(Reservation r) {
        history.add(r);
    }

    // Get all bookings
    public List<Reservation> getAllReservations() {
        return history;
    }
}

// -------- Report Service --------
class BookingReportService {

    // Display all bookings
    public void showAllBookings(List<Reservation> list) {
        System.out.println("\n---- Booking History ----");

        if (list.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Reservation r : list) {
            r.display();
        }
    }

    // Summary report
    public void generateSummary(List<Reservation> list) {

        System.out.println("\n---- Booking Summary ----");

        Map<String, Integer> countMap = new HashMap<>();

        for (Reservation r : list) {
            countMap.put(r.getRoomType(),
                    countMap.getOrDefault(r.getRoomType(), 0) + 1);
        }

        for (Map.Entry<String, Integer> e : countMap.entrySet()) {
            System.out.println(e.getKey() + " Bookings: " + e.getValue());
        }

        System.out.println("Total Bookings: " + list.size());
    }
}

// -------- Main Class --------
public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("Welcome to Book My Stay Application");
        System.out.println("Hotel Booking System v8.0\n");

        BookingHistory history = new BookingHistory();
        BookingReportService report = new BookingReportService();

        // Simulate confirmed bookings (from UC6)
        history.addReservation(new Reservation("RES101", "Alice", "Single Room"));
        history.addReservation(new Reservation("RES102", "Bob", "Double Room"));
        history.addReservation(new Reservation("RES103", "Charlie", "Single Room"));
        history.addReservation(new Reservation("RES104", "David", "Suite Room"));

        // Show history
        report.showAllBookings(history.getAllReservations());

        // Generate report
        report.generateSummary(history.getAllReservations());

        System.out.println("\nReporting completed. Data remains unchanged.");
    }
}