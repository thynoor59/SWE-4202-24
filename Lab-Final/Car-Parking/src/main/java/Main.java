import java.util.*;

class ParkingException extends Exception {
    public ParkingException(String message) {
        super(message);
    }
}

class VehicleNotFoundException extends ParkingException {
    public VehicleNotFoundException(String message) {
        super(message);
    }
}

class ParkingFullException extends ParkingException {
    public ParkingFullException(String message) {
        super(message);
    }
}

class EmptyPlateException extends ParkingException {
    public EmptyPlateException(String message) {
        super(message);
    }
}

interface DiscountScheme {
    int apply(int bill);
}

class NoDiscount implements DiscountScheme {
    @Override
    public int apply(int bill) {
        return bill;
    }
}

class StudentDiscount implements DiscountScheme {
    @Override
    public int apply(int bill) {
        return bill - (bill * 20 / 100);
    }
}

class WeekendDiscount implements DiscountScheme {
    @Override
    public int apply(int bill) {
        return Math.max(0, bill - 10);
    }
}

abstract class Vehicle {
    private String plateNumber;
    private DiscountScheme discountScheme;
    private int hoursStood;
    private String currentSlotType;
    private boolean parked;

    public Vehicle(String plateNumber, DiscountScheme discountScheme) {
        this.plateNumber = plateNumber;
        this.discountScheme = discountScheme;
        this.hoursStood = 0;
        this.parked = false;
    }

    public String getPlateNumber() { return plateNumber; }
    public DiscountScheme getDiscountScheme() { return discountScheme; }
    public int getHoursStood() { return hoursStood; }
    public String getCurrentSlotType() { return currentSlotType; }
    public boolean isParked() { return parked; }

    public void park(String slotType) {
        this.currentSlotType = slotType;
        this.parked = true;
        this.hoursStood = 0;
    }

    public void addHours(int hours) {
        this.hoursStood += hours;
    }

    public void leave() {
        this.parked = false;
    }

    public void evict() {
        this.parked = false;
    }

    public abstract String[] getSlotPreference();
    public abstract String getVehicleType();
}

class Bike extends Vehicle {
    public Bike(String plateNumber, DiscountScheme discountScheme) {
        super(plateNumber, discountScheme);
    }

    @Override
    public String[] getSlotPreference() {
        return new String[]{"BIKE", "REGULAR", "LARGE"};
    }

    @Override
    public String getVehicleType() {
        return "BIKE";
    }
}

class Car extends Vehicle {
    public Car(String plateNumber, DiscountScheme discountScheme) {
        super(plateNumber, discountScheme);
    }

    @Override
    public String[] getSlotPreference() {
        return new String[]{"REGULAR", "LARGE"};
    }

    @Override
    public String getVehicleType() {
        return "CAR";
    }
}

class Truck extends Vehicle {
    public Truck(String plateNumber, DiscountScheme discountScheme) {
        super(plateNumber, discountScheme);
    }

    @Override
    public String[] getSlotPreference() {
        return new String[]{"LARGE"};
    }

    @Override
    public String getVehicleType() {
        return "TRUCK";
    }
}

class ParkingLot {
    private static final Map<String, int[]> FEES = new HashMap<>();
    static {
        FEES.put("BIKE", new int[]{10, 5, 0});
        FEES.put("REGULAR", new int[]{30, 20, 15});
        FEES.put("LARGE", new int[]{50, 40, 25});
    }

    private int bikeSlots;
    private int regularSlots;
    private int largeSlots;
    private int maxStay;
    private Map<String, String> slotOccupancy;
    private Map<String, Vehicle> vehicles;
    private int totalEarned;
    private int refusedCount;

    public ParkingLot(int bikeSlots, int regularSlots, int largeSlots, int maxStay) {
        this.bikeSlots = bikeSlots;
        this.regularSlots = regularSlots;
        this.largeSlots = largeSlots;
        this.maxStay = maxStay;
        this.slotOccupancy = new HashMap<>();
        this.vehicles = new HashMap<>();
        this.totalEarned = 0;
        this.refusedCount = 0;
    }

    public void setMaxStay(int maxStay) {
        this.maxStay = maxStay;
    }

    private int getOccupiedSlots(String slotType) {
        int count = 0;
        for (String type : slotOccupancy.values()) {
            if (type.equals(slotType)) count++;
        }
        return count;
    }

