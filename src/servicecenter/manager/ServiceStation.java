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

    // Set ADT (Task 2) - for customer phone numbers
    Set<String> customerPhoneSet = new HashSet<>();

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

        // Sample data
        Vehicle v1 = new Vehicle("ABC-1234", "Car", "Toyota", "1500cc", "Petrol", "John", "0712345678");
        Vehicle v2 = new Vehicle("DEF-5678", "Van", "Nissan", "2000cc", "Diesel", "Jane", "0723456789");
        Vehicle v3 = new Vehicle("GHI-9012", "SUV", "Toyota Hilux", "2500cc", "Diesel", "John", "0712345678");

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

        // Sample customers
        customers.add(new Customer("John", "0712345678", "Colombo"));
        customers.add(new Customer("Jane", "0723456789", "Kandy"));
        customerPhoneSet.add("0712345678");
        customerPhoneSet.add("0723456789");

        Service s1 = new Service("S001", "ABC-1234", "Oil Change", new Date(), 5000);
        Service s2 = new Service("S002", "DEF-5678", "Tune-up", new Date(), 8000);
        Service s3 = new Service("S003", "ABC-1234", "Brake Service", new Date(), 6000);
        serviceQueue.add(s1);
        serviceQueue.add(s2);
        serviceQueue.add(s3);

        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║  🚗 VEHICLE SERVICE STATION       ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.println("  System Ready!");
        System.out.println("  Vehicle Types: " + String.join(", ", vehicleTypes));
        System.out.println("  Fuel Types: Petrol | Diesel");
        System.out.println("  📱 Customer identification: Phone Number");
    }

    public void displayMenu() {
        while (true) {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║  📋 MAIN MENU                      ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Register Vehicle               ║");
            System.out.println("║  2. Book Service (Queue)           ║");
            System.out.println("║  3. Process Service (Queue)        ║");
            System.out.println("║  4. View All Services              ║");
            System.out.println("║  5. Generate Bill                  ║");
            System.out.println("║  6. Undo Last Action (Stack)       ║");
            System.out.println("║  7. Data Structure Demo            ║");
            System.out.println("║  8. Algorithm Demo                 ║");
            System.out.println("║  9. View All Customers             ║");
            System.out.println("║ 10. Exit                          ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("  Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: registerVehicle(); break;
                case 2: bookService(); break;
                case 3: processService(); break;
                case 4: viewServices(); break;
                case 5: generateBill(); break;
                case 6: undoStack.undo(); break;
                case 7: dsDemo(); break;
                case 8: algoDemo(); break;
                case 9: viewAllCustomers(); break;
                case 10:
                    System.out.println("  🚗 Goodbye!");
                    return;
                default:
                    System.out.println("  ❌ Invalid!");
            }
        }
    }

    // ===== Helper: Find Customer by Phone =====
    Customer findCustomerByPhone(String phone) {
        for (Customer c : customers) {
            if (c.phone.equals(phone)) return c;
        }
        return null;
    }

    // ===== Helper: Get Vehicles by Phone =====
    List<Vehicle> getVehiclesByPhone(String phone) {
        List<Vehicle> result = new ArrayList<>();
        Vehicle[] all = vehicles.toArray();
        for (Vehicle v : all) {
            if (v.ownerPhone.equals(phone)) result.add(v);
        }
        return result;
    }

    // ===== 1. Register Vehicle =====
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

        System.out.print("  Owner Phone Number: ");
        String phone = sc.nextLine();

        Customer customer = findCustomerByPhone(phone);
        String ownerName;

        if (customer == null) {
            System.out.println("  ℹ️ New Customer! Please register.");
            System.out.print("  Enter Customer Name: ");
            ownerName = sc.nextLine();
            System.out.print("  Enter Address: ");
            String address = sc.nextLine();
            customers.add(new Customer(ownerName, phone, address));
            customerPhoneSet.add(phone);
            System.out.println("  ✅ Customer Registered!");
        } else {
            ownerName = customer.name;
            System.out.println("  ℹ️ Existing Customer: " + ownerName);
        }

        System.out.println("\n  Vehicle Types:");
        for (int i = 0; i < vehicleTypes.length; i++) {
            System.out.println("    " + (i + 1) + ". " + vehicleTypes[i]);
        }
        System.out.print("  Select (1-" + vehicleTypes.length + "): ");
        int t = sc.nextInt();
        sc.nextLine();

        System.out.print("  Model: ");
        String model = sc.nextLine();
        System.out.print("  Engine Capacity: ");
        String engine = sc.nextLine();

        System.out.println("\n  Fuel Type:");
        System.out.println("    1. Petrol");
        System.out.println("    2. Diesel");
        System.out.print("  Select (1-2): ");
        int f = sc.nextInt();
        sc.nextLine();
        String fuel = (f == 1) ? "Petrol" : "Diesel";

        Vehicle v = new Vehicle(num, vehicleTypes[t - 1], model, engine, fuel, ownerName, phone);

        vehicles.add(v);
        bst.insert(v);
        avl.insert(v);
        hashTable.put(v);
        undoStack.push("Registered: " + num);

        System.out.println("\n  ✅ Vehicle Registered!");
        System.out.println("  ┌─────────────────────────────────────┐");
        System.out.println("  │  Number : " + num);
        System.out.println("  │  Type   : " + vehicleTypes[t - 1]);
        System.out.println("  │  Model  : " + model);
        System.out.println("  │  Engine : " + engine);
        System.out.println("  │  Fuel   : " + fuel);
        System.out.println("  │  Owner  : " + ownerName);
        System.out.println("  └─────────────────────────────────────┘");
    }

    // ===== 2. Book Service =====
    void bookService() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║  🔧 BOOK SERVICE                   ║");
        System.out.println("╚══════════════════════════════════════╝");

        System.out.print("  Customer Phone: ");
        String phone = sc.nextLine();

        Customer customer = findCustomerByPhone(phone);
        if (customer == null) {
            System.out.println("  ❌ Customer not found!");
            return;
        }

        List<Vehicle> customerVehicles = getVehiclesByPhone(phone);
        if (customerVehicles.isEmpty()) {
            System.out.println("  ❌ No vehicles!");
            return;
        }

        System.out.println("\n  Your Vehicles:");
        for (int i = 0; i < customerVehicles.size(); i++) {
            Vehicle v = customerVehicles.get(i);
            System.out.println("    " + (i + 1) + ". " + v.number + " | " + v.model);
        }
        System.out.print("  Select: ");
        int vc = sc.nextInt();
        sc.nextLine();

        System.out.print("  Service ID: ");
        String id = sc.nextLine();

        System.out.println("\n  Service Categories:");
        for (int i = 0; i < categories.length; i++) {
            System.out.println("    " + (i + 1) + ". " + categories[i]);
        }
        System.out.print("  Select: ");
        int c = sc.nextInt();
        sc.nextLine();

        Service s = new Service(id, customerVehicles.get(vc - 1).number, categories[c - 1], new Date(), 5000 + (c - 1) * 1500);
        serviceQueue.add(s);
        undoStack.push("Booked: " + id);

        System.out.println("\n  ✅ Service Booked!");
        System.out.println("  📊 Queue Position: " + serviceQueue.size());
    }

    // ===== 3. Process Service =====
    void processService() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║  ⚙️ PROCESS SERVICE                ║");
        System.out.println("╚══════════════════════════════════════╝");

        if (serviceQueue.isEmpty()) {
            System.out.println("  ❌ No services!");
            return;
        }

        Service s = serviceQueue.remove();
        s.setCompleted(true);
        completedServices.add(s);
        undoStack.push("Processed: " + s.getServiceId());

        Vehicle v = vehicles.search(s.getVehicleNumber());
        String name = (v != null) ? v.ownerName : "Unknown";

        System.out.println("\n  ✅ Service Completed!");
        System.out.println("  ┌─────────────────────────────────────┐");
        System.out.println("  │  ID   : " + s.getServiceId());
        System.out.println("  │  Type : " + s.getServiceType());
        System.out.println("  │  Cost : Rs." + s.getCost());
        System.out.println("  │  Owner: " + name);
        System.out.println("  └─────────────────────────────────────┘");
        System.out.println("  📊 Remaining: " + serviceQueue.size());
    }

    // ===== 4. View Services =====
    void viewServices() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║  📋 ALL SERVICES                    ║");
        System.out.println("╚══════════════════════════════════════╝");

        System.out.println("\n  COMPLETED:");
        if (completedServices.isEmpty()) {
            System.out.println("    None");
        } else {
            for (int i = 0; i < completedServices.size(); i++) {
                Service s = completedServices.get(i);
                Vehicle v = vehicles.search(s.getVehicleNumber());
                System.out.println("    " + (i + 1) + ". " + s + " | " + (v != null ? v.ownerName : "Unknown"));
            }
        }

        System.out.println("\n  PENDING:");
        serviceQueue.display();

        double total = 0;
        for (Service s : completedServices) total += s.getCost();
        System.out.println("\n  💰 Total Revenue: Rs." + total);
    }

    // ===== 5. Generate Bill =====
    void generateBill() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║  🧾 GENERATE BILL                  ║");
        System.out.println("╚══════════════════════════════════════╝");

        System.out.print("  Customer Phone: ");
        String phone = sc.nextLine();

        Customer customer = findCustomerByPhone(phone);
        if (customer == null) {
            System.out.println("  ❌ Customer not found!");
            return;
        }

        List<Vehicle> customerVehicles = getVehiclesByPhone(phone);
        if (customerVehicles.isEmpty()) {
            System.out.println("  ❌ No vehicles!");
            return;
        }

        List<Service> allServices = new ArrayList<>();
        for (Vehicle v : customerVehicles) {
            for (Service s : completedServices) {
                if (s.getVehicleNumber().equals(v.number)) {
                    allServices.add(s);
                }
            }
        }

        if (allServices.isEmpty()) {
            System.out.println("  ❌ No services!");
            return;
        }

        double sub = 0;
        System.out.println("\n  ┌─────────────────────────────────────────────┐");
        System.out.println("  │  INVOICE                                     │");
        System.out.println("  ├─────────────────────────────────────────────┤");
        System.out.println("  │  Customer : " + customer.name);
        System.out.println("  │  Phone    : " + customer.phone);
        System.out.println("  │  Address  : " + customer.address);
        System.out.println("  ├─────────────────────────────────────────────┤");

        for (Service s : allServices) {
            System.out.printf("  │  %-15s Rs.%-7.2f│\n", s.getServiceType(), s.getCost());
            sub += s.getCost();
        }

        double charge = sub * 0.10;
        double total = sub + charge;
        System.out.println("  ├─────────────────────────────────────────────┤");
        System.out.printf("  │  Sub Total      Rs.%-7.2f│\n", sub);
        System.out.printf("  │  Service Charge Rs.%-7.2f│\n", charge);
        System.out.printf("  │  TOTAL          Rs.%-7.2f│\n", total);
        System.out.println("  └─────────────────────────────────────────────┘");
        System.out.println("  🚗 Thank You!");
    }

    // ===== 6. View All Customers =====
    void viewAllCustomers() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║  👥 ALL CUSTOMERS                  ║");
        System.out.println("╚══════════════════════════════════════╝");

        if (customers.isEmpty()) {
            System.out.println("  No customers.");
            return;
        }

        System.out.println("\n  ┌─────────────────────────────────────────────┐");
        System.out.printf("  │  %-3s %-15s %-12s %-10s│%n", "No", "Name", "Phone", "Vehicles");
        System.out.println("  ├─────────────────────────────────────────────┤");
        for (int i = 0; i < customers.size(); i++) {
            Customer c = customers.get(i);
            List<Vehicle> vList = getVehiclesByPhone(c.phone);
            System.out.printf("  │  %-3d %-15s %-12s %-10d│%n",
                    (i + 1), c.name, c.phone, vList.size());
        }
        System.out.println("  └─────────────────────────────────────────────┘");
        System.out.println("\n  Total: " + customers.size());
    }

    // ===== 7. Data Structure Demo =====
    void dsDemo() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║  📊 DATA STRUCTURE DEMO             ║");
        System.out.println("╚══════════════════════════════════════╝");

        System.out.println("\n  ┌─────────────────────────────────────┐");
        System.out.println("  │  TASK 1 - LINEAR DS                │");
        System.out.println("  ├─────────────────────────────────────┤");
        System.out.println("  │  Arrays:                           │");
        System.out.println("  │    Types: " + String.join(", ", vehicleTypes));
        System.out.println("  │  Linked List:                     │");
        vehicles.display();
        System.out.println("  │  Stack Size: " + undoStack.size());
        System.out.println("  │  Queue Size: " + serviceQueue.size());
        System.out.println("  └─────────────────────────────────────┘");

        System.out.println("\n  ┌─────────────────────────────────────┐");
        System.out.println("  │  TASK 2 - HASHING & SETS          │");
        System.out.println("  ├─────────────────────────────────────┤");
        hashTable.display();
        System.out.println("  │  Set ADT: " + customerPhoneSet);
        System.out.println("  └─────────────────────────────────────┘");

        System.out.println("\n  ┌─────────────────────────────────────┐");
        System.out.println("  │  TASK 5 - TREES                   │");
        System.out.println("  ├─────────────────────────────────────┤");
        bst.inorder();
        avl.inorder();
        System.out.println("  └─────────────────────────────────────┘");

        System.out.println("\n  ┌─────────────────────────────────────┐");
        System.out.println("  │  TASK 6 - GRAPHS                  │");
        System.out.println("  ├─────────────────────────────────────┤");
        graph.display();
        graph.bfs("Main");
        graph.dfs("Main");
        System.out.println("  └─────────────────────────────────────┘");
    }

    // ===== 8. Algorithm Demo =====
    void algoDemo() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║  ⚡ ALGORITHM DEMO                 ║");
        System.out.println("╚══════════════════════════════════════╝");

        if (completedServices.isEmpty()) {
            System.out.println("  ❌ No services!");
            return;
        }

        Service[] arr = completedServices.toArray(new Service[0]);

        System.out.println("\n  ┌─────────────────────────────────────┐");
        System.out.println("  │  LINEAR SEARCH                     │");
        System.out.println("  ├─────────────────────────────────────┤");
        long start = System.nanoTime();
        int idx = Search.linearSearch(arr, arr[0].getVehicleNumber());
        long end = System.nanoTime();
        System.out.println("  │  Time: " + (end - start) + " ns");
        System.out.println("  │  Found: " + arr[idx].getServiceId());
        System.out.println("  └─────────────────────────────────────┘");

        System.out.println("\n  ┌─────────────────────────────────────┐");
        System.out.println("  │  SORTING ALGORITHMS               │");
        System.out.println("  ├─────────────────────────────────────┤");

        Service[] a1 = arr.clone(), a2 = arr.clone(), a3 = arr.clone(), a4 = arr.clone(), a5 = arr.clone();

        start = System.nanoTime(); Sort.bubbleSort(a1); end = System.nanoTime();
        System.out.println("  │  Bubble Sort    : " + (end - start) + " ns");

        start = System.nanoTime(); Sort.selectionSort(a2); end = System.nanoTime();
        System.out.println("  │  Selection Sort : " + (end - start) + " ns");

        start = System.nanoTime(); Sort.insertionSort(a3); end = System.nanoTime();
        System.out.println("  │  Insertion Sort : " + (end - start) + " ns");

        start = System.nanoTime(); Sort.mergeSort(a4); end = System.nanoTime();
        System.out.println("  │  Merge Sort     : " + (end - start) + " ns");

        start = System.nanoTime(); Sort.quickSort(a5); end = System.nanoTime();
        System.out.println("  │  Quick Sort     : " + (end - start) + " ns");

        System.out.println("  └─────────────────────────────────────┘");
        Sort.showComplexity();
    }
}