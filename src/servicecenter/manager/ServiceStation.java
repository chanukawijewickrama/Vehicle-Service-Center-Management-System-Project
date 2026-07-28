package servicecenter.manager;

import servicecenter.model.*;
import servicecenter.datastructures.*;
import servicecenter.algorithms.*;

import java.util.*;

public class ServiceStation {
    // Arrays (Task 1)
    String[] services = {
            "Full Service",
            "Body Wash",
            "Interior Clean",
            "Oil & Filter Change",
            "Wheel Alignment",
            "Petrol Engine Tune-up",
            "Vehicle Inspection Report"
    };

    String[] vehicleTypes = {"Car", "Van", "Bus", "Lorry", "Cab", "SUV"};

    // Vehicle Type based pricing
    double[][] servicePrices = {
            {8000, 10000, 15000, 12000, 9000, 11000},
            {2000, 2500, 3500, 3000, 2200, 2800},
            {3000, 3500, 5000, 4500, 3200, 4000},
            {5000, 6000, 9000, 7500, 5500, 6500},
            {2500, 3000, 4500, 4000, 2800, 3500},
            {7000, 8000, 12000, 10000, 7500, 9000},
            {3000, 3500, 5000, 4500, 3200, 4000}
    };

    // Data Structures
    VehicleLinkedList vehicles = new VehicleLinkedList();
    ServiceQueue serviceQueue = new ServiceQueue();
    UndoStack undoStack = new UndoStack();
    VehicleBST bst = new VehicleBST();
    VehicleAVL avl = new VehicleAVL();
    VehicleHashTable hashTable = new VehicleHashTable();
    ServiceGraph graph = new ServiceGraph();

    // Set ADT (Task 2)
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

        customers.add(new Customer("John", "0712345678", "Colombo"));
        customers.add(new Customer("Jane", "0723456789", "Kandy"));
        customerPhoneSet.add("0712345678");
        customerPhoneSet.add("0723456789");

        Service s1 = new Service("S001", "ABC-1234", "Oil & Filter Change", new Date(), 5000);
        Service s2 = new Service("S002", "DEF-5678", "Full Service", new Date(), 8000);
        serviceQueue.add(s1);
        serviceQueue.add(s2);

        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║  🚗 VEHICLE SERVICE STATION       ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.println("  System Ready!");
        System.out.println("  Vehicle Types: " + String.join(", ", vehicleTypes));
        System.out.println("  📱 Customer identification: Phone Number");
        System.out.println("  🔧 Services: " + services.length + " available");
        System.out.println("  ↩️ Undo available inside Book Service (press 'u')");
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
            System.out.println("║  6. View All Customers             ║");
            System.out.println("║  7. View Complexity Analysis       ║");
            System.out.println("║  8. Exit                          ║");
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
                case 6: viewAllCustomers(); break;
                case 7: showComplexityAnalysis(); break;
                case 8:
                    System.out.println("  🚗 Thank you! Goodbye!");
                    return;
                default:
                    System.out.println("  ❌ Invalid choice! Please enter 1-8");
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

    // ===== Helper: Get Vehicle Type Index =====
    int getVehicleTypeIndex(String type) {
        for (int i = 0; i < vehicleTypes.length; i++) {
            if (vehicleTypes[i].equals(type)) return i;
        }
        return 0;
    }

    // ===== Helper: Get Vehicle Type Name =====
    String getVehicleTypeName(int index) {
        return vehicleTypes[index];
    }

    // ===== Helper: Display Service Menu =====
    void displayServiceMenu(int vehicleTypeIndex) {
        System.out.println("  ┌─────────────────────────────────────────────────────────────────────┐");
        System.out.printf("  │  %-3s %-27s %-15s %-15s│%n", "No", "Service Type", "Price", "Vehicle Type");
        System.out.println("  ├─────────────────────────────────────────────────────────────────────┤");
        for (int i = 0; i < services.length; i++) {
            double price = servicePrices[i][vehicleTypeIndex];
            System.out.printf("  │  %-3d %-27s Rs.%-11.2f %-15s│%n",
                    (i + 1), services[i], price, getVehicleTypeName(vehicleTypeIndex));
        }
        System.out.println("  └─────────────────────────────────────────────────────────────────────┘");
    }