    public int getFreeSlots(String slotType) {
        int total;
        switch (slotType) {
            case "BIKE": total = bikeSlots; break;
            case "REGULAR": total = regularSlots; break;
            case "LARGE": total = largeSlots; break;
            default: return 0;
        }
        return total - getOccupiedSlots(slotType);
    }

    public int getTotalVehicles() { return slotOccupancy.size(); }
    public int getTotalEarned() { return totalEarned; }
    public int getRefusedCount() { return refusedCount; }

    public void parkVehicle(Vehicle vehicle) throws ParkingFullException, EmptyPlateException {
        String plate = vehicle.getPlateNumber();

        if (plate.equals("-")) {
            refusedCount++;
            throw new EmptyPlateException("Empty plate");
        }

        if (vehicles.containsKey(plate) && vehicles.get(plate).isParked()) {
            refusedCount++;
            throw new ParkingFullException("Vehicle already in park");
        }

        String assignedSlot = null;
        for (String slotType : vehicle.getSlotPreference()) {
            if (getFreeSlots(slotType) > 0) {
                assignedSlot = slotType;
                break;
            }
        }

        if (assignedSlot == null) {
            refusedCount++;
            throw new ParkingFullException("No suitable slot available");
        }

        vehicle.park(assignedSlot);
        slotOccupancy.put(plate, assignedSlot);
        vehicles.put(plate, vehicle);
    }

    public void passTime(int hours) {
        List<String> toEvict = new ArrayList<>();

        for (Vehicle v : vehicles.values()) {
            if (v.isParked()) {
                v.addHours(hours);
                if (v.getHoursStood() >= maxStay) {
                    toEvict.add(v.getPlateNumber());
                }
            }
        }

        for (String plate : toEvict) {
            evictVehicle(plate);
        }
    }

    private void evictVehicle(String plate) {
        Vehicle v = vehicles.get(plate);
        if (v == null || !v.isParked()) return;

        int bill = calculateBill(v, maxStay, true);
        totalEarned += bill;

        v.evict();
        slotOccupancy.remove(plate);
    }

    public int leaveVehicle(String plate) throws VehicleNotFoundException {
        Vehicle v = vehicles.get(plate);
        if (v == null || !v.isParked()) {
            refusedCount++;
            throw new VehicleNotFoundException("Vehicle not found");
        }

        int bill = calculateBill(v, v.getHoursStood(), false);
        totalEarned += bill;

        v.leave();
        slotOccupancy.remove(plate);
        return bill;
    }

    public int getBill(String plate) throws VehicleNotFoundException {
        Vehicle v = vehicles.get(plate);
        if (v == null || !v.isParked()) {
            refusedCount++;
            throw new VehicleNotFoundException("Vehicle not found");
        }
        return calculateBill(v, v.getHoursStood(), false);
    }

    public String getSlotType(String plate) throws VehicleNotFoundException {
        Vehicle v = vehicles.get(plate);
        if (v == null || !v.isParked()) {
            refusedCount++;
            throw new VehicleNotFoundException("Vehicle not found");
        }
        return v.getCurrentSlotType();
    }

    private int calculateBill(Vehicle v, int hours, boolean isEviction) {
        String slotType = v.getCurrentSlotType();
        int[] fees = FEES.get(slotType);
        int firstHour = fees[0];
        int furtherHour = fees[1];
        int surcharge = fees[2];

        boolean applySurcharge = false;
        String vehicleType = v.getVehicleType();

        if (vehicleType.equals("BIKE") && !slotType.equals("BIKE")) {
            applySurcharge = true;
        } else if (vehicleType.equals("CAR") && !slotType.equals("REGULAR")) {
            applySurcharge = true;
        } else if (vehicleType.equals("TRUCK") && !slotType.equals("LARGE")) {
            applySurcharge = true;
        }

        int bill;
        if (isEviction) {
            int removalHours = (maxStay / 10) + (maxStay % 10 == 0 ? 0 : 1);
            int totalHours = maxStay + removalHours;
            bill = firstHour + (totalHours - 1) * furtherHour;
            if (applySurcharge) bill += surcharge;
        } else {
            int effectiveHours = Math.max(hours, 1);
            bill = firstHour + (effectiveHours - 1) * furtherHour;
            if (applySurcharge) bill += surcharge;
        }

        return v.getDiscountScheme().apply(bill);
    }
}

public class Main {

