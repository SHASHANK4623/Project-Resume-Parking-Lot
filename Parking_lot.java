import java.util.*;

// Abstract Vehicle
abstract class Vehicle {
    private String numberPlate;
    private String type;

    public Vehicle(String numberPlate, String type) {
        this.numberPlate = numberPlate;
        this.type = type;
    }

    public String getNumberPlate() {
        return numberPlate;
    }

    public String getType() {
        return type;
    }
}

// Two-Wheeler class
class TwoWheeler extends Vehicle {
    public TwoWheeler(String numberPlate) {
        super(numberPlate, "2W");
    }
}

// Four-Wheeler class
class FourWheeler extends Vehicle {
    public FourWheeler(String numberPlate) {
        super(numberPlate, "4W");
    }
}

// Parking Slot
class ParkingSlot {
    private int slotId;
    private boolean isOccupied;
    private Vehicle vehicle;

    public ParkingSlot(int slotId) {
        this.slotId = slotId;
        this.isOccupied = false;
        this.vehicle = null;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void park(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.isOccupied = true;
    }

    public void unpark() {
        this.vehicle = null;
        this.isOccupied = false;
    }

    public int getSlotId() {
        return slotId;
    }
}

// Parking Lot
class ParkingLot {
    private List<ParkingSlot> twoWheelerSlots;
    private List<ParkingSlot> fourWheelerSlots;

    public ParkingLot(int twoWheelerCapacity, int fourWheelerCapacity) {
        twoWheelerSlots = new ArrayList<>();
        fourWheelerSlots = new ArrayList<>();

        for (int i = 1; i <= twoWheelerCapacity; i++) {
            twoWheelerSlots.add(new ParkingSlot(i));
        }
        for (int i = 1; i <= fourWheelerCapacity; i++) {
            fourWheelerSlots.add(new ParkingSlot(i));
        }
    }

    // Park Vehicle
    public boolean parkVehicle(Vehicle vehicle) {
        List<ParkingSlot> slots = vehicle.getType().equals("2W") ? twoWheelerSlots : fourWheelerSlots;

        for (ParkingSlot slot : slots) {
            if (!slot.isOccupied()) {
                slot.park(vehicle);
                System.out.println(vehicle.getType() + " parked at slot " + slot.getSlotId());
                return true;
            }
        }
        System.out.println("No available slots for " + vehicle.getType());
        return false;
    }

    // Unpark Vehicle
    public boolean unparkVehicle(String numberPlate, String type) {
        List<ParkingSlot> slots = type.equals("2W") ? twoWheelerSlots : fourWheelerSlots;

        for (ParkingSlot slot : slots) {
            if (slot.isOccupied() && slot.getVehicle().getNumberPlate().equals(numberPlate)) {
                slot.unpark();
                System.out.println(type + " with plate " + numberPlate + " unparked.");
                return true;
            }
        }
        System.out.println("Vehicle not found!");
        return false;
    }

    // Display Parking Lot Status
    public void displayStatus() {
        System.out.println("---- Parking Lot Status ----");

        System.out.println("Two-Wheelers:");
        for (ParkingSlot slot : twoWheelerSlots) {
            if (slot.isOccupied())
                System.out.println("Slot " + slot.getSlotId() + " -> " + slot.getVehicle().getNumberPlate());
            else
                System.out.println("Slot " + slot.getSlotId() + " -> EMPTY");
        }

        System.out.println("Four-Wheelers:");
        for (ParkingSlot slot : fourWheelerSlots) {
            if (slot.isOccupied())
                System.out.println("Slot " + slot.getSlotId() + " -> " + slot.getVehicle().getNumberPlate());
            else
                System.out.println("Slot " + slot.getSlotId() + " -> EMPTY");
        }
    }
}

// Main Class for Console Application
public class Parking_lot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input capacities
        System.out.print("Enter capacity for Two-Wheelers: ");
        int twoCapacity = sc.nextInt();
        System.out.print("Enter capacity for Four-Wheelers: ");
        int fourCapacity = sc.nextInt();

        ParkingLot lot = new ParkingLot(twoCapacity, fourCapacity);

        while (true) {
            System.out.println("\n===== Parking Lot Menu =====");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Unpark Vehicle");
            System.out.println("3. Display Status");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine(); // clear invalid input
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter Vehicle Type (2W/4W): ");
                    String type = sc.next().toUpperCase(); // normalize input
                    if (!type.equals("2W") && !type.equals("4W")) {
                        System.out.println("Invalid vehicle type!");
                        break;
                    }
                    System.out.print("Enter Number Plate: ");
                    String plate = sc.next();
                    Vehicle v = type.equals("2W") ? new TwoWheeler(plate) : new FourWheeler(plate);
                    lot.parkVehicle(v);
                    break;

                case 2:
                    System.out.print("Enter Vehicle Type (2W/4W): ");
                    String type2 = sc.next().toUpperCase();
                    if (!type2.equals("2W") && !type2.equals("4W")) {
                        System.out.println("Invalid vehicle type!");
                        break;
                    }
                    System.out.print("Enter Number Plate: ");
                    String plate2 = sc.next();
                    lot.unparkVehicle(plate2, type2);
                    break;

                case 3:
                    lot.displayStatus();
                    break;

                case 4:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}