    // ===== Helper: Display Current Selection =====
    void displayCurrentSelection(List<String> selectedServices, List<Double> selectedCosts, double totalCost) {
        System.out.println("\n  📌 Current Selection:");
        System.out.println("  ┌─────────────────────────────────────────────────────┐");
        if (selectedServices.isEmpty()) {
            System.out.println("  │  No services selected yet                        │");
        } else {
            for (int i = 0; i < selectedServices.size(); i++) {
                System.out.printf("  │  %d. %-27s Rs.%-8.2f│%n",
                        (i + 1), selectedServices.get(i), selectedCosts.get(i));
            }
            System.out.println("  ├─────────────────────────────────────────────────────┤");
            System.out.printf("  │  TOTAL                            Rs.%-8.2f│%n", totalCost);
        }
        System.out.println("  └─────────────────────────────────────────────────────┘");
    }

    // ===== Helper: Display Complexity for a specific operation =====
    void showOperationComplexity(String operation, String ds, String best, String avg, String worst, String space) {
        System.out.println("  ┌─────────────────────────────────────────────────────────────┐");
        System.out.printf("  │  %-20s                                          │%n", operation);
        System.out.println("  ├─────────────────────────────────────────────────────────────┤");
        System.out.printf("  │  Data Structure : %-35s│%n", ds);
        System.out.printf("  │  Best Case      : %-35s│%n", best);
        System.out.printf("  │  Average Case   : %-35s│%n", avg);
        System.out.printf("  │  Worst Case     : %-35s│%n", worst);
        System.out.printf("  │  Space          : %-35s│%n", space);
        System.out.println("  └─────────────────────────────────────────────────────────────┘");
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

        // Add to all data structures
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

        // ===== Complexity Analysis for Register Vehicle =====
        System.out.println("\n  ╔═══════════════════════════════════════════════════════╗");
        System.out.println("  ║  📊 COMPLEXITY ANALYSIS (Task 4) - Register Vehicle   ║");
        System.out.println("  ╚═══════════════════════════════════════════════════════╝");

        System.out.println("\n  Data Structures Updated:");
        showOperationComplexity("Linked List - Add", "Singly Linked List", "O(1)", "O(n)", "O(n)", "O(n)");
        showOperationComplexity("BST - Insert", "Binary Search Tree", "O(log n)", "O(log n)", "O(n)", "O(n)");
        showOperationComplexity("AVL - Insert", "AVL Tree", "O(log n)", "O(log n)", "O(log n)", "O(n)");
        showOperationComplexity("Hash Table - Put", "Hash Table (Chaining)", "O(1)", "O(1)", "O(n)", "O(n)");
        showOperationComplexity("Stack - Push", "Stack", "O(1)", "O(1)", "O(1)", "O(n)");
        showOperationComplexity("Set ADT - Add", "HashSet", "O(1)", "O(1)", "O(n)", "O(n)");
    }

    // ===== 2. Book Service (With Multiple Selection + Undo) =====
    void bookService() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║  🔧 BOOK SERVICE (Queue - Task 1)  ║");
        System.out.println("╚══════════════════════════════════════╝");

        System.out.print("  Customer Phone: ");
        String phone = sc.nextLine();

        Customer customer = findCustomerByPhone(phone);
        if (customer == null) {
            System.out.println("  ❌ Customer not found! Please register vehicle first.");
            return;
        }

        System.out.println("\n  👤 Customer Details:");
        System.out.println("  ┌─────────────────────────────────────┐");
        System.out.println("  │  Name    : " + customer.name);
        System.out.println("  │  Phone   : " + customer.phone);
        System.out.println("  │  Address : " + customer.address);
        System.out.println("  └─────────────────────────────────────┘");

        List<Vehicle> customerVehicles = getVehiclesByPhone(phone);
        if (customerVehicles.isEmpty()) {
            System.out.println("  ❌ No vehicles found for this customer!");
            return;
        }

        System.out.println("\n  🚗 Your Vehicles:");
        System.out.println("  ┌─────────────────────────────────────────────────────────┐");
        System.out.printf("  │  %-3s %-10s %-15s %-10s %-10s│%n", "No", "Number", "Model", "Type", "Fuel");
        System.out.println("  ├─────────────────────────────────────────────────────────┤");
        for (int i = 0; i < customerVehicles.size(); i++) {
            Vehicle v = customerVehicles.get(i);
            System.out.printf("  │  %-3d %-10s %-15s %-10s %-10s│%n",
                    (i + 1), v.number, v.model, v.type, v.fuelType);
        }
        System.out.println("  └─────────────────────────────────────────────────────────┘");

