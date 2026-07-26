package servicecenter.manager;

import servicecenter.model.*;
import servicecenter.datastructures.*;
import servicecenter.algorithms.*;

import java.util.*;

public class ServiceStation {
    // ===== Arrays (Task 1) - Member 1 =====
    private String[] serviceCategories;
    private String[] vehicleTypes;

    // ===== Data Structures =====
    private VehicleLinkedList vehicleList;      // Member 1
    private ServiceQueue serviceQueue;          // Member 2
    private UndoStack undoStack;                // Member 2
    private VehicleBST bst;                     // Member 3
    private VehicleAVL avl;                     // Member 3
    private VehicleHashTable hashTable;         // Member 5
    private ServiceGraph graph;                 // Member 4

    // ===== Set ADT (Task 2) - Member 5 =====
    private Set<String> customerIdSet;

    // ===== Collections =====
    private List<Customer> customers;
    private Scanner scanner;

    // ===== Constructor =====
    public ServiceStation() {
        // Initialize Arrays
        serviceCategories = new String[]{
                "Oil Change",
                "Tune-up",
                "Brake Service",
                "Engine Repair",
                "Tire Replacement",
                "Battery Service",
                "Wheel Alignment"
        };

        vehicleTypes = new String[]{
                "Car",
                "Van",
                "Bus",
                "Lorry"
        };

        // Initialize Data Structures
        vehicleList = new VehicleLinkedList();
        serviceQueue = new ServiceQueue(20);
        undoStack = new UndoStack(50);
        bst = new VehicleBST();
        avl = new VehicleAVL();
        hashTable = new VehicleHashTable(10);
        graph = new ServiceGraph();

        // Initialize Set ADT
        customerIdSet = new HashSet<>();

        // Initialize Collections
        customers = new ArrayList<>();
        scanner = new Scanner(System.in);

        // Initialize Graph with sample data
        initializeGraph();

        // Add sample data
        addSampleData();

        System.out.println("=== Vehicle Service Station Management System ===");
        System.out.println("System initialized successfully!\n");
    }

    // ===== Initialize Graph =====
    private void initializeGraph() {
        // Add service centers as vertices
        graph.addVertex("Main Branch");
        graph.addVertex("City Center");
        graph.addVertex("Airport Branch");
        graph.addVertex("Service Hub");

        // Add edges (connections between branches)
        graph.addEdge("Main Branch", "City Center");
        graph.addEdge("Main Branch", "Airport Branch");
        graph.addEdge("City Center", "Service Hub");
        graph.addEdge("Airport Branch", "Service Hub");
    }

    // ===== Add Sample Data =====
    private void addSampleData() {
        Vehicle v1 = new Vehicle("ABC-1234", "Car", "Toyota Corolla", "ENG-001", "John Doe", "0712345678");
        Vehicle v2 = new Vehicle("DEF-5678", "Van", "Nissan Vanette", "ENG-002", "Jane Smith", "0723456789");
        Vehicle v3 = new Vehicle("GHI-9012", "Bus", "Toyota Coaster", "ENG-003", "Bob Johnson", "0734567890");
        Vehicle v4 = new Vehicle("JKL-3456", "Lorry", "Tata Lorry", "ENG-004", "Alice Brown", "0745678901");

        vehicleList.add(v1);
        vehicleList.add(v2);
        vehicleList.add(v3);
        vehicleList.add(v4);

        bst.insert(v1);
        bst.insert(v2);
        bst.insert(v3);
        bst.insert(v4);

        avl.insert(v1);
        avl.insert(v2);
        avl.insert(v3);
        avl.insert(v4);

        hashTable.put(v1);
        hashTable.put(v2);
        hashTable.put(v3);
        hashTable.put(v4);

        // Add customers
        Customer c1 = new Customer("C001", "John Doe", "0712345678", "Colombo");
        Customer c2 = new Customer("C002", "Jane Smith", "0723456789", "Kandy");
        Customer c3 = new Customer("C003", "Bob Johnson", "0734567890", "Galle");

        customers.add(c1);
        customers.add(c2);
        customers.add(c3);
        customerIdSet.add(c1.getCustomerId());
        customerIdSet.add(c2.getCustomerId());
        customerIdSet.add(c3.getCustomerId());

        // Add services to queue
        Service s1 = new Service("S001", "ABC-1234", "Oil Change", new Date(), 5000.0);
        Service s2 = new Service("S002", "DEF-5678", "Tune-up", new Date(), 8000.0);
        serviceQueue.enqueue(s1);
        serviceQueue.enqueue(s2);
    }

