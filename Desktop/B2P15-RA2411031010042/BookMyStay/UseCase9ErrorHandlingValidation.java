import java.util.*;

// Custom Exception
class InvalidBookingException extends Exception {
    public InvalidBookingException(String message) {
        super(message);
    }
}

// Reservation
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

// Inventory
class RoomInventory {
    private Map<String, Integer> inventory;

    public RoomInventory() {
        inventory = new HashMap<>();
        inventory.put("Single Room", 1);
        inventory.put("Double Room", 0);
        inventory.put("Suite Room", 1);
    }

    public int getAvailability(String type) {
        return inventory.getOrDefault(type, -1);
    }

    public void reduceRoom(String type) throws InvalidBookingException {
        int current = getAvailability(type);

        if (current <= 0) {
            throw new InvalidBookingException("No rooms available for " + type);
        }

        inventory.put(type, current - 1);
    }
}

// Validator
class BookingValidator {

    private static final Set<String> validRoomTypes = new HashSet<>(
            Arrays.asList("Single Room", "Double Room", "Suite Room")
    );

    public static void validate(Reservation r, RoomInventory inventory)
            throws InvalidBookingException {

        // Check null / empty
        if (r.getGuestName() == null || r.getGuestName().isEmpty()) {
            throw new InvalidBookingException("Guest name cannot be empty");
        }

        // Validate room type
        if (!validRoomTypes.contains(r.getRoomType())) {
            throw new InvalidBookingException("Invalid room type: " + r.getRoomType());
        }

        // Validate availability
        if (inventory.getAvailability(r.getRoomType()) <= 0) {
            throw new InvalidBookingException("Room not available: " + r.getRoomType());
        }
    }
}

// Booking Service
class BookingService {

    public void processBooking(Reservation r, RoomInventory inventory) {

        try {
            // Step 1: Validate (FAIL FAST)
            BookingValidator.validate(r, inventory);

            // Step 2: Allocate
            inventory.reduceRoom(r.getRoomType());

            System.out.println("Booking SUCCESS for " + r.getGuestName());

        } catch (InvalidBookingException e) {
            // Graceful failure
            System.out.println("Booking FAILED: " + e.getMessage());
        }
    }
}

// Main Class
public class UseCase9ErrorHandlingValidation {

    public static void main(String[] args) {

        System.out.println("=== Book My Stay App v9.0 ===");

        RoomInventory inventory = new RoomInventory();
        BookingService service = new BookingService();

        // Test cases
        Reservation r1 = new Reservation("Abhinav", "Single Room"); // valid
        Reservation r2 = new Reservation("", "Suite Room");         // invalid name
        Reservation r3 = new Reservation("Rahul", "Luxury Room");   // invalid type
        Reservation r4 = new Reservation("Sneha", "Double Room");   // no availability

        service.processBooking(r1, inventory);
        service.processBooking(r2, inventory);
        service.processBooking(r3, inventory);
        service.processBooking(r4, inventory);
    }
}