        System.out.print("  Select Vehicle (1-" + customerVehicles.size() + "): ");
        int vc = sc.nextInt();
        sc.nextLine();

        Vehicle selectedVehicle = customerVehicles.get(vc - 1);
        int vehicleTypeIndex = getVehicleTypeIndex(selectedVehicle.type);

        System.out.println("\n  ✅ Selected Vehicle:");
        System.out.println("  ┌─────────────────────────────────────────────┐");
        System.out.println("  │  Number : " + selectedVehicle.number);
        System.out.println("  │  Type   : " + selectedVehicle.type);
        System.out.println("  │  Model  : " + selectedVehicle.model);
        System.out.println("  │  Engine : " + selectedVehicle.engineCapacity);
        System.out.println("  │  Fuel   : " + selectedVehicle.fuelType);
        System.out.println("  │  Owner  : " + selectedVehicle.ownerName);
        System.out.println("  └─────────────────────────────────────────────┘");

        // Multiple Service Selection with Undo
        List<String> selectedServices = new ArrayList<>();
        List<Double> selectedCosts = new ArrayList<>();
        double totalCost = 0;

        System.out.println("\n  📋 Available Services:");
        displayServiceMenu(vehicleTypeIndex);

        boolean addingMore = true;
        String serviceIdBase = "S" + String.format("%03d", (serviceQueue.size() + completedServices.size() + 1));

        while (addingMore) {
            System.out.println("\n  ┌─────────────────────────────────────────────────────┐");
            System.out.println("  │  Commands:                                         │");
            System.out.println("  │    [1-" + services.length + "] - Select Service    │");
            System.out.println("  │    [u] - Undo Last Added Service                  │");
            System.out.println("  │    [d] - Done / Finish Selection                  │");
            System.out.println("  └─────────────────────────────────────────────────────┘");
            System.out.print("  Enter command: ");
            String input = sc.nextLine().trim().toLowerCase();

            // ===== UNDO COMMAND =====
            if (input.equals("u")) {
                if (selectedServices.isEmpty()) {
                    System.out.println("  ⚠️ No services to undo!");
                } else {
                    String removed = selectedServices.remove(selectedServices.size() - 1);
                    double removedCost = selectedCosts.remove(selectedCosts.size() - 1);
                    totalCost -= removedCost;
                    System.out.println("  ↩️ Undo: Removed " + removed + " (Rs." + removedCost + ")");
                    displayCurrentSelection(selectedServices, selectedCosts, totalCost);
                }
                continue;
            }

            // ===== DONE COMMAND =====
            if (input.equals("d")) {
                if (selectedServices.isEmpty()) {
                    System.out.println("  ⚠️ No services selected! Please select at least one.");
                    continue;
                }
                addingMore = false;
                break;
            }

            // ===== SELECT SERVICE =====
            try {
                int choice = Integer.parseInt(input);
                if (choice < 1 || choice > services.length) {
                    System.out.println("  ❌ Invalid choice! Please select 1-" + services.length);
                    continue;
                }

                if (selectedServices.contains(services[choice - 1])) {
                    System.out.println("  ⚠️ Service already selected! Choose another.");
                    continue;
                }

                double price = servicePrices[choice - 1][vehicleTypeIndex];
                selectedServices.add(services[choice - 1]);
                selectedCosts.add(price);
                totalCost += price;

                System.out.println("  ✅ Added: " + services[choice - 1] + " - Rs." + price);
                displayCurrentSelection(selectedServices, selectedCosts, totalCost);

            } catch (NumberFormatException e) {
                System.out.println("  ❌ Invalid command! Use numbers (1-" + services.length + "), 'u' for undo, or 'd' for done");
            }
        }