    // ===== Display Main Menu =====
    public void displayMenu() {
        while (true) {
            System.out.println("\n=== Vehicle Service Station Management System ===");
            System.out.println("1. Register Vehicle");
            System.out.println("2. Register Customer");
            System.out.println("3. Book Service");
            System.out.println("4. Display All Vehicles (Linked List)");
            System.out.println("5. Search Vehicle (Linear Search)");
            System.out.println("6. Delete Vehicle");
            System.out.println("7. Undo Last Action");
            System.out.println("8. Display Service Queue");
            System.out.println("9. Process Next Service (Queue)");
            System.out.println("10. BST Operations");
            System.out.println("11. AVL Tree Operations");
            System.out.println("12. Hash Table Operations");
            System.out.println("13. Graph Operations (BFS/DFS)");
            System.out.println("14. Sorting Algorithm Comparison");
            System.out.println("15. Display Arrays (Categories & Types)");
            System.out.println("16. Display Set ADT (Customer IDs)");
            System.out.println("17. Exit");
            System.out.print("\nEnter your choice: ");

            // Handle non-integer input
            int choice;
            try {
                choice = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine();
                continue;
            }
            scanner.nextLine();

            switch (choice) {
                case 1: registerVehicle(); break;
                case 2: registerCustomer(); break;
                case 3: bookService(); break;
                case 4: displayAllVehicles(); break;
                case 5: searchVehicle(); break;
                case 6: deleteVehicle(); break;
                case 7: undoLastAction(); break;
                case 8: displayServiceQueue(); break;
                case 9: processNextService(); break;
                case 10: bstOperations(); break;
                case 11: avlOperations(); break;
                case 12: hashTableOperations(); break;
                case 13: graphOperations(); break;
                case 14: sortingComparison(); break;
                case 15: displayArrays(); break;
                case 16: displaySetADT(); break;
                case 17:
                    System.out.println("Thank you for using the system!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please enter 1-17.");
            }
        }
    }

    // ===== 1. Register Vehicle =====
    private void registerVehicle() {
        System.out.println("\n=== Register Vehicle ===");

        System.out.print("Enter Vehicle Number: ");
        String number = scanner.nextLine();

        System.out.print("Enter Vehicle Type (Car/Van/Bus/Lorry): ");
        String type = scanner.nextLine();

        System.out.print("Enter Model: ");
        String model = scanner.nextLine();

        System.out.print("Enter Engine Number: ");
        String engine = scanner.nextLine();

        System.out.print("Enter Owner Name: ");
        String owner = scanner.nextLine();

        System.out.print("Enter Owner Phone: ");
        String phone = scanner.nextLine();

        Vehicle vehicle = new Vehicle(number, type, model, engine, owner, phone);

        // Add to all data structures
        vehicleList.add(vehicle);
        bst.insert(vehicle);
        avl.insert(vehicle);
        hashTable.put(vehicle);

        // Push to undo stack
        undoStack.pushAction("Registered vehicle: " + number);

        System.out.println("Vehicle registered successfully!");
    }

    // ===== 2. Register Customer =====
    private void registerCustomer() {
        System.out.println("\n=== Register Customer ===");

        System.out.print("Enter Customer ID: ");
        String id = scanner.nextLine();

        // Check for duplicate using Set ADT
        if (customerIdSet.contains(id)) {
            System.out.println("Customer ID already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine();

        System.out.print("Enter Address: ");
        String address = scanner.nextLine();

        Customer customer = new Customer(id, name, phone, address);
        customers.add(customer);
        customerIdSet.add(id);

        undoStack.pushAction("Registered customer: " + id);
        System.out.println("Customer registered successfully!");
    }

    // ===== 3. Book Service =====
    private void bookService() {
        System.out.println("\n=== Book Service ===");

        System.out.print("Enter Service ID: ");
        String serviceId = scanner.nextLine();

        System.out.print("Enter Vehicle Number: ");
        String vehicleNumber = scanner.nextLine();

        System.out.println("Available Service Categories:");
        for (int i = 0; i < serviceCategories.length; i++) {
            System.out.println((i + 1) + ". " + serviceCategories[i]);
        }

        System.out.print("Select Service Type (1-" + serviceCategories.length + "): ");
        int choice;
        try {
            choice = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Invalid input!");
            scanner.nextLine();
            return;
        }
        scanner.nextLine();

        if (choice < 1 || choice > serviceCategories.length) {
            System.out.println("Invalid choice!");
            return;
        }

        String serviceType = serviceCategories[choice - 1];

        System.out.print("Enter Cost: ");
        double cost;
        try {
            cost = scanner.nextDouble();
        } catch (InputMismatchException e) {
            System.out.println("Invalid cost!");
            scanner.nextLine();
            return;
        }
        scanner.nextLine();

        Service service = new Service(serviceId, vehicleNumber, serviceType, new Date(), cost);
        serviceQueue.enqueue(service);

        undoStack.pushAction("Booked service: " + serviceId);
        System.out.println("Service booked successfully!");
    }

    // ===== 4. Display All Vehicles (Linked List) =====
    private void displayAllVehicles() {
        System.out.println("\n=== All Vehicles (Linked List) ===");
        if (vehicleList.isEmpty()) {
            System.out.println("No vehicles registered.");
        } else {
            System.out.println("Total Vehicles: " + vehicleList.size());
            vehicleList.displayAll();
        }
    }

    // ===== 5. Search Vehicle (Linear Search) =====
    private void searchVehicle() {
        System.out.println("\n=== Search Vehicle ===");
        System.out.print("Enter Vehicle Number: ");
        String number = scanner.nextLine();

        Vehicle[] array = vehicleList.toArray();
        int index = Search.linearSearch(array, number);

        if (index != -1) {
            System.out.println("Vehicle found at index " + index + ":");
            System.out.println(array[index]);
        } else {
            System.out.println("Vehicle not found!");
        }
    }

    // ===== 6. Delete Vehicle =====
    private void deleteVehicle() {
        System.out.println("\n=== Delete Vehicle ===");
        System.out.print("Enter Vehicle Number: ");
        String number = scanner.nextLine();

        if (vehicleList.remove(number)) {
            bst.delete(number);
            avl.delete(number);
            hashTable.remove(number);
            undoStack.pushAction("Deleted vehicle: " + number);
            System.out.println("Vehicle deleted successfully!");
        } else {
            System.out.println("Vehicle not found!");
        }
    }

    // ===== 7. Undo Last Action =====
    private void undoLastAction() {
        System.out.println("\n=== Undo Last Action ===");
        String result = undoStack.undo();
        if (result != null) {
            System.out.println(result);
        }
    }

    // ===== 8. Display Service Queue =====
    private void displayServiceQueue() {
        System.out.println("\n=== Service Queue ===");
        serviceQueue.displayAll();
    }

    // ===== 9. Process Next Service =====
    private void processNextService() {
        System.out.println("\n=== Process Next Service ===");
        Service service = serviceQueue.dequeue();
        if (service != null) {
            System.out.println("Processing service: " + service);
            undoStack.pushAction("Processed service: " + service.getServiceId());
        }
    }

    // ===== 10. BST Operations =====
    private void bstOperations() {
        System.out.println("\n=== BST Operations ===");
        System.out.println("1. Insert Vehicle");
        System.out.println("2. Search Vehicle");
        System.out.println("3. Delete Vehicle");
        System.out.println("4. Inorder Traversal");
        System.out.println("5. Preorder Traversal");
        System.out.println("6. Postorder Traversal");
        System.out.print("Choose option: ");

        int choice;
        try {
            choice = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Invalid input!");
            scanner.nextLine();
            return;
        }
        scanner.nextLine();

        switch (choice) {
            case 1:
                registerVehicle();
                break;
            case 2:
                System.out.print("Enter Vehicle Number: ");
                String num = scanner.nextLine();
                Vehicle v = bst.search(num);
                if (v != null) {
                    System.out.println("Found: " + v);
                } else {
                    System.out.println("Not found!");
                }
                break;
            case 3:
                System.out.print("Enter Vehicle Number: ");
                String delNum = scanner.nextLine();
                if (bst.delete(delNum)) {
                    System.out.println("Deleted successfully!");
                } else {
                    System.out.println("Not found!");
                }
                break;
            case 4:
                bst.inorder();
                break;
            case 5:
                bst.preorder();
                break;
            case 6:
                bst.postorder();
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }

    // ===== 11. AVL Tree Operations =====
    private void avlOperations() {
        System.out.println("\n=== AVL Tree Operations ===");
        System.out.println("1. Insert Vehicle");
        System.out.println("2. Search Vehicle");
        System.out.println("3. Delete Vehicle");
        System.out.println("4. Inorder Traversal");
        System.out.println("5. Preorder Traversal");
        System.out.println("6. Postorder Traversal");
        System.out.print("Choose option: ");

        int choice;
        try {
            choice = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Invalid input!");
            scanner.nextLine();
            return;
        }
        scanner.nextLine();

        switch (choice) {
            case 1:
                registerVehicle();
                break;
            case 2:
                System.out.print("Enter Vehicle Number: ");
                String num = scanner.nextLine();
                Vehicle v = avl.search(num);
                if (v != null) {
                    System.out.println("Found: " + v);
                } else {
                    System.out.println("Not found!");
                }
                break;
            case 3:
                System.out.print("Enter Vehicle Number: ");
                String delNum = scanner.nextLine();
                if (avl.delete(delNum)) {
                    System.out.println("Deleted successfully!");
                } else {
                    System.out.println("Not found!");
                }
                break;
            case 4:
                avl.inorder();
                break;
            case 5:
                avl.preorder();
                break;
            case 6:
                avl.postorder();
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }

    // ===== 12. Hash Table Operations =====
    private void hashTableOperations() {
        System.out.println("\n=== Hash Table Operations ===");
        System.out.println("1. Insert Vehicle");
        System.out.println("2. Search Vehicle");
        System.out.println("3. Delete Vehicle");
        System.out.println("4. Display All");
        System.out.println("5. Display Statistics");
        System.out.print("Choose option: ");

        int choice;
        try {
            choice = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Invalid input!");
            scanner.nextLine();
            return;
        }
        scanner.nextLine();

        switch (choice) {
            case 1:
                registerVehicle();
                break;
            case 2:
                System.out.print("Enter Vehicle Number: ");
                String num = scanner.nextLine();
                Vehicle v = hashTable.get(num);
                if (v != null) {
                    System.out.println("Found: " + v);
                } else {
                    System.out.println("Not found!");
                }
                break;
            case 3:
                System.out.print("Enter Vehicle Number: ");
                String delNum = scanner.nextLine();
                hashTable.remove(delNum);
                break;
            case 4:
                hashTable.displayAll();
                break;
            case 5:
                hashTable.displayStatistics();
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }

    // ===== 13. Graph Operations =====
    private void graphOperations() {
        System.out.println("\n=== Graph Operations ===");
        System.out.println("1. Display Graph");
        System.out.println("2. BFS Traversal");
        System.out.println("3. DFS Traversal");
        System.out.println("4. Add Vertex");
        System.out.println("5. Add Edge");
        System.out.print("Choose option: ");

        int choice;
        try {
            choice = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Invalid input!");
            scanner.nextLine();
            return;
        }
        scanner.nextLine();

        switch (choice) {
            case 1:
                graph.displayGraph();
                break;
            case 2:
                System.out.print("Enter start vertex: ");
                String startBFS = scanner.nextLine();
                graph.bfs(startBFS);
                break;
            case 3:
                System.out.print("Enter start vertex: ");
                String startDFS = scanner.nextLine();
                graph.dfs(startDFS);
                break;
            case 4:
                System.out.print("Enter vertex name: ");
                String vertex = scanner.nextLine();
                graph.addVertex(vertex);
                break;
            case 5:
                System.out.print("Enter from vertex: ");
                String from = scanner.nextLine();
                System.out.print("Enter to vertex: ");
                String to = scanner.nextLine();
                graph.addEdge(from, to);
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }

    // ===== 14. Sorting Algorithm Comparison =====
    private void sortingComparison() {
        System.out.println("\n=== Sorting Algorithm Comparison ===");
        Vehicle[] vehicles = vehicleList.toArray();

        if (vehicles.length == 0) {
            System.out.println("No vehicles to sort!");
            return;
        }

        Sort.compareSortingAlgorithms(vehicles);
    }

    // ===== 15. Display Arrays =====
    private void displayArrays() {
        System.out.println("\n=== Arrays (Task 1) ===");

        System.out.println("\nService Categories:");
        for (int i = 0; i < serviceCategories.length; i++) {
            System.out.println((i + 1) + ". " + serviceCategories[i]);
        }

        System.out.println("\nVehicle Types:");
        for (int i = 0; i < vehicleTypes.length; i++) {
            System.out.println((i + 1) + ". " + vehicleTypes[i]);
        }
    }

    // ===== 16. Display Set ADT =====
    private void displaySetADT() {
        System.out.println("\n=== Set ADT (Customer IDs) ===");
        System.out.println("Total Customers: " + customerIdSet.size());

        if (customerIdSet.isEmpty()) {
            System.out.println("No customers registered.");
        } else {
            System.out.println("Customer IDs:");
            for (String id : customerIdSet) {
                System.out.println("  - " + id);
            }
        }
    }
}