    private static ParkingLot parkingLot;
    private static int maxStay = 10;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (input.hasNextLine()) {
            String line = input.nextLine().trim();
            if (line.isEmpty()) continue;

            String[] fields = line.split(" ");
            String command = fields[0];

            try {
                switch (command) {
                    case "END": return;
                    case "SLOTS": handleSlots(fields); break;
                    case "MAXSTAY": handleMaxStay(fields); break;
                    case "BIKE": handlePark(fields, "BIKE"); break;
                    case "CAR": handlePark(fields, "CAR"); break;
                    case "TRUCK": handlePark(fields, "TRUCK"); break;
                    case "PASSTIME": handlePassTime(fields); break;
                    case "LEAVE": handleLeave(fields); break;
                    case "BILL": handleBill(fields); break;
                    case "SLOT": handleSlot(fields); break;
                    case "FREE": handleFree(fields); break;
                    case "COUNT": handleCount(); break;
                    case "EARNED": handleEarned(); break;
                    case "REFUSED": handleRefused(); break;
                    default: break;
                }
            } catch (Exception e) {
                // Refusals already counted
            }
        }
        input.close();
    }

    private static void handleSlots(String[] fields) {
        if (fields.length < 4) return;
        try {
            int bike = Integer.parseInt(fields[1]);
            int regular = Integer.parseInt(fields[2]);
            int large = Integer.parseInt(fields[3]);
            parkingLot = new ParkingLot(bike, regular, large, maxStay);
        } catch (NumberFormatException e) {}
    }

    private static void handleMaxStay(String[] fields) {
        if (fields.length < 2) return;
        try {
            maxStay = Integer.parseInt(fields[1]);
            if (parkingLot != null) {
                parkingLot.setMaxStay(maxStay);
            }
        } catch (NumberFormatException e) {}
    }

    private static void handlePark(String[] fields, String vehicleType) {
        if (fields.length < 3 || parkingLot == null) return;

        String plate = fields[1];
        String schemeName = fields[2];
        DiscountScheme discount = createDiscount(schemeName);

        Vehicle vehicle;
        switch (vehicleType) {
            case "BIKE": vehicle = new Bike(plate, discount); break;
            case "CAR":  vehicle = new Car(plate, discount); break;
            case "TRUCK": vehicle = new Truck(plate, discount); break;
            default: return;
        }

        try {
            parkingLot.parkVehicle(vehicle);
        } catch (ParkingFullException | EmptyPlateException e) {}
    }

    private static DiscountScheme createDiscount(String schemeName) {
        switch (schemeName) {
            case "STUDENT": return new StudentDiscount();
            case "WEEKEND": return new WeekendDiscount();
            default: return new NoDiscount();
        }
    }

    private static void handlePassTime(String[] fields) {
        if (fields.length < 2 || parkingLot == null) return;
        try {
            int hours = Integer.parseInt(fields[1]);
            parkingLot.passTime(hours);
        } catch (NumberFormatException e) {}
    }

    private static void handleLeave(String[] fields) {
        if (fields.length < 2 || parkingLot == null) return;
        try {
            parkingLot.leaveVehicle(fields[1]);
        } catch (VehicleNotFoundException e) {}
    }

    private static void handleBill(String[] fields) {
        if (fields.length < 2 || parkingLot == null) {
            System.out.println("NONE");
            return;
        }
        try {
            System.out.println(parkingLot.getBill(fields[1]));
        } catch (VehicleNotFoundException e) {
            System.out.println("NONE");
        }
    }

    private static void handleSlot(String[] fields) {
        if (fields.length < 2 || parkingLot == null) {
            System.out.println("NONE");
            return;
        }
        try {
            System.out.println(parkingLot.getSlotType(fields[1]));
        } catch (VehicleNotFoundException e) {
            System.out.println("NONE");
        }
    }

    private static void handleFree(String[] fields) {
        if (fields.length < 2 || parkingLot == null) return;
        String slotType = fields[1];
        if (slotType.equals("BIKE") || slotType.equals("REGULAR") || slotType.equals("LARGE")) {
            System.out.println(parkingLot.getFreeSlots(slotType));
        }
    }

    private static void handleCount() {
        if (parkingLot == null) return;
        System.out.println(parkingLot.getTotalVehicles());
    }

    private static void handleEarned() {
        if (parkingLot == null) return;
        System.out.println(parkingLot.getTotalEarned());
    }

    private static void handleRefused() {
        if (parkingLot == null) {
            System.out.println(0);
            return;
        }
        System.out.println(parkingLot.getRefusedCount());
    }
}