        // Final Preview Before Confirmation
        System.out.println("\n  ╔═══════════════════════════════════════════════════════╗");
        System.out.println("  ║  📋 BOOKING PREVIEW                                   ║");
        System.out.println("  ╠═══════════════════════════════════════════════════════╣");
        System.out.println("  ║  Customer  : " + customer.name);
        System.out.println("  ║  Vehicle   : " + selectedVehicle.number + " (" + selectedVehicle.model + ")");
        System.out.println("  ║  Vehicle Type: " + selectedVehicle.type);
        System.out.println("  ╠═══════════════════════════════════════════════════════╣");
        System.out.println("  ║  Services:                                            ║");
        for (int i = 0; i < selectedServices.size(); i++) {
            System.out.printf("  ║    %d. %-27s Rs.%-8.2f│%n",
                    (i + 1), selectedServices.get(i), selectedCosts.get(i));
        }
        System.out.println("  ╠═══════════════════════════════════════════════════════╣");
        System.out.printf("  ║  TOTAL AMOUNT                        Rs.%-8.2f│%n", totalCost);
        System.out.println("  ╚═══════════════════════════════════════════════════════╝");

        System.out.print("\n  Confirm Booking? (y/n): ");
        String confirm = sc.nextLine().toLowerCase();

        if (!confirm.equals("y") && !confirm.equals("yes")) {
            System.out.println("  ❌ Booking Cancelled!");
            return;
        }

        // Create and add each service to queue
        for (int i = 0; i < selectedServices.size(); i++) {
            String serviceId = serviceIdBase + "-" + String.format("%02d", (i + 1));
            Service s = new Service(serviceId, selectedVehicle.number,
                    selectedServices.get(i), new Date(), selectedCosts.get(i));
            serviceQueue.add(s);
            undoStack.push("Booked: " + serviceId);
        }

        // Final Booking Summary
        System.out.println("\n  ╔═══════════════════════════════════════════════════════╗");
        System.out.println("  ║  ✅ SERVICE BOOKED SUCCESSFULLY!                      ║");
        System.out.println("  ╠═══════════════════════════════════════════════════════╣");
        System.out.println("  ║  📋 BOOKING SUMMARY                                   ║");
        System.out.println("  ║  ───────────────────────────────────────────────────── ║");
        System.out.println("  ║  Customer  : " + customer.name);
        System.out.println("  ║  Vehicle   : " + selectedVehicle.number);
        System.out.println("  ║  Services  : " + selectedServices.size() + " services booked");
        System.out.println("  ║  ───────────────────────────────────────────────────── ║");
        for (int i = 0; i < selectedServices.size(); i++) {
            System.out.printf("  ║    %d. %-27s Rs.%-8.2f│%n",
                    (i + 1), selectedServices.get(i), selectedCosts.get(i));
        }
        System.out.println("  ║  ───────────────────────────────────────────────────── ║");
        System.out.printf("  ║  TOTAL AMOUNT                    Rs.%-8.2f│%n", totalCost);
        System.out.println("  ║  Queue Position: " + serviceQueue.size());
        System.out.println("  ║  Date          : " + new Date());
        System.out.println("  ╚═══════════════════════════════════════════════════════╝");
        System.out.println("  📊 Queue (Task 1): FIFO - " + selectedServices.size() + " services added");

        // ===== Complexity Analysis for Book Service =====
        System.out.println("\n  ╔═══════════════════════════════════════════════════════╗");
        System.out.println("  ║  📊 COMPLEXITY ANALYSIS (Task 4) - Book Service       ║");
        System.out.println("  ╚═══════════════════════════════════════════════════════╝");

        System.out.println("\n  Data Structures Used:");
        showOperationComplexity("Queue - Enqueue", "Queue (FIFO)", "O(1)", "O(1)", "O(1)", "O(n)");
        showOperationComplexity("Stack - Push", "Stack", "O(1)", "O(1)", "O(1)", "O(n)");
        showOperationComplexity("Array - Access", "Array", "O(1)", "O(1)", "O(1)", "O(n)");
        System.out.println("\n  📌 Note: Each service added individually to Queue (FIFO)");
        System.out.println("  📌 Total operations: O(" + selectedServices.size() + ") for " + selectedServices.size() + " services");
    }

    // ===== 3. Process Service (Queue - Task 1) =====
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

            Vehicle v = vehicles.search(s.getVehicleNumber());
            String name = (v != null) ? v.ownerName : "Unknown";

            System.out.println("\n  ✅ Service Completed!");
            System.out.println("  ┌─────────────────────────────────────────────────────┐");
            System.out.println("  │  ID     : " + s.getServiceId());
            System.out.println("  │  Type   : " + s.getServiceType());
            System.out.println("  │  Cost   : Rs." + s.getCost());
            System.out.println("  │  Vehicle: " + s.getVehicleNumber());
            System.out.println("  │  Owner  : " + name);
            System.out.println("  └─────────────────────────────────────────────────────┘");
            System.out.println("  📊 Remaining in Queue: " + serviceQueue.size());

            // ===== Complexity Analysis for Process Service =====
            System.out.println("\n  ╔═══════════════════════════════════════════════════════╗");
            System.out.println("  ║  📊 COMPLEXITY ANALYSIS (Task 4) - Process Service     ║");
            System.out.println("  ╚═══════════════════════════════════════════════════════╝");

            showOperationComplexity("Queue - Dequeue", "Queue (FIFO)", "O(1)", "O(1)", "O(1)", "O(n)");
            showOperationComplexity("Stack - Push", "Stack", "O(1)", "O(1)", "O(1)", "O(n)");
            showOperationComplexity("Linked List - Search", "Singly Linked List", "O(1)", "O(n)", "O(n)", "O(n)");
        }
    }

    // ===== 4. View All Services =====
    void viewServices() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║  📋 ALL SERVICES                    ║");
        System.out.println("╚══════════════════════════════════════╝");

        System.out.println("\n  COMPLETED SERVICES:");
        if (completedServices.isEmpty()) {
            System.out.println("    None");
        } else {
            Service[] sorted = completedServices.toArray(new Service[0]);

            // Measure time for sorting
            long startTime = System.nanoTime();
            Sort.bubbleSort(sorted);
            long endTime = System.nanoTime();
            long timeTaken = endTime - startTime;

            System.out.println("  ┌─────────────────────────────────────────────────────────────┐");
            System.out.printf("  │  %-3s %-10s %-25s %-10s %-10s│%n", "No", "ID", "Service", "Cost", "Vehicle");
            System.out.println("  ├─────────────────────────────────────────────────────────────┤");
            for (int i = 0; i < sorted.length; i++) {
                Service s = sorted[i];
                System.out.printf("  │  %-3d %-10s %-25s Rs.%-7.2f %-10s│%n",
                        (i + 1), s.getServiceId(), s.getServiceType(), s.getCost(), s.getVehicleNumber());
            }
            System.out.println("  └─────────────────────────────────────────────────────────────┘");

            // ===== Complexity Analysis for View Services =====
            System.out.println("\n  ╔═══════════════════════════════════════════════════════╗");
            System.out.println("  ║  📊 COMPLEXITY ANALYSIS (Task 4) - View Services      ║");
            System.out.println("  ╚═══════════════════════════════════════════════════════╝");

            System.out.println("  ┌─────────────────────────────────────────────────────────────┐");
            System.out.printf("  │  Sorting Time: %-10d ns                                │%n", timeTaken);
            System.out.println("  ├─────────────────────────────────────────────────────────────┤");
            showOperationComplexity("Bubble Sort", "Bubble Sort", "O(n)", "O(n²)", "O(n²)", "O(1)");
            System.out.println("  │  Note: Sorting " + sorted.length + " services                         │");
            System.out.println("  └─────────────────────────────────────────────────────────────┘");
        }

        System.out.println("\n  PENDING SERVICES (Queue - Task 1):");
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
            System.out.println("  ❌ No vehicles found for this customer!");
            return;
        }

        System.out.println("\n  ℹ️ Customer: " + customer.name);
        System.out.println("  📱 Phone: " + customer.phone);

        System.out.println("\n  🚗 Vehicles:");
        Vehicle[] allVehicles = vehicles.toArray();

        // ===== Complexity Analysis for Linear Search =====
        long startTime = System.nanoTime();
        for (Vehicle v : customerVehicles) {
            int idx = Search.linearSearch(allVehicles, v.number);
            System.out.println("    " + v.number + " | " + v.model + " (Found at index: " + idx + ")");
        }
        long endTime = System.nanoTime();
        long searchTime = endTime - startTime;

        List<Service> allServices = new ArrayList<>();
        for (Vehicle v : customerVehicles) {
            for (Service s : completedServices) {
                if (s.getVehicleNumber().equals(v.number)) {
                    allServices.add(s);
                }
            }
        }

        if (allServices.isEmpty()) {
            System.out.println("  ❌ No completed services found for this customer!");
            return;
        }

        double sub = 0;
        System.out.println("\n  ┌─────────────────────────────────────────────────────────────┐");
        System.out.println("  │  INVOICE                                                     │");
        System.out.println("  ├─────────────────────────────────────────────────────────────┤");
        System.out.println("  │  Customer : " + customer.name);
        System.out.println("  │  Phone    : " + customer.phone);
        System.out.println("  │  Address  : " + customer.address);
        System.out.println("  ├─────────────────────────────────────────────────────────────┤");

        for (Service s : allServices) {
            System.out.printf("  │  %-27s Rs.%-7.2f│\n", s.getServiceType(), s.getCost());
            sub += s.getCost();
        }

        double charge = sub * 0.10;
        double total = sub + charge;
        System.out.println("  ├─────────────────────────────────────────────────────────────┤");
        System.out.printf("  │  Sub Total              Rs.%-7.2f│\n", sub);
        System.out.printf("  │  Service Charge (10%%)   Rs.%-7.2f│\n", charge);
        System.out.printf("  │  TOTAL                  Rs.%-7.2f│\n", total);
        System.out.println("  └─────────────────────────────────────────────────────────────┘");
        System.out.println("  🚗 Thank You! Drive Safe!");

        // ===== Complexity Analysis for Generate Bill =====
        System.out.println("\n  ╔═══════════════════════════════════════════════════════╗");
        System.out.println("  ║  📊 COMPLEXITY ANALYSIS (Task 4) - Generate Bill      ║");
        System.out.println("  ╚═══════════════════════════════════════════════════════╝");

        System.out.println("  ┌─────────────────────────────────────────────────────────────┐");
        System.out.printf("  │  Search Time: %-10d ns                                 │%n", searchTime);
        System.out.println("  ├─────────────────────────────────────────────────────────────┤");
        showOperationComplexity("Linear Search", "Linear Search", "O(1)", "O(n)", "O(n)", "O(1)");
        System.out.println("  │  Vehicles Searched: " + customerVehicles.size() + "                                   │");
        System.out.println("  └─────────────────────────────────────────────────────────────┘");
    }

    // ===== 6. View All Customers =====
    void viewAllCustomers() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║  👥 ALL CUSTOMERS                  ║");
        System.out.println("╚══════════════════════════════════════╝");

        if (customers.isEmpty()) {
            System.out.println("  No customers registered.");
            return;
        }

        System.out.println("\n  ┌─────────────────────────────────────────────────────────────┐");
        System.out.printf("  │  %-3s %-15s %-12s %-15s %-10s│%n", "No", "Name", "Phone", "Address", "Vehicles");
        System.out.println("  ├─────────────────────────────────────────────────────────────┤");
        for (int i = 0; i < customers.size(); i++) {
            Customer c = customers.get(i);
            List<Vehicle> vList = getVehiclesByPhone(c.phone);
            System.out.printf("  │  %-3d %-15s %-12s %-15s %-10d│%n",
                    (i + 1), c.name, c.phone, c.address, vList.size());
        }
        System.out.println("  └─────────────────────────────────────────────────────────────┘");
        System.out.println("\n  📊 Total Customers: " + customers.size());
        System.out.println("  📊 Customer Phone Numbers (Set ADT - Task 2): " + customerPhoneSet);

        // ===== Complexity Analysis for View Customers =====
        System.out.println("\n  ╔═══════════════════════════════════════════════════════╗");
        System.out.println("  ║  📊 COMPLEXITY ANALYSIS (Task 4) - View Customers     ║");
        System.out.println("  ╚═══════════════════════════════════════════════════════╝");

        showOperationComplexity("Set ADT - Iterate", "HashSet", "O(1)", "O(1)", "O(n)", "O(n)");
        showOperationComplexity("List - Iterate", "ArrayList", "O(1)", "O(n)", "O(n)", "O(n)");
        System.out.println("  │  Total Customers: " + customers.size() + "                                         │");
    }

    // ===== 7. Show Full Complexity Analysis (Task 4) =====
    void showComplexityAnalysis() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║  📊 COMPLEXITY ANALYSIS (Task 4) - COMPLETE SUMMARY          ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝");

        System.out.println("\n  ┌─────────────────────────────────────────────────────────────────────────┐");
        System.out.println("  │  DATA STRUCTURES                                                         │");
        System.out.println("  ├─────────────────────────────────────────────────────────────────────────┤");
        System.out.printf("  │  %-20s %-15s %-15s %-15s %-15s│%n", "DS", "Best", "Average", "Worst", "Space");
        System.out.println("  ├─────────────────────────────────────────────────────────────────────────┤");
        System.out.printf("  │  %-20s %-15s %-15s %-15s %-15s│%n", "Linked List", "O(1)", "O(n)", "O(n)", "O(n)");
        System.out.printf("  │  %-20s %-15s %-15s %-15s %-15s│%n", "Stack", "O(1)", "O(1)", "O(1)", "O(n)");
        System.out.printf("  │  %-20s %-15s %-15s %-15s %-15s│%n", "Queue", "O(1)", "O(1)", "O(1)", "O(n)");
        System.out.printf("  │  %-20s %-15s %-15s %-15s %-15s│%n", "BST", "O(log n)", "O(log n)", "O(n)", "O(n)");
        System.out.printf("  │  %-20s %-15s %-15s %-15s %-15s│%n", "AVL Tree", "O(log n)", "O(log n)", "O(log n)", "O(n)");
        System.out.printf("  │  %-20s %-15s %-15s %-15s %-15s│%n", "Hash Table", "O(1)", "O(1)", "O(n)", "O(n)");
        System.out.printf("  │  %-20s %-15s %-15s %-15s %-15s│%n", "Set ADT", "O(1)", "O(1)", "O(n)", "O(n)");
        System.out.printf("  │  %-20s %-15s %-15s %-15s %-15s│%n", "Graph (BFS/DFS)", "O(V+E)", "O(V+E)", "O(V+E)", "O(V)");
        System.out.println("  └─────────────────────────────────────────────────────────────────────────┘");

        System.out.println("\n  ┌─────────────────────────────────────────────────────────────────────────┐");
        System.out.println("  │  ALGORITHMS                                                             │");
        System.out.println("  ├─────────────────────────────────────────────────────────────────────────┤");
        System.out.printf("  │  %-20s %-15s %-15s %-15s %-15s│%n", "Algorithm", "Best", "Average", "Worst", "Space");
        System.out.println("  ├─────────────────────────────────────────────────────────────────────────┤");
        System.out.printf("  │  %-20s %-15s %-15s %-15s %-15s│%n", "Linear Search", "O(1)", "O(n)", "O(n)", "O(1)");
        System.out.printf("  │  %-20s %-15s %-15s %-15s %-15s│%n", "Bubble Sort", "O(n)", "O(n²)", "O(n²)", "O(1)");
        System.out.printf("  │  %-20s %-15s %-15s %-15s %-15s│%n", "Selection Sort", "O(n²)", "O(n²)", "O(n²)", "O(1)");
        System.out.printf("  │  %-20s %-15s %-15s %-15s %-15s│%n", "Insertion Sort", "O(n)", "O(n²)", "O(n²)", "O(1)");
        System.out.printf("  │  %-20s %-15s %-15s %-15s %-15s│%n", "Merge Sort", "O(n log n)", "O(n log n)", "O(n log n)", "O(n)");
        System.out.printf("  │  %-20s %-15s %-15s %-15s %-15s│%n", "Quick Sort", "O(n log n)", "O(n log n)", "O(n²)", "O(log n)");
        System.out.println("  └─────────────────────────────────────────────────────────────────────────┘");

        System.out.println("\n  ┌─────────────────────────────────────────────────────────────────────────┐");
        System.out.println("  │  OPERATION COMPLEXITY IN SYSTEM                                        │");
        System.out.println("  ├─────────────────────────────────────────────────────────────────────────┤");
        System.out.println("  │  Register Vehicle  : O(1) + O(log n) + O(log n) + O(1) + O(1)         │");
        System.out.println("  │                    = O(log n)                                           │");
        System.out.println("  │  Book Service      : O(1) per service (Queue + Stack)                  │");
        System.out.println("  │  Process Service   : O(1) + O(1) + O(n) = O(n)                         │");
        System.out.println("  │  View Services     : O(n²) (Bubble Sort)                                │");
        System.out.println("  │  Generate Bill     : O(n) (Linear Search)                               │");
        System.out.println("  │  View Customers    : O(n) (Iterate through list)                        │");
        System.out.println("  └─────────────────────────────────────────────────────────────────────────┘");

        System.out.println("\n  📌 n = Number of elements in the data structure");
        System.out.println("  📌 V = Number of vertices, E = Number of edges (for Graph)");
        System.out.println("  📌 All complexities are theoretical based on standard implementations");
    }
}