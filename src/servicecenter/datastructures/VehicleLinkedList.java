package servicecenter.datastructures;

import servicecenter.model.Vehicle;

public class VehicleLinkedList {
    private Node head;
    private int size;

    // Inner Node class
    private static class Node {
        Vehicle data;
        Node next;

        Node(Vehicle data) {
            this.data = data;
            this.next = null;
        }
    }

    // Constructor
    public VehicleLinkedList() {
        head = null;
        size = 0;
    }

    // Add vehicle at the end
    public void add(Vehicle vehicle) {
        Node newNode = new Node(vehicle);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    // Add vehicle at specific position
    public void add(int index, Vehicle vehicle) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Invalid index");
        }

        Node newNode = new Node(vehicle);
        if (index == 0) {
            newNode.next = head;
            head = newNode;
        } else {
            Node current = head;
            for (int i = 0; i < index - 1; i++) {
                current = current.next;
            }
            newNode.next = current.next;
            current.next = newNode;
        }
        size++;
    }

    // Remove vehicle by vehicle number
    public boolean remove(String vehicleNumber) {
        if (head == null) {
            return false;
        }

        // If head needs to be removed
        if (head.data.getVehicleNumber().equals(vehicleNumber)) {
            head = head.next;
            size--;
            return true;
        }

        Node current = head;
        while (current.next != null && !current.next.data.getVehicleNumber().equals(vehicleNumber)) {
            current = current.next;
        }

        if (current.next == null) {
            return false;
        }

        current.next = current.next.next;
        size--;
        return true;
    }

    // Search vehicle by vehicle number
    public Vehicle search(String vehicleNumber) {
        Node current = head;
        while (current != null) {
            if (current.data.getVehicleNumber().equals(vehicleNumber)) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    // Get vehicle at specific index
    public Vehicle get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index");
        }

        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    // Display all vehicles
    public void displayAll() {
        if (head == null) {
            System.out.println("No vehicles in the list.");
            return;
        }

        Node current = head;
        int count = 1;
        while (current != null) {
            System.out.println(count + ". " + current.data);
            current = current.next;
            count++;
        }
    }

    // Convert to array for sorting
    public Vehicle[] toArray() {
        Vehicle[] array = new Vehicle[size];
        Node current = head;
        int i = 0;
        while (current != null) {
            array[i] = current.data;
            current = current.next;
            i++;
        }
        return array;
    }

    // Get size
    public int size() {
        return size;
    }

    // Check if empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Clear the list
    public void clear() {
        head = null;
        size = 0;
    }
}