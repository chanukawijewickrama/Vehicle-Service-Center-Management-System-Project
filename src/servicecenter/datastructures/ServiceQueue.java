package servicecenter.datastructures;

import servicecenter.model.Service;
import java.util.LinkedList;
import java.util.Queue;

public class ServiceQueue {
    private Queue<Service> queue;
    private int maxSize;

    // Constructor with default max size
    public ServiceQueue() {
        this.queue = new LinkedList<>();
        this.maxSize = 100;
    }

    // Constructor with custom max size
    public ServiceQueue(int maxSize) {
        this.queue = new LinkedList<>();
        this.maxSize = maxSize;
    }

    // Add service to queue (enqueue)
    public boolean enqueue(Service service) {
        if (queue.size() >= maxSize) {
            System.out.println("Queue is full! Cannot add more services.");
            return false;
        }
        return queue.offer(service);
    }

    // Remove and return service from queue (dequeue)
    public Service dequeue() {
        if (queue.isEmpty()) {
            System.out.println("Queue is empty! No services to process.");
            return null;
        }
        return queue.poll();
    }

    // Peek at front service without removing
    public Service peek() {
        if (queue.isEmpty()) {
            return null;
        }
        return queue.peek();
    }

    // Get queue size
    public int size() {
        return queue.size();
    }

    // Check if queue is empty
    public boolean isEmpty() {
        return queue.isEmpty();
    }

    // Check if queue is full
    public boolean isFull() {
        return queue.size() >= maxSize;
    }

    // Clear all services
    public void clear() {
        queue.clear();
    }

    // Display all services in queue
    public void displayAll() {
        if (queue.isEmpty()) {
            System.out.println("Queue is empty! No services waiting.");
            return;
        }

        System.out.println("=== Service Queue ===");
        int count = 1;
        for (Service service : queue) {
            System.out.println(count + ". " + service);
            count++;
        }
        System.out.println("Total: " + size() + " services waiting");
    }

    // Get max size
    public int getMaxSize() {
        return maxSize;
    }

    // Set max size
    public void setMaxSize(int maxSize) {
        this.maxSize = maxSize;
    }
}