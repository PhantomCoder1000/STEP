package Week1and2;

public class ParkingLot {
    private String[] spots = new String[10];
    private int capacity = 10;

    // Returns the spot index or -1 if full
    public int park(String licensePlate) {
        int hash = Math.abs(licensePlate.hashCode()) % capacity;
        int startIndex = hash;

        // Linear Probing: Look for next empty spot
        while (spots[hash] != null) {
            hash = (hash + 1) % capacity;
            if (hash == startIndex) return -1; // Lot is full
        }

        spots[hash] = licensePlate;
        return hash;
    }

    public static void main(String[] args) {
        ParkingLot pl = new ParkingLot();
        String[] cars = {"ABC-123", "XYZ-789", "ABC-123"}; // Note: Same hash logic might cause collision

        for (String car : cars) {
            int spot = pl.park(car);
            if (spot != -1) {
                System.out.println("Parked " + car + " at spot " + spot);
            } else {
                System.out.println("Parking lot full! Could not park " + car);
            }
        }
    }
}