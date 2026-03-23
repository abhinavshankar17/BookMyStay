import java.util.*;

// Reservation (same as UC5)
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

// Inventory Service
class RoomInventory {
    private Map<String, Integer> inventory;

    public RoomInventory() {
        inventory = new HashMap<>();
        inventory.put("Single Room", 2);
        inventory.put("Double Room", 1);
        inventory.put("Suite Room", 1);
    }

    public int getAvailability(String type) {
        return inventory.getOrDefault(type, 0);
    }

    public void reduceRoom(String type) {
        inventory.put(type, inventory.get(type) - 1);
    }

    public void displayInventory() {
        System.out.println("\n--- Current Inventory ---");
        for (String key : inventory.keySet()) {
            System.out.println(key + " : " + inventory.get(key));
        }
    }
}

// Booking Service (CORE LOGIC)
class BookingService {

    private Queue<Reservation> queue;
    private Map<String, Set<String>> allocatedRooms;

    public BookingService(Queue<Reservation> queue) {
        this.queue = queue;
        this.allocatedRooms = new HashMap<>();
    }

    public void processBookings(RoomInventory inventory) {

        System.out.println("\n--- Processing Bookings ---");

        while (!queue.isEmpty()) {

            Reservation request = queue.poll();
            String type = request.getRoomType();

            // Check availability
            if (inventory.getAvailability(type) > 0) {

                // Generate unique room ID
                String roomId = generateRoomId(type);

                // Initialize set if not present
                allocatedRooms.putIfAbsent(type, new HashSet<>());

                // Ensure uniqueness
                if (!allocatedRooms.get(type).contains(roomId)) {

                    allocatedRooms.get(type).add(roomId);

                    // Reduce inventory (IMPORTANT)
                    inventory.reduceRoom(type);

                    System.out.println("Booking CONFIRMED for "
                            + request.getGuestName()
                            + " | Room ID: " + roomId);
                }

            } else {
                System.out.println("Booking FAILED for "
                        + request.getGuestName()
                        + " (No rooms available)");
            }
        }
    }

    // Simple unique ID generator
    private String generateRoomId(String type) {
        return type.substring(0, 2).toUpperCase() + "_" + UUID.randomUUID().toString().substring(0, 4);
    }

    public void displayAllocations() {
        System.out.println("\n--- Allocated Rooms ---");
        for (String type : allocatedRooms.keySet()) {
            System.out.println(type + " -> " + allocatedRooms.get(type));
        }
    }
}

// Main Class
public class UseCase6RoomAllocationService {

    public static void main(String[] args) {

        System.out.println("=== Book My Stay App v6.0 ===");

        // Step 1: Create Queue (from UC5)
        Queue<Reservation> queue = new LinkedList<>();
        queue.offer(new Reservation("Abhinav", "Single Room"));
        queue.offer(new Reservation("Rahul", "Suite Room"));
        queue.offer(new Reservation("Sneha", "Single Room"));
        queue.offer(new Reservation("Amit", "Single Room")); // should fail

        // Step 2: Inventory
        RoomInventory inventory = new RoomInventory();

        // Step 3: Booking Service
        BookingService service = new BookingService(queue);

        // Step 4: Process bookings
        service.processBookings(inventory);

        // Step 5: Display results
        service.displayAllocations();
        inventory.displayInventory();
    }
}