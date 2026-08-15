package servicecenter.manager;

import servicecenter.model.*;
import servicecenter.datastructures.*;
import servicecenter.algorithms.*;

import java.util.*;

public class ServiceStation {
    // ===== Arrays (Task 1) =====
    public String[] services = {
            "Full Service",
            "Body Wash",
            "Interior Clean",
            "Oil & Filter Change",
            "Wheel Alignment",
            "Engine Tune-up",
            "Vehicle Inspection Report"
    };

    public String[] vehicleTypes = {"Car", "Van", "Bus", "Lorry", "Cab", "SUV"};

    // ===== Vehicle Type based pricing (Task 2) =====
    public double[][] servicePrices = {
            {20000, 24000, 42000, 45000, 29000, 32000},
            {1000, 1500, 2500, 2500, 1200, 1200},
            {8000, 10000, 15000, 5500, 8000, 12000},
            {15000, 16000, 35000, 37000, 18500, 20500},
            {2500, 2500, 3500, 3500, 2500, 2500},
            {10000, 20000, 25000, 25000, 20000, 23000},
            {5000, 5500, 6500, 6500, 5000, 7000}
    };

    // ===== Data Structures (Public for UI access) =====
    public VehicleLinkedList vehicles = new VehicleLinkedList();      // Task 1
    public ServiceQueue serviceQueue = new ServiceQueue();           // Task 1
    public UndoStack undoStack = new UndoStack();                   // Task 1
    public VehicleBST bst = new VehicleBST();                       // Task 5
    public VehicleAVL avl = new VehicleAVL();                       // Task 5
    public VehicleHashTable hashTable = new VehicleHashTable();     // Task 2
    public ServiceGraph graph = new ServiceGraph();                 // Task 6

    // ===== Set ADT (Task 2) =====
    public Set<String> customerPhoneSet = new HashSet<>();

    // ===== Collections =====
    public List<Customer> customers = new ArrayList<>();
    public List<Service> completedServices = new ArrayList<>();
    public Scanner sc = new Scanner(System.in);

    // ===== Constructor =====
    public ServiceStation() {
        // ===== Setup Graph (Task 6) =====
        graph.addVertex("Main Branch Padukka");
        graph.addVertex("City Branch Maharagama");
        graph.addVertex("Colombo Branch");
        graph.addEdge("Main Branch Padukka", "City Branch Maharagama");
        graph.addEdge("Main Branch Padukka", "Colombo Branch");
        graph.addEdge("City Branch Maharagama", "Colombo Branch");

        // ===== Sample Vehicles =====
        Vehicle v1 = new Vehicle("ABC-1234", "Car", "Hyundai", "1500cc", "Petrol", "Dhananjaya", "0712345678");
        Vehicle v2 = new Vehicle("PI-5678", "Van", "Toyota KDH", "2500cc", "Diesel", "Dinuja", "0723456789");
        Vehicle v3 = new Vehicle("PH-7012", "Cab", "Toyota Hilux", "3000cc", "Diesel", "Chanuka", "0772345678");
        Vehicle v4 = new Vehicle("LO-9013", "Lorry", "TATA", "5000cc", "Diesel", "Randila", "0712386423");
        Vehicle v5 = new Vehicle("CAA-9013", "SUV", "Nissan patrol", "3500cc", "Diesel", "Manula", "0719876542");

        // ===== Add to All Data Structures =====
        vehicles.add(v1);
        vehicles.add(v2);
        vehicles.add(v4);
        vehicles.add(v3);
        vehicles.add(v5);

        bst.insert(v1);
        bst.insert(v2);
        bst.insert(v4);
        bst.insert(v3);
        bst.insert(v5);

        avl.insert(v1);
        avl.insert(v3);
        avl.insert(v5);
        avl.insert(v2);
        avl.insert(v4);

        hashTable.put(v1);
        hashTable.put(v2);
        hashTable.put(v4);
        hashTable.put(v3);
        hashTable.put(v5);

        // ===== Sample Customers =====
        customers.add(new Customer("Dhananjaya", "0712345678", "Panadura"));
        customers.add(new Customer("Dinuja", "0723456789", "Kuruwita"));
        customers.add(new Customer("Chanuka", "0772345678", "Matale"));
        customers.add(new Customer("Randila", "0712386423", "Matara"));
        customers.add(new Customer("Manula", "0719876542", "Anuradhapura"));

        customerPhoneSet.add("0712345678");
        customerPhoneSet.add("0723456789");
        customerPhoneSet.add("0772345678");
        customerPhoneSet.add("0712386423");
        customerPhoneSet.add("0719876542");

        // ===== Sample Services (Queue) =====
        Service s1 = new Service("S001", "ABC-1234", "Oil & Filter Change", new Date(), 15000);
        Service s2 = new Service("S002", "PI-5678", "Full Service", new Date(), 24000);
        Service s3 = new Service("S003", "PH-7012", "Vehicle Inspection Report", new Date(), 5000);
        Service s4 = new Service("S004", "CAA-9013", "Wheel Alignment", new Date(), 2500);

        serviceQueue.add(s1);
        serviceQueue.add(s2);
        serviceQueue.add(s3);
        serviceQueue.add(s4);

        // ===== Console Output (For Testing) =====
        System.out.println("  ╔══════════════════════════════════════╗");
        System.out.println("  ║       AutoCare Service Center        ║");
        System.out.println("  ║  Vehicle Service Management System   ║");
        System.out.println("  ╚══════════════════════════════════════╝");
        System.out.println("           Welcome, Administrator         ");
        System.out.println("                                          ");
        System.out.println("           System Status : ONLINE         ");
        System.out.println("     Developed & Maintained By Group 38   ");
    }

    // ===== Public Methods for UI =====

    public Customer findCustomerByPhone(String phone) {
        if (phone == null) return null;
        String trimmed = phone.trim();
        for (Customer c : customers) {
            if (c.phone != null && c.phone.trim().equals(trimmed)) {
                return c;
            }
        }
        return null;
    }

    public List<Vehicle> getVehiclesByPhone(String phone) {
        List<Vehicle> result = new ArrayList<>();
        if (phone == null) return result;
        String trimmed = phone.trim();
        Vehicle[] all = vehicles.toArray();
        for (Vehicle v : all) {
            if (v.ownerPhone != null && v.ownerPhone.trim().equals(trimmed)) {
                result.add(v);
            }
        }
        return result;
    }
}