import java.util.*;

// Reservation class (represents booking request)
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

    public void display() {
        System.out.println("Guest: " + guestName + " | Room Type: " + roomType);
    }
}

// Booking Queue Manager
class BookingQueueManager {

    private Queue<Reservation> queue;

    public BookingQueueManager() {
        queue = new LinkedList<>();
    }

    // Add request (enqueue)
    public void addRequest(Reservation reservation) {
        queue.offer(reservation);
        System.out.println("Booking request added for " + reservation.getGuestName());
    }

    // Display all queued requests
    public void displayQueue() {
        System.out.println("\n--- Booking Request Queue ---");

        if (queue.isEmpty()) {
            System.out.println("No booking requests.");
            return;
        }

        for (Reservation r : queue) {
            r.display();
        }
    }
}

// Main Class
public class UseCase5BookingRequestQueue {

    public static void main(String[] args) {

        System.out.println("=== Book My Stay App v5.0 ===");

        BookingQueueManager manager = new BookingQueueManager();

        // Simulate incoming booking requests
        manager.addRequest(new Reservation("Abhinav", "Single Room"));
        manager.addRequest(new Reservation("Rahul", "Suite Room"));
        manager.addRequest(new Reservation("Sneha", "Double Room"));

        // Display queue (FIFO order)
        manager.displayQueue();
    }
}