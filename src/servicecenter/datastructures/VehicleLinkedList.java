package servicecenter.datastructures;

import servicecenter.model.Vehicle;

public class VehicleLinkedList {
    Node head;
    int size;

    class Node {
        Vehicle data;
        Node next;
        Node(Vehicle data) { this.data = data; }
    }

    public void add(Vehicle v) {
        Node newNode = new Node(v);
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) temp = temp.next;
            temp.next = newNode;
        }
        size++;
        // System.out.println("  ✅ Added to Linked List");
    }

    public boolean remove(String number) {
        if (head == null) return false;
        if (head.data.number.equals(number)) {
            head = head.next;
            size--;
            return true;
        }
        Node temp = head;
        while (temp.next != null && !temp.next.data.number.equals(number)) {
            temp = temp.next;
        }
        if (temp.next == null) return false;
        temp.next = temp.next.next;
        size--;
        return true;
    }

    public Vehicle search(String number) {
        Node temp = head;
        while (temp != null) {
            if (temp.data.number.equals(number)) return temp.data;
            temp = temp.next;
        }
        return null;
    }

    public void display() {
        if (head == null) {
            System.out.println("  No vehicles");
            return;
        }
        Node temp = head;
        int count = 1;
        while (temp != null) {
            System.out.println("  " + count + ". " + temp.data);
            temp = temp.next;
            count++;
        }
        System.out.println("  Total: " + size);
    }

    public Vehicle[] toArray() {
        Vehicle[] arr = new Vehicle[size];
        Node temp = head;
        int i = 0;
        while (temp != null) {
            arr[i] = temp.data;
            temp = temp.next;
            i++;
        }
        return arr;
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }
}