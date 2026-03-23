import java.util.*;

// Reservation
class Reservation {
    private String reservationId;
    private String roomType;

    public Reservation(String reservationId, String roomType) {
        this.reservationId = reservationId;
        this.roomType = roomType;
    }

    public String getReservationId() {
        return reservationId;
    }

    public String getRoomType() {
        return roomType;
    }
}

// Inventory
class RoomInventory {
    private Map<String, Integer> inventory;

    public RoomInventory() {
        inventory = new HashMap<>();
        inventory.put("Single Room", 0);
        inventory.put("Double Room", 1);
        inventory.put("Suite Room", 1);
    }

    public void increaseRoom(String type) {
        inventory.put(type, inventory.getOrDefault(type, 0) + 1);
    }

    public void display() {
        System.out.println("\n--- Inventory ---");
        for (String key : inventory.keySet()) {
            System.out.println(key + " : " + inventory.get(key));
        }
    }
}

// Booking Record (tracks active bookings)
class BookingRecord {
    private Map<String, Reservation> activeBookings;

    public BookingRecord() {
        activeBookings = new HashMap<>();
    }

    public void addBooking(Reservation r) {
        activeBookings.put(r.getReservationId(), r);
    }

    public Reservation getBooking(String id) {
        return activeBookings.get(id);
    }

    public void removeBooking(String id) {
        activeBookings.remove(id);
    }

    public boolean exists(String id) {
        return activeBookings.containsKey(id);
    }
}

// Cancellation Service
class CancellationService {

    private Stack<String> rollbackStack;

    public CancellationService() {
        rollbackStack = new Stack<>();
    }

    public void cancelBooking(String reservationId,
                              BookingRecord record,
                              RoomInventory inventory) {

        System.out.println("\nProcessing cancellation for: " + reservationId);

        // Validate
        if (!record.exists(reservationId)) {
            System.out.println("Cancellation FAILED: Booking not found");
            return;
        }

        Reservation r = record.getBooking(reservationId);

        // Step 1: Push to rollback stack
        rollbackStack.push(reservationId);

        // Step 2: Restore inventory
        inventory.increaseRoom(r.getRoomType());

        // Step 3: Remove booking
        record.removeBooking(reservationId);

        System.out.println("Cancellation SUCCESS for " + reservationId);
    }

    public void displayRollbackStack() {
        System.out.println("\n--- Rollback Stack ---");
        System.out.println(rollbackStack);
    }
}

// Main Class
public class UseCase10BookingCancellation {

    public static void main(String[] args) {

        System.out.println("=== Book My Stay App v10.0 ===");

        // Inventory
        RoomInventory inventory = new RoomInventory();

        // Booking records (simulate confirmed bookings)
        BookingRecord record = new BookingRecord();
        record.addBooking(new Reservation("SR_1111", "Single Room"));
        record.addBooking(new Reservation("SU_2222", "Suite Room"));

        // Cancellation service
        CancellationService service = new CancellationService();

        // Cancel booking
        service.cancelBooking("SR_1111", record, inventory);

        // Invalid cancellation
        service.cancelBooking("SR_9999", record, inventory);

        // Display final state
        inventory.display();
        service.displayRollbackStack();
    }
}