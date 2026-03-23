import java.util.*;

// Reservation class
class Reservation {
    String guestName;
    String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }
}

// Shared Booking System
class BookingSystem {

    private Queue<Reservation> bookingQueue = new LinkedList<>();
    private Map<String, Integer> inventory = new HashMap<>();
    private Set<String> allocatedRooms = new HashSet<>();
    private int roomCounter = 1;

    public BookingSystem() {
        inventory.put("Deluxe", 2);
        inventory.put("Suite", 1);
    }

    // Add booking request (Thread-safe)
    public synchronized void addRequest(Reservation reservation) {
        bookingQueue.add(reservation);
        System.out.println(Thread.currentThread().getName() +
                " added request for " + reservation.guestName);
    }

    // Process booking (Thread-safe critical section)
    public void processRequest() {
        while (true) {
            Reservation res;

            synchronized (this) {
                if (bookingQueue.isEmpty()) {
                    return;
                }
                res = bookingQueue.poll();
            }

            allocateRoom(res);
        }
    }

    // Allocation with synchronization
    private void allocateRoom(Reservation res) {
        synchronized (this) {
            String type = res.roomType;

            if (!inventory.containsKey(type) || inventory.get(type) <= 0) {
                System.out.println("No rooms available for " + res.guestName);
                return;
            }

            String roomId = type + "-" + roomCounter++;

            if (allocatedRooms.contains(roomId)) {
                System.out.println("Duplicate allocation prevented!");
                return;
            }

            allocatedRooms.add(roomId);
            inventory.put(type, inventory.get(type) - 1);

            System.out.println("Allocated " + roomId + " to " + res.guestName +
                    " by " + Thread.currentThread().getName());
        }
    }
}

// Thread class
class BookingThread extends Thread {
    private BookingSystem system;

    public BookingThread(BookingSystem system) {
        this.system = system;
    }

    public void run() {
        system.processRequest();
    }
}

// Main class
public class UseCase11ConcurrentBookingSimulation {

    public static void main(String[] args) {

        BookingSystem system = new BookingSystem();

        // Simulate multiple guests adding requests
        system.addRequest(new Reservation("Alice", "Deluxe"));
        system.addRequest(new Reservation("Bob", "Deluxe"));
        system.addRequest(new Reservation("Charlie", "Suite"));
        system.addRequest(new Reservation("David", "Suite")); // extra request

        // Create threads
        BookingThread t1 = new BookingThread(system);
        BookingThread t2 = new BookingThread(system);
        BookingThread t3 = new BookingThread(system);

        // Start threads (concurrent processing)
        t1.start();
        t2.start();
        t3.start();
    }
}