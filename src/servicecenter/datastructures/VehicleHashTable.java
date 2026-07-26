package servicecenter.datastructures;

import servicecenter.model.Vehicle;
import java.util.LinkedList;

public class VehicleHashTable {
    LinkedList<Vehicle>[] table;
    int size;

    @SuppressWarnings("unchecked")
    public VehicleHashTable() {
        table = new LinkedList[10];
        for (int i = 0; i < 10; i++) table[i] = new LinkedList<>();
        size = 0;
    }

    int hash(String key) {
        return Math.abs(key.hashCode()) % 10;
    }

    public void put(Vehicle v) {
        int index = hash(v.number);
        for (Vehicle veh : table[index]) {
            if (veh.number.equals(v.number)) {
                // System.out.println("  ⚠️ Already exists!");
                return;
            }
        }
        table[index].add(v);
        size++;
        // System.out.println("  ✅ Added to Hash Table (Bucket: " + index + ")");
    }

    public Vehicle get(String number) {
        int index = hash(number);
        for (Vehicle v : table[index]) {
            if (v.number.equals(number)) return v;
        }
        return null;
    }

    public void display() {
        if (size == 0) {
            System.out.println("  Hash Table is empty");
            return;
        }
        System.out.println("  Hash Table (Total: " + size + "):");
        for (int i = 0; i < table.length; i++) {
            System.out.print("  Bucket " + i + ": ");
            if (table[i].isEmpty()) {
                System.out.println("empty");
            } else {
                System.out.println();
                for (Vehicle v : table[i]) {
                    System.out.println("      " + v);
                }
            }
        }
    }

    public void stats() {
        int max = 0, empty = 0;
        for (int i = 0; i < table.length; i++) {
            int s = table[i].size();
            if (s > max) max = s;
            if (s == 0) empty++;
        }
        System.out.println("  === Hash Table Stats ===");
        System.out.println("  Total: " + size);
        System.out.println("  Buckets: 10");
        System.out.println("  Empty buckets: " + empty);
        System.out.println("  Max bucket size: " + max);
        System.out.println("  Load factor: " + (double) size / 10);
        System.out.println("  Collision: Chaining");
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }
}