package servicecenter.datastructures;

import servicecenter.model.Vehicle;
import java.util.LinkedList;
import java.util.HashSet;
import java.util.Set;

public class VehicleHashTable {
    private static final int DEFAULT_SIZE = 10;
    private LinkedList<Vehicle>[] table;
    private Set<String> vehicleNumberSet;  // Set ADT for duplicate prevention
    private int size;

    // Constructor
    @SuppressWarnings("unchecked")
    public VehicleHashTable() {
        this(DEFAULT_SIZE);
    }

    @SuppressWarnings("unchecked")
    public VehicleHashTable(int capacity) {
        table = new LinkedList[capacity];
        for (int i = 0; i < capacity; i++) {
            table[i] = new LinkedList<>();
        }
        vehicleNumberSet = new HashSet<>();
        size = 0;
    }

    // Hash Function
    private int hash(String key) {
        return Math.abs(key.hashCode()) % table.length;
    }

    // Put vehicle into hash table
    public void put(Vehicle vehicle) {
        String vehicleNumber = vehicle.getVehicleNumber();

        // Check for duplicate using Set ADT
        if (vehicleNumberSet.contains(vehicleNumber)) {
            System.out.println("Vehicle " + vehicleNumber + " already exists!");
            return;
        }

        int index = hash(vehicleNumber);
        table[index].add(vehicle);
        vehicleNumberSet.add(vehicleNumber);
        size++;
        System.out.println("Vehicle " + vehicleNumber + " added successfully!");
    }

    // Get vehicle by vehicle number
    public Vehicle get(String vehicleNumber) {
        int index = hash(vehicleNumber);
        LinkedList<Vehicle> bucket = table[index];

        for (Vehicle vehicle : bucket) {
            if (vehicle.getVehicleNumber().equals(vehicleNumber)) {
                return vehicle;
            }
        }
        return null;
    }

    // Remove vehicle by vehicle number
    public boolean remove(String vehicleNumber) {
        int index = hash(vehicleNumber);
        LinkedList<Vehicle> bucket = table[index];

        for (Vehicle vehicle : bucket) {
            if (vehicle.getVehicleNumber().equals(vehicleNumber)) {
                bucket.remove(vehicle);
                vehicleNumberSet.remove(vehicleNumber);
                size--;
                System.out.println("Vehicle " + vehicleNumber + " removed!");
                return true;
            }
        }
        System.out.println("Vehicle " + vehicleNumber + " not found!");
        return false;
    }

    // Check if vehicle exists
    public boolean contains(String vehicleNumber) {
        return vehicleNumberSet.contains(vehicleNumber);
    }

    // Display all vehicles
    public void displayAll() {
        if (size == 0) {
            System.out.println("Hash table is empty!");
            return;
        }

        System.out.println("=== Hash Table Contents ===");
        System.out.println("Total vehicles: " + size);
        System.out.println("Table size: " + table.length);

        for (int i = 0; i < table.length; i++) {
            System.out.print("Bucket " + i + ": ");
            if (table[i].isEmpty()) {
                System.out.println("empty");
            } else {
                System.out.println();
                for (Vehicle vehicle : table[i]) {
                    System.out.println("    " + vehicle);
                }
            }
        }
    }

    // Get size
    public int size() {
        return size;
    }

    // Check if empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Clear all
    public void clear() {
        for (int i = 0; i < table.length; i++) {
            table[i].clear();
        }
        vehicleNumberSet.clear();
        size = 0;
    }

    // Get all vehicle numbers (for Set ADT demonstration)
    public Set<String> getVehicleNumbers() {
        return new HashSet<>(vehicleNumberSet);
    }

    // Display collision statistics
    public void displayStatistics() {
        int maxBucketSize = 0;
        int emptyBuckets = 0;

        for (int i = 0; i < table.length; i++) {
            int bucketSize = table[i].size();
            if (bucketSize > maxBucketSize) {
                maxBucketSize = bucketSize;
            }
            if (bucketSize == 0) {
                emptyBuckets++;
            }
        }

        System.out.println("=== Hash Table Statistics ===");
        System.out.println("Total vehicles: " + size);
        System.out.println("Number of buckets: " + table.length);
        System.out.println("Empty buckets: " + emptyBuckets);
        System.out.println("Max bucket size: " + maxBucketSize);
        System.out.println("Load factor: " + (double) size / table.length);
        System.out.println("Collisions occurred: " + (size - (table.length - emptyBuckets)));
    }
}