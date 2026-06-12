import java.time.LocalDateTime;
import java.util.*;
enum Type { 
    BIKE(20), CAR(50), TRUCK(100); 
    final double rate; 
    Type(double r) { this.rate = r; } 
}
class Vehicle {
    String id; Type type; LocalDateTime entry = LocalDateTime.now();
    Vehicle(String id, Type type) { this.id = id; this.type = type; }
}
class Slot {
    int id; Type type; Vehicle vehicle;
    Slot(int id, Type type) { this.id = id; this.type = type; }
}
class ParkingLot {
    Slot[] slots;
    public ParkingLot(int b, int c, int t) {
        slots = new Slot[b + c + t];
        int idx = 0;
        for (int i = 0; i < b; i++) slots[idx] = new Slot(++idx, Type.BIKE);
        for (int i = 0; i < c; i++) slots[idx] = new Slot(++idx, Type.CAR);
        for (int i = 0; i < t; i++) slots[idx] = new Slot(++idx, Type.TRUCK);
    }
    public void park(Vehicle v) {
        for (Slot s : slots) {
            if (s.vehicle != null && s.vehicle.id.equalsIgnoreCase(v.id)) {
                System.out.printf("❌ Error: Vehicle with ID %s is already parked!\n", v.id);
                return;
            }
        }
        for (Slot s : slots) {
            if (s.vehicle == null && s.type == v.type) {
                s.vehicle = v;
                System.out.printf("✅ Vehicle %s-%s successfully parked in Slot %d\n", v.type, v.id, s.id);
                return;
            }
        }
        System.out.printf("❌ No available slots left for %s\n", v.type);
    }
    public void remove(String id) {
        for (Slot s : slots) {
            if (s.vehicle != null && s.vehicle.id.equalsIgnoreCase(id)) {
                double fee = Math.ceil(2.5) * s.type.rate; 
                System.out.printf("🚗 Vehicle %s-%s removed.\n", s.type, id);
                System.out.printf("💰 Parking Fee: ₹%.2f (Simulated 2.5 hours)\n", fee);
                s.vehicle = null;
                return;
            }
        }
        System.out.printf("❌ Error: Vehicle %s not found in the lot.\n", id);
    }
    public void displayStatus() {
        int avail = 0;
        for (Slot s : slots) if (s.vehicle == null) avail++;
        System.out.println("\n========= PARKING STATUS =========");
        System.out.printf(" Total Capacity: %d\n Occupied: %d\n Available: %d\n", slots.length, slots.length - avail, avail);
        System.out.println("==================================");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ParkingLot lot = new ParkingLot(3, 3, 2); 
        while (true) {
            System.out.println("\n--- PARKING MANAGEMENT SYSTEM ---");
            System.out.println("1. Park a Vehicle");
            System.out.println("2. Remove a Vehicle");
            System.out.println("3. View Parking Lot Status");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            
            int choice = sc.nextInt();
            sc.nextLine(); 
            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Vehicle ID (e.g., MH12-1234): ");
                    String id = sc.nextLine().trim();
                    if(id.isEmpty()) { System.out.println("Invalid ID."); break; }

                    System.out.print("Enter Vehicle Type (BIKE, CAR, TRUCK): ");
                    String typeInput = sc.nextLine().toUpperCase().trim();
                    
                    try {
                        Type type = Type.valueOf(typeInput);
                        lot.park(new Vehicle(id, type));
                    } catch (IllegalArgumentException e) {
                        System.out.println("❌ Invalid vehicle type! Please enter BIKE, CAR, or TRUCK.");
                    }
                }
                case 2 -> {
                    System.out.print("Enter Vehicle ID to remove: ");
                    String id = sc.nextLine().trim();
                    lot.remove(id);
                }
                case 3 -> lot.displayStatus();
                case 4 -> {
                    System.out.println("Exiting System. Safe driving!");
                    sc.close();
                    return;
                }
                default -> System.out.println("❌ Invalid choice. Please pick between 1 and 4.");
            }
        }
    }
}