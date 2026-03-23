import java.io.*;
import java.util.*;

// Reservation class (must be Serializable)
class Reservation implements Serializable {
    String guestName;
    String roomType;
    String roomId;

    public Reservation(String guestName, String roomType, String roomId) {
        this.guestName = guestName;
        this.roomType = roomType;
        this.roomId = roomId;
    }

    public String toString() {
        return guestName + " -> " + roomType + " (" + roomId + ")";
    }
}

// Booking System State (Serializable)
class SystemState implements Serializable {
    Map<String, Integer> inventory;
    List<Reservation> bookingHistory;

    public SystemState(Map<String, Integer> inventory, List<Reservation> bookingHistory) {
        this.inventory = inventory;
        this.bookingHistory = bookingHistory;
    }
}

// Persistence Service
class PersistenceService {

    private static final String FILE_NAME = "system_state.dat";

    // Save state
    public static void save(SystemState state) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(state);
            System.out.println("System state saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving system state: " + e.getMessage());
        }
    }

    // Load state
    public static SystemState load() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            SystemState state = (SystemState) ois.readObject();
            System.out.println("System state restored successfully.");
            return state;
        } catch (FileNotFoundException e) {
            System.out.println("No previous state found. Starting fresh.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading state. Starting with safe defaults.");
        }
        return null;
    }
}

// Main class
public class UseCase12DataPersistenceRecovery {

    public static void main(String[] args) {

        Map<String, Integer> inventory;
        List<Reservation> bookingHistory;

        // Step 1: Try loading previous state
        SystemState state = PersistenceService.load();

        if (state != null) {
            inventory = state.inventory;
            bookingHistory = state.bookingHistory;
        } else {
            // Initialize fresh state
            inventory = new HashMap<>();
            inventory.put("Deluxe", 2);
            inventory.put("Suite", 1);

            bookingHistory = new ArrayList<>();
        }

        // Step 2: Simulate booking
        System.out.println("\nProcessing booking...");

        if (inventory.get("Deluxe") > 0) {
            String roomId = "Deluxe-" + (bookingHistory.size() + 1);
            inventory.put("Deluxe", inventory.get("Deluxe") - 1);

            Reservation res = new Reservation("Alice", "Deluxe", roomId);
            bookingHistory.add(res);

            System.out.println("Booking Confirmed: " + res);
        } else {
            System.out.println("No Deluxe rooms available.");
        }

        // Step 3: Display current state
        System.out.println("\nCurrent Booking History:");
        for (Reservation r : bookingHistory) {
            System.out.println(r);
        }

        System.out.println("\nCurrent Inventory:");
        for (String type : inventory.keySet()) {
            System.out.println(type + " -> " + inventory.get(type));
        }

        // Step 4: Save state before exit
        PersistenceService.save(new SystemState(inventory, bookingHistory));
    }
}