import java.util.*;

// Reservation (same concept as before)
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

// Booking History (List storage)
class BookingHistory {

    private List<Reservation> history;

    public BookingHistory() {
        history = new ArrayList<>();
    }

    // Store confirmed booking
    public void addReservation(Reservation r) {
        history.add(r);
    }

    // Retrieve all bookings
    public List<Reservation> getAllReservations() {
        return history;
    }
}

// Reporting Service
class BookingReportService {

    // Display all bookings
    public void displayAllBookings(List<Reservation> reservations) {

        System.out.println("\n--- Booking History ---");

        for (Reservation r : reservations) {
            r.display();
        }
    }

    // Summary report
    public void generateSummary(List<Reservation> reservations) {

        System.out.println("\n--- Booking Summary ---");

        Map<String, Integer> countMap = new HashMap<>();

        for (Reservation r : reservations) {
            String type = r.getRoomType();
            countMap.put(type, countMap.getOrDefault(type, 0) + 1);
        }

        for (String type : countMap.keySet()) {
            System.out.println(type + " Bookings: " + countMap.get(type));
        }
    }
}

// Main Class
public class UseCase8BookingHistoryReport {

    public static void main(String[] args) {

        System.out.println("=== Book My Stay App v8.0 ===");

        BookingHistory history = new BookingHistory();

        // Simulated confirmed bookings (from UC6)
        history.addReservation(new Reservation("SR_1111", "Abhinav", "Single Room"));
        history.addReservation(new Reservation("SU_2222", "Rahul", "Suite Room"));
        history.addReservation(new Reservation("SR_3333", "Sneha", "Single Room"));

        // Reporting
        BookingReportService reportService = new BookingReportService();

        reportService.displayAllBookings(history.getAllReservations());
        reportService.generateSummary(history.getAllReservations());
    }
}