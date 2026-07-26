package servicecenter.datastructures;

import servicecenter.model.Service;
import java.util.LinkedList;
import java.util.Queue;

public class ServiceQueue {
    Queue<Service> queue;

    public ServiceQueue() {
        queue = new LinkedList<>();
    }

    public void add(Service s) {
        queue.offer(s);
        // System.out.println("  ✅ Added to Queue (Position: " + queue.size() + ")");
    }

    public Service remove() {
        if (queue.isEmpty()) {
            System.out.println("  ❌ Queue is empty!");
            return null;
        }
        return queue.poll();
    }

    public void display() {
        if (queue.isEmpty()) {
            System.out.println("  No services in queue");
            return;
        }
        int count = 1;
        for (Service s : queue) {
            System.out.println("  " + count + ". " + s);
            count++;
        }
        System.out.println("  Total: " + queue.size());
    }

    public Service[] toArray() {
        return queue.toArray(new Service[0]);
    }

    public int size() { return queue.size(); }
    public boolean isEmpty() { return queue.isEmpty(); }
}