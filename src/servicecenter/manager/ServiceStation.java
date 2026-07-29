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
            "Engine Tune-up",
            "Vehicle Inspection Report"
    };

    String[] vehicleTypes = {"Car", "Van", "Bus", "Lorry", "Cab", "SUV"};

    // Vehicle Type based pricing
    double[][] servicePrices = {
            {20000, 24000, 42000, 45000, 29000, 32000},
            {1000, 1500, 2500, 2500, 1200, 1200},
            {8000, 10000, 15000, 5500, 8000, 12000},
            {15000, 16000, 35000, 37000, 18500, 20500},
            {2500, 2500, 3500, 3500, 2500, 2500},
            {10000, 20000, 25000, 25000, 20000, 23000},
            {5000, 5500, 6500, 6500, 5000, 7000}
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
        Vehicle v1 = new Vehicle("ABC-1234", "Car", "Hyundai", "1500cc", "Petrol", "Dhananjaya", "0712345678");
        Vehicle v2 = new Vehicle("PI-5678", "Van", "Toyota KDH", "2500cc", "Diesel", "Dinuja", "0723456789");
        Vehicle v3 = new Vehicle("PH-7012", "Cab", "Toyota Hilux", "3000cc", "Diesel", "Chanuka", "0772345678");
        Vehicle v4 = new Vehicle("LO-9013", "Lorry", "TATA", "5000cc", "Diesel", "Randila", "0712386423");
        Vehicle v5 = new Vehicle("CAA-9013", "SUV", "Nissan patrol", "3500cc", "Diesel", "Manula", "0719876542");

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

        Service s1 = new Service("S001", "ABC-1234", "Oil & Filter Change", new Date(), 15000);
        Service s2 = new Service("S002", "PI-5678", "Full Service", new Date(), 24000);
        Service s3 = new Service("S003", "PH-7012", "Vehicle Inspection Report", new Date(), 5000);
        Service s4 = new Service("S004", "CAA-9013", "Wheel Alignment", new Date(), 2500);
        serviceQueue.add(s1);
        serviceQueue.add(s2);
        serviceQueue.add(s3);
        serviceQueue.add(s4);

        System.out.println("  ╔══════════════════════════════════════╗");
        System.out.println("  ║       AutoCare Service Center        ║");
        System.out.println("  ║  Vehicle Service Management System   ║");
        System.out.println("  ╚══════════════════════════════════════╝");
        System.out.println("           Welcome, Administrator         ");
        System.out.println("                                          ");
        System.out.println("           System Status : ONLINE         ");
        System.out.println("     Developed & Maintained By Group 38   ");
    }

    public void displayMenu() {
        while (true) {
            System.out.println("  ╔══════════════════════════════════════╗");
            System.out.println("  ║             MAIN MENU                ║");
            System.out.println("  ╠══════════════════════════════════════╣");
            System.out.println("  ║  1. Register Vehicle                 ║");
            System.out.println("  ║  2. Book Service                     ║");
            System.out.println("  ║  3. Process Service                  ║");
            System.out.println("  ║  4. View All Services                ║");
            System.out.println("  ║  5. Generate Bill                    ║");
            System.out.println("  ║  6. View All Customers               ║");
            System.out.println("  ║  7. View Complexity Analysis         ║");
            System.out.println("  ║  8. Exit                             ║");
            System.out.println("  ╚══════════════════════════════════════╝");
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
                    System.out.println(" Thank you! Goodbye!");
                    return;
                default:
                    System.out.println(" Invalid choice! Please enter 1-8");
            }
        }
    }

    // ===== Helper Methods =====
    Customer findCustomerByPhone(String phone) {
        for (Customer c : customers) {
            if (c.phone.equals(phone)) return c;
        }
        return null;
    }

    List<Vehicle> getVehiclesByPhone(String phone) {
        List<Vehicle> result = new ArrayList<>();
        Vehicle[] all = vehicles.toArray();
        for (Vehicle v : all) {
            if (v.ownerPhone.equals(phone)) result.add(v);
        }
        return result;
    }

    int getVehicleTypeIndex(String type) {
        for (int i = 0; i < vehicleTypes.length; i++) {
            if (vehicleTypes[i].equals(type)) return i;
        }
        return 0;
    }

    String getVehicleTypeName(int index) {
        return vehicleTypes[index];
    }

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

    void displayCurrentSelection(List<String> selectedServices, List<Double> selectedCosts, double totalCost) {
        System.out.println("\n   Current Selection:");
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

    // ===== 1. Register Vehicle =====
    void registerVehicle() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║          REGISTER VEHICLE            ║");
        System.out.println("╚══════════════════════════════════════╝");

        System.out.print("  Vehicle Number(Ex:- ABC-1234): ");
        String num = sc.nextLine();

        if (vehicles.search(num) != null) {
            System.out.println("   Vehicle already exists!");
            return;
        }

        System.out.print("  Owner Phone Number: ");
        String phone = sc.nextLine();

        Customer customer = findCustomerByPhone(phone);
        String ownerName;

        if (customer == null) {
            System.out.println("   New Customer! Please register.");
            System.out.print("  Enter Customer Name: ");
            ownerName = sc.nextLine();
            System.out.print("  Enter Address: ");
            String address = sc.nextLine();
            customers.add(new Customer(ownerName, phone, address));
            customerPhoneSet.add(phone);
            System.out.println("  Customer Registered!");
        } else {
            ownerName = customer.name;
            System.out.println("   Existing Customer: " + ownerName);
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

        System.out.println("\n  Vehicle Registered!");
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
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║             BOOK SERVICE             ║");
        System.out.println("╚══════════════════════════════════════╝");

        System.out.print("  Customer Phone: ");
        String phone = sc.nextLine();

        Customer customer = findCustomerByPhone(phone);
        if (customer == null) {
            System.out.println("  Customer not found! Please register vehicle first.");
            return;
        }

        System.out.println("\n   Customer Details:");
        System.out.println("  ┌─────────────────────────────────────┐");
        System.out.println("  │  Name    : " + customer.name);
        System.out.println("  │  Phone   : " + customer.phone);
        System.out.println("  │  Address : " + customer.address);
        System.out.println("  └─────────────────────────────────────┘");

        List<Vehicle> customerVehicles = getVehiclesByPhone(phone);
        if (customerVehicles.isEmpty()) {
            System.out.println("  No vehicles found for this customer!");
            return;
        }

        System.out.println("\n  Your Vehicles:");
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

        System.out.println("\n  Selected Vehicle:");
        System.out.println("  ┌─────────────────────────────────────────────┐");
        System.out.println("  │  Number : " + selectedVehicle.number);
        System.out.println("  │  Type   : " + selectedVehicle.type);
        System.out.println("  │  Model  : " + selectedVehicle.model);
        System.out.println("  │  Engine : " + selectedVehicle.engineCapacity);
        System.out.println("  │  Fuel   : " + selectedVehicle.fuelType);
        System.out.println("  │  Owner  : " + selectedVehicle.ownerName);
        System.out.println("  └─────────────────────────────────────────────┘");

        List<String> selectedServices = new ArrayList<>();
        List<Double> selectedCosts = new ArrayList<>();
        double totalCost = 0;

        System.out.println("\n   Available Services:");
        displayServiceMenu(vehicleTypeIndex);

        boolean addingMore = true;
        String serviceIdBase = "S" + String.format("%03d", (serviceQueue.size() + completedServices.size() + 1));

        while (addingMore) {
            System.out.println("\n┌─────────────────────────────────────────────────────┐");
            System.out.println("  │  Commands:                                          │");
            System.out.println("  │    [1-" + services.length + "] - Select Service     │");
            System.out.println("  │    [u] - Undo Last Added Service                    │");
            System.out.println("  │    [d] - Done / Finish Selection                    │");
            System.out.println("  └─────────────────────────────────────────────────────┘");
            System.out.print("  Enter command: ");
            String input = sc.nextLine().trim().toLowerCase();

            if (input.equals("u")) {
                if (selectedServices.isEmpty()) {
                    System.out.println("  No services to undo!");
                } else {
                    String removed = selectedServices.remove(selectedServices.size() - 1);
                    double removedCost = selectedCosts.remove(selectedCosts.size() - 1);
                    totalCost -= removedCost;
                    System.out.println("  Undo: Removed " + removed + " (Rs." + removedCost + ")");
                    displayCurrentSelection(selectedServices, selectedCosts, totalCost);
                }
                continue;
            }

            if (input.equals("d")) {
                if (selectedServices.isEmpty()) {
                    System.out.println("  No services selected! Please select at least one.");
                    continue;
                }
                addingMore = false;
                break;
            }

            try {
                int choice = Integer.parseInt(input);
                if (choice < 1 || choice > services.length) {
                    System.out.println("  Invalid choice! Please select 1-" + services.length);
                    continue;
                }

                if (selectedServices.contains(services[choice - 1])) {
                    System.out.println("  Service already selected! Choose another.");
                    continue;
                }

                double price = servicePrices[choice - 1][vehicleTypeIndex];
                selectedServices.add(services[choice - 1]);
                selectedCosts.add(price);
                totalCost += price;

                System.out.println("  Added: " + services[choice - 1] + " - Rs." + price);
                displayCurrentSelection(selectedServices, selectedCosts, totalCost);

            } catch (NumberFormatException e) {
                System.out.println("  Invalid command! Use numbers (1-" + services.length + "), 'u' for undo, or 'd' for done");
            }
        }

        System.out.println("  ╔═══════════════════════════════════════════════════════╗");
        System.out.println("  ║                   BOOKING PREVIEW                     ║");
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
        System.out.printf("   ║  TOTAL AMOUNT                        Rs.%-8.2f│%n", totalCost);
        System.out.println("  ╚═══════════════════════════════════════════════════════╝");

        System.out.print("\n  Confirm Booking? (y/n): ");
        String confirm = sc.nextLine().toLowerCase();

        if (!confirm.equals("y") && !confirm.equals("yes")) {
            System.out.println("   Booking Cancelled!");
            return;
        }

        for (int i = 0; i < selectedServices.size(); i++) {
            String serviceId = serviceIdBase + "-" + String.format("%02d", (i + 1));
            Service s = new Service(serviceId, selectedVehicle.number,
                    selectedServices.get(i), new Date(), selectedCosts.get(i));
            serviceQueue.add(s);
            undoStack.push("Booked: " + serviceId);
        }

        System.out.println("  ╔═══════════════════════════════════════════════════════╗");
        System.out.println("  ║             SERVICE BOOKED SUCCESSFULLY!              ║");
        System.out.println("  ╠═══════════════════════════════════════════════════════╣");
        System.out.println("  ║   BOOKING SUMMARY                                     ║");
        System.out.println("  ║  ──────────────────────────────────────────────────── ║");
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
        System.out.println("   Queue (Task 1): FIFO - " + selectedServices.size() + " services added");
    }

    // ===== 3. Process Service =====
    void processService() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║           PROCESS SERVICE            ║");
        System.out.println("╚══════════════════════════════════════╝");

        if (serviceQueue.isEmpty()) {
            System.out.println("  No services in queue!");
            return;
        }

        Service s = serviceQueue.remove();
        if (s != null) {
            s.setCompleted(true);
            completedServices.add(s);
            undoStack.push("Processed: " + s.getServiceId());

            Vehicle v = vehicles.search(s.getVehicleNumber());
            String name = (v != null) ? v.ownerName : "Unknown";

            System.out.println("\n  Service Completed!");
            System.out.println("  ┌─────────────────────────────────────────────────────┐");
            System.out.println("  │  ID     : " + s.getServiceId());
            System.out.println("  │  Type   : " + s.getServiceType());
            System.out.println("  │  Cost   : Rs." + s.getCost());
            System.out.println("  │  Vehicle: " + s.getVehicleNumber());
            System.out.println("  │  Owner  : " + name);
            System.out.println("  └─────────────────────────────────────────────────────┘");
            System.out.println("  Remaining in Queue: " + serviceQueue.size());
        }
    }

    // ===== 4. View All Services =====
    void viewServices() {
        System.out.println("\n╔═════════════════════════════════╗");
        System.out.println("║   ALL SERVICES                    ║");
        System.out.println("╚═══════════════════════════════════╝");

        System.out.println("\n  COMPLETED SERVICES:");
        if (completedServices.isEmpty()) {
            System.out.println("    None");
        } else {
            Service[] sorted = completedServices.toArray(new Service[0]);
            Sort.bubbleSort(sorted);

            System.out.println("  ┌─────────────────────────────────────────────────────────────┐");
            System.out.printf("  │  %-3s %-10s %-25s %-10s %-10s│%n", "No", "ID", "Service", "Cost", "Vehicle");
            System.out.println("  ├─────────────────────────────────────────────────────────────┤");
            for (int i = 0; i < sorted.length; i++) {
                Service s = sorted[i];
                System.out.printf("  │  %-3d %-10s %-25s Rs.%-7.2f %-10s│%n",
                        (i + 1), s.getServiceId(), s.getServiceType(), s.getCost(), s.getVehicleNumber());
            }
            System.out.println("  └─────────────────────────────────────────────────────────────┘");
            System.out.println("  Sorted by Cost using Bubble Sort (Task 3)");
        }

        System.out.println("\n  PENDING SERVICES (Queue - Task 1):");
        serviceQueue.display();

        double total = 0;
        for (Service s : completedServices) total += s.getCost();
        System.out.println("\n   Total Revenue: Rs." + total);
    }

    // ===== 5. Generate Bill =====
    void generateBill() {
        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║          GENERATE BILL           ║");
        System.out.println("╚══════════════════════════════════╝");

        System.out.print("  Customer Phone: ");
        String phone = sc.nextLine();

        Customer customer = findCustomerByPhone(phone);
        if (customer == null) {
            System.out.println("   Customer not found!");
            return;
        }

        List<Vehicle> customerVehicles = getVehiclesByPhone(phone);
        if (customerVehicles.isEmpty()) {
            System.out.println("   No vehicles found for this customer!");
            return;
        }

        System.out.println("\n   Customer: " + customer.name);
        System.out.println("  📱 Phone: " + customer.phone);

        System.out.println("\n   Vehicles:");
        Vehicle[] allVehicles = vehicles.toArray();
        for (Vehicle v : customerVehicles) {
            int idx = Search.linearSearch(allVehicles, v.number);
            System.out.println("    " + v.number + " | " + v.model + " (Found at index: " + idx + ")");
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
            System.out.println("   No completed services found for this customer!");
            return;
        }
        double sub = 0;
        String vehicleNumbers = "";
        for (int i = 0; i < customerVehicles.size(); i++) {
            vehicleNumbers += customerVehicles.get(i).number;
            if (i < customerVehicles.size() - 1) vehicleNumbers += ", ";
        }

        System.out.println("  ┌─────────────────────────────────────────────────────────────┐");
        System.out.println("  │                          INVOICE                            │");
        System.out.println("  ├─────────────────────────────────────────────────────────────┤");
        System.out.println("  │  Customer        : " + customer.name );
        System.out.println("  │  Phone           : " + customer.phone);
        System.out.println("  │  Vehicle Number  : " + vehicleNumbers);
        System.out.println("  ├─────────────────────────────────────────────────────────────┤");

        for (Service s : allServices) {
            System.out.printf("  │  %-15s Vehicle: %-10s Rs.%-7.2f│\n",
                    s.getServiceType(), s.getVehicleNumber(), s.getCost());
            sub += s.getCost();
        }

        double charge = sub * 0.10;
        double total = sub + charge;
        System.out.println("  ├─────────────────────────────────────────────────────────────┤");
        System.out.printf("  │  Sub Total              Rs.%-7.2f│\n", sub);
        System.out.printf("  │  Service Charge (10%%)   Rs.%-7.2f│\n", charge);
        System.out.printf("  │  TOTAL                  Rs.%-7.2f│\n", total);
        System.out.println("  └─────────────────────────────────────────────────────────────┘");
        System.out.println("   Thank You! Drive Safe!");
    }

    // ===== 6. View All Customers =====
    void viewAllCustomers() {
        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║          ALL CUSTOMERS           ║");
        System.out.println("╚══════════════════════════════════╝");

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
        System.out.println("\n   Total Customers: " + customers.size());
        System.out.println("   Customer Phone Numbers (Set ADT - Task 2): " + customerPhoneSet);
    }

    // ===== 7. Complexity Analysis (Option 7 විතරක්) =====
    void showComplexityAnalysis() {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║           COMPLEXITY ANALYSIS - COMPLETE SUMMARY           ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");

        System.out.println("  ┌─────────────────────────────────────────────────────────────────────────┐");
        System.out.println("  │                            DATA STRUCTURES                              │");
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

        System.out.println("  ┌─────────────────────────────────────────────────────────────────────────┐");
        System.out.println("  │                            ALGORITHMS                                   │");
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

        System.out.println("  ┌─────────────────────────────────────────────────────────────────────────┐");
        System.out.println("  │                 OPERATION COMPLEXITY IN SYSTEM                          │");
        System.out.println("  ├─────────────────────────────────────────────────────────────────────────┤");
        System.out.println("  │  Register Vehicle  : O(1) + O(log n) + O(log n) + O(1) + O(1)           │");
        System.out.println("  │                    = O(log n)                                           │");
        System.out.println("  │  Book Service      : O(1) per service (Queue + Stack)                   │");
        System.out.println("  │  Process Service   : O(1) + O(1) + O(n) = O(n)                          │");
        System.out.println("  │  View Services     : O(n²) (Bubble Sort)                                │");
        System.out.println("  │  Generate Bill     : O(n) (Linear Search)                               │");
        System.out.println("  │  View Customers    : O(n) (Iterate through list)                        │");
        System.out.println("  └─────────────────────────────────────────────────────────────────────────┘");

        System.out.println("\n   n = Number of elements in the data structure");
        System.out.println("   V = Number of vertices, E = Number of edges (for Graph)");
        System.out.println("   All complexities are theoretical based on standard implementations");
    }
}