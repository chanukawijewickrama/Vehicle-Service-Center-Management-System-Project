package servicecenter.manager;

import servicecenter.model.*;
import servicecenter.datastructures.*;
import servicecenter.algorithms.*;

import java.util.*;

public class ServiceStation {
    // Arrays (Task 1)
    String[] categories = {"Oil Change", "Tune-up", "Brake Service", "Engine Repair", "Tire Replacement"};
    String[] vehicleTypes = {"Car", "Van", "Bus", "Lorry", "Cab", "SUV"};

    // Data Structures
    VehicleLinkedList vehicles = new VehicleLinkedList();
    ServiceQueue serviceQueue = new ServiceQueue();
    UndoStack undoStack = new UndoStack();
    VehicleBST bst = new VehicleBST();
    VehicleAVL avl = new VehicleAVL();
    VehicleHashTable hashTable = new VehicleHashTable();
    ServiceGraph graph = new ServiceGraph();

    // Set ADT (Task 2) - for customer IDs
    Set<String> customerIds = new HashSet<>();

    // Collections
    List<Customer> customers = new ArrayList<>();
    List<Service> completedServices = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public ServiceStation() {
        // Setup graph
        graph.addVertex("Main");
        graph.addVertex("City");
        graph.addVertex("Airport");
        graph.addEdge("Main", "City");
        graph.addEdge("Main", "Airport");

        // Sample data - Updated with new fields
        Vehicle v1 = new Vehicle("ABC-1234", "Car", "Toyota", "1500cc", "Petrol", "John", "0712345678");
        Vehicle v2 = new Vehicle("DEF-5678", "Van", "Nissan", "2000cc", "Diesel", "Jane", "0723456789");
        Vehicle v3 = new Vehicle("GHI-9012", "SUV", "Toyota Hilux", "2500cc", "Diesel", "Bob", "0734567890");

        vehicles.add(v1);
        vehicles.add(v2);
        vehicles.add(v3);
        bst.insert(v1);
        bst.insert(v2);
        bst.insert(v3);
        avl.insert(v1);
        avl.insert(v2);
        avl.insert(v3);
        hashTable.put(v1);
        hashTable.put(v2);
        hashTable.put(v3);

        customers.add(new Customer("C001", "John", "0712345678", "Colombo"));
        customers.add(new Customer("C002", "Jane", "0723456789", "Kandy"));
        customers.add(new Customer("C003", "Bob", "0734567890", "Galle"));
        customerIds.add("C001");
        customerIds.add("C002");
        customerIds.add("C003");

        Service s1 = new Service("S001", "ABC-1234", "Oil Change", new Date(), 5000);
        Service s2 = new Service("S002", "DEF-5678", "Tune-up", new Date(), 8000);
        serviceQueue.add(s1);
        serviceQueue.add(s2);

        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║  🚗 VEHICLE SERVICE STATION       ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.println("  System Ready!");
        System.out.println("  Vehicle Types: " + String.join(", ", vehicleTypes));
        System.out.println("  Fuel Types: Petrol | Diesel");
    }

    public void displayMenu() {
        while (true) {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║  📋 MAIN MENU                      ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Register Vehicle               ║");
            System.out.println("║  2. Register Customer              ║");
            System.out.println("║  3. Book Service (Queue)           ║");
            System.out.println("║  4. Process Service (Queue)        ║");
            System.out.println("║  5. View All Services              ║");
            System.out.println("║  6. Generate Bill                  ║");
            System.out.println("║  7. Undo Last Action (Stack)       ║");
            System.out.println("║  8. Data Structure Demo            ║");
            System.out.println("║  9. Algorithm Demo                 ║");
            System.out.println("║ 10. Exit                          ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("  Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: registerVehicle(); break;
                case 2: registerCustomer(); break;
                case 3: bookService(); break;
                case 4: processService(); break;
                case 5: viewServices(); break;
                case 6: generateBill(); break;
                case 7: undoStack.undo(); break;
                case 8: dsDemo(); break;
                case 9: algoDemo(); break;
                case 10:
                    System.out.println("  🚗 Goodbye!");
                    return;
                default:
                    System.out.println("  ❌ Invalid!");
            }
        }
    }

    // ===== 1. Register Vehicle (Updated) =====
    void registerVehicle() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║  🚗 REGISTER VEHICLE               ║");
        System.out.println("╚══════════════════════════════════════╝");

        System.out.print("  Vehicle Number: ");
        String num = sc.nextLine();

        if (vehicles.search(num) != null) {
            System.out.println("  ❌ Vehicle already exists!");
            return;
        }

        // Vehicle Type Selection
        System.out.println("\n  Vehicle Types (Array - Task 1):");
        for (int i = 0; i < vehicleTypes.length; i++) {
            System.out.println("    " + (i + 1) + ". " + vehicleTypes[i]);
        }
        System.out.print("  Select Vehicle Type (1-" + vehicleTypes.length + "): ");
        int t = sc.nextInt();
        sc.nextLine();
        String type = vehicleTypes[t - 1];

        System.out.print("  Model: ");
        String model = sc.nextLine();

        // Engine Capacity
        System.out.print("  Engine Capacity (e.g., 1500cc, 2000cc, 2500cc): ");
        String engineCapacity = sc.nextLine();

        // Fuel Type Selection
        System.out.println("\n  Fuel Type:");
        System.out.println("    1. Petrol");
        System.out.println("    2. Diesel");
        System.out.print("  Select Fuel Type (1-2): ");
        int f = sc.nextInt();
        sc.nextLine();
        String fuelType = (f == 1) ? "Petrol" : "Diesel";

        System.out.print("  Owner Name: ");
        String owner = sc.nextLine();
        System.out.print("  Owner Phone: ");
        String phone = sc.nextLine();

        Vehicle v = new Vehicle(num, type, model, engineCapacity, fuelType, owner, phone);

        // Add to all data structures
        vehicles.add(v);
        bst.insert(v);
        avl.insert(v);
        hashTable.put(v);
        undoStack.push("Registered: " + num);

        System.out.println("\n  ✅ Vehicle Registered Successfully!");
        System.out.println("  ┌─────────────────────────────────────┐");
        System.out.println("  │  Vehicle Details:                  │");
        System.out.println("  │  Number    : " + num);
        System.out.println("  │  Type      : " + type);
        System.out.println("  │  Model     : " + model);
        System.out.println("  │  Engine    : " + engineCapacity);
        System.out.println("  │  Fuel      : " + fuelType);
        System.out.println("  │  Owner     : " + owner);
        System.out.println("  └─────────────────────────────────────┘");
    }

    // ===== 2. Register Customer =====
    void registerCustomer() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║  👤 REGISTER CUSTOMER              ║");
        System.out.println("╚══════════════════════════════════════╝");

        System.out.print("  Customer ID: ");
        String id = sc.nextLine();

        if (customerIds.contains(id)) {
            System.out.println("  ❌ ID already exists! (Set ADT - Task 2)");
            return;
        }

        System.out.print("  Name: ");
        String name = sc.nextLine();
        System.out.print("  Phone: ");
        String phone = sc.nextLine();
        System.out.print("  Address: ");
        String address = sc.nextLine();

        customers.add(new Customer(id, name, phone, address));
        customerIds.add(id);
        undoStack.push("Registered customer: " + id);

        System.out.println("\n  ✅ Customer Registered Successfully!");
    }

    // ===== 3. Book Service (Queue - Task 1) =====
    void bookService() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║  🔧 BOOK SERVICE (Queue - Task 1)  ║");
        System.out.println("╚══════════════════════════════════════╝");

        System.out.print("  Service ID (eg: S001 ): ");
        String id = sc.nextLine();
        System.out.print("  Vehicle Number (eg: ABC-####): ");
        String num = sc.nextLine();

        if (vehicles.search(num) == null) {
            System.out.println("  ❌ Vehicle not found!");
            return;
        }

        System.out.println("\n  Available Service Categories (Array - Task 1):");
        for (int i = 0; i < categories.length; i++) {
            System.out.println("    " + (i + 1) + ". " + categories[i]);
        }
        System.out.print("  Select Service (1-" + categories.length + "): ");
        int c = sc.nextInt();
        sc.nextLine();

        Service s = new Service(id, num, categories[c - 1], new Date(), 5000 + (c - 1) * 1500);
        serviceQueue.add(s);
        undoStack.push("Booked: " + id);

        System.out.println("\n  ✅ Service Booked Successfully!");
        System.out.println("  📊 Queue Position: " + serviceQueue.size());
    }

    // ===== 4. Process Service (Queue - Task 1) =====
    void processService() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║  ⚙️ PROCESS SERVICE (Queue - Task 1)║");
        System.out.println("╚══════════════════════════════════════╝");

        if (serviceQueue.isEmpty()) {
            System.out.println("  ❌ No services in queue!");
            return;
        }

        Service s = serviceQueue.remove();
        if (s != null) {
            s.setCompleted(true);
            completedServices.add(s);
            undoStack.push("Processed: " + s.getServiceId());

            System.out.println("\n  ┌─────────────────────────────────────┐");
            System.out.println("  │  SERVICE COMPLETED                  │");
            System.out.println("  ├─────────────────────────────────────┤");
            System.out.println("  │  ID   : " + s.getServiceId());
            System.out.println("  │  Type : " + s.getServiceType());
            System.out.println("  │  Cost : Rs." + s.getCost());
            System.out.println("  └─────────────────────────────────────┘");
            System.out.println("\n  ✅ Service Processed Successfully!");
            System.out.println("  📊 Remaining in Queue: " + serviceQueue.size());
        }
    }

    // ===== 5. View All Services =====
    void viewServices() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║  📋 ALL SERVICES                    ║");
        System.out.println("╚══════════════════════════════════════╝");

        System.out.println("\n  COMPLETED SERVICES:");
        if (completedServices.isEmpty()) {
            System.out.println("    None");
        } else {
            for (int i = 0; i < completedServices.size(); i++) {
                System.out.println("    " + (i + 1) + ". " + completedServices.get(i));
            }
        }

        System.out.println("\n  PENDING SERVICES (Queue - Task 1):");
        serviceQueue.display();

        double total = 0;
        for (Service s : completedServices) {
            total += s.getCost();
        }
        System.out.println("\n  💰 Total Revenue: Rs." + total);
    }

    // ===== 6. Generate Bill =====
    void generateBill() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║  🧾 GENERATE BILL                  ║");
        System.out.println("╚══════════════════════════════════════╝");

        System.out.print("  Vehicle Number: ");
        String num = sc.nextLine();

        Vehicle[] vArr = vehicles.toArray();
        int idx = Search.linearSearch(vArr, num);

        if (idx == -1) {
            System.out.println("  ❌ Vehicle not found! (Linear Search - Task 3)");
            return;
        }

        Vehicle v = vArr[idx];
        List<Service> list = new ArrayList<>();
        for (Service s : completedServices) {
            if (s.getVehicleNumber().equals(num)) list.add(s);
        }

        if (list.isEmpty()) {
            System.out.println("  ❌ No services found for this vehicle!");
            return;
        }

        double sub = 0;
        System.out.println("\n  ┌─────────────────────────────────────────────┐");
        System.out.println("  │  INVOICE                                     │");
        System.out.println("  ├─────────────────────────────────────────────┤");
        System.out.println("  │  Vehicle    : " + v.number);
        System.out.println("  │  Type       : " + v.type);
        System.out.println("  │  Model      : " + v.model);
        System.out.println("  │  Engine     : " + v.engineCapacity);
        System.out.println("  │  Fuel       : " + v.fuelType);
        System.out.println("  │  Owner      : " + v.ownerName);
        System.out.println("  ├─────────────────────────────────────────────┤");

        for (Service s : list) {
            System.out.printf("  │  %-20s Rs.%-7.2f│\n", s.getServiceType(), s.getCost());
            sub += s.getCost();
        }

        double charge = sub * 0.10;
        double total = sub + charge;
        System.out.println("  ├─────────────────────────────────────────────┤");
        System.out.printf("  │  Sub Total          Rs.%-7.2f│\n", sub);
        System.out.printf("  │  Service Charge     Rs.%-7.2f│\n", charge);
        System.out.printf("  │  TOTAL              Rs.%-7.2f│\n", total);
        System.out.println("  └─────────────────────────────────────────────┘");
        System.out.println("  🚗 Thank You!");
    }

    // ===== 7. Undo Last Action (Stack - Task 1) =====
    // Already handled in menu

    // ===== 8. Data Structure Demo (Task 1,2,5,6) =====
    void dsDemo() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║  📊 DATA STRUCTURE DEMO             ║");
        System.out.println("║  (Task 1, 2, 5, 6)                 ║");
        System.out.println("╚══════════════════════════════════════╝");

        System.out.println("\n  ┌─────────────────────────────────────────────┐");
        System.out.println("  │  TASK 1 - LINEAR DS                        │");
        System.out.println("  ├─────────────────────────────────────────────┤");
        System.out.println("  │  ARRAYS:                                   │");
        System.out.println("  │    Categories: " + String.join(", ", categories));
        System.out.println("  │    Vehicle Types: " + String.join(", ", vehicleTypes));
        System.out.println("  │  LINKED LIST:                             │");
        vehicles.display();
        System.out.println("  │  STACK:                                   │");
        System.out.println("  │    Size: " + undoStack.size());
        System.out.println("  │  QUEUE:                                   │");
        System.out.println("  │    Size: " + serviceQueue.size());
        System.out.println("  └─────────────────────────────────────────────┘");

        System.out.println("\n  ┌─────────────────────────────────────────────┐");
        System.out.println("  │  TASK 2 - HASHING & SETS                  │");
        System.out.println("  ├─────────────────────────────────────────────┤");
        hashTable.display();
        System.out.println("  │  SET ADT:                                 │");
        System.out.println("  │    Customer IDs: " + customerIds);
        System.out.println("  └─────────────────────────────────────────────┘");

        System.out.println("\n  ┌─────────────────────────────────────────────┐");
        System.out.println("  │  TASK 5 - TREES                            │");
        System.out.println("  ├─────────────────────────────────────────────┤");
        bst.inorder();
        avl.inorder();
        System.out.println("  └─────────────────────────────────────────────┘");

        System.out.println("\n  ┌─────────────────────────────────────────────┐");
        System.out.println("  │  TASK 6 - GRAPHS                          │");
        System.out.println("  ├─────────────────────────────────────────────┤");
        graph.display();
        graph.bfs("Main");
        graph.dfs("Main");
        System.out.println("  └─────────────────────────────────────────────┘");
    }

    // ===== 9. Algorithm Demo (Task 3) =====
    void algoDemo() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║  ⚡ ALGORITHM DEMO (Task 3)        ║");
        System.out.println("╚══════════════════════════════════════╝");

        if (completedServices.isEmpty()) {
            System.out.println("  ❌ No services! Process some first.");
            return;
        }

        Service[] arr = completedServices.toArray(new Service[0]);

        System.out.println("\n  ┌─────────────────────────────────────────────┐");
        System.out.println("  │  SEARCHING                                 │");
        System.out.println("  ├─────────────────────────────────────────────┤");
        long start = System.nanoTime();
        int idx = Search.linearSearch(arr, arr[0].getVehicleNumber());
        long end = System.nanoTime();
        System.out.println("  │  Linear Search: " + (end - start) + " ns");
        System.out.println("  │    Found: " + arr[idx].getServiceId());
        System.out.println("  │    Complexity: O(n)");
        System.out.println("  └─────────────────────────────────────────────┘");

        System.out.println("\n  ┌─────────────────────────────────────────────┐");
        System.out.println("  │  SORTING (All 5 Algorithms)               │");
        System.out.println("  ├─────────────────────────────────────────────┤");

        Service[] a1 = arr.clone();
        Service[] a2 = arr.clone();
        Service[] a3 = arr.clone();
        Service[] a4 = arr.clone();
        Service[] a5 = arr.clone();

        start = System.nanoTime();
        Sort.bubbleSort(a1);
        end = System.nanoTime();
        System.out.println("  │  Bubble Sort    : " + (end - start) + " ns");

        start = System.nanoTime();
        Sort.selectionSort(a2);
        end = System.nanoTime();
        System.out.println("  │  Selection Sort : " + (end - start) + " ns");

        start = System.nanoTime();
        Sort.insertionSort(a3);
        end = System.nanoTime();
        System.out.println("  │  Insertion Sort : " + (end - start) + " ns");

        start = System.nanoTime();
        Sort.mergeSort(a4);
        end = System.nanoTime();
        System.out.println("  │  Merge Sort     : " + (end - start) + " ns");

        start = System.nanoTime();
        Sort.quickSort(a5);
        end = System.nanoTime();
        System.out.println("  │  Quick Sort     : " + (end - start) + " ns");

        System.out.println("  └─────────────────────────────────────────────┘");

        Sort.showComplexity();
    }
}