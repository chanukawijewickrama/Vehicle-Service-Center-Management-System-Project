package servicecenter.datastructures;

import servicecenter.model.Vehicle;

public class VehicleBST {
    private Node root;
    private int size;

    // Inner Node class
    private static class Node {
        Vehicle data;
        Node left;
        Node right;

        Node(Vehicle data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    // Constructor
    public VehicleBST() {
        root = null;
        size = 0;
    }

    // Insert vehicle (public method)
    public void insert(Vehicle vehicle) {
        root = insertRec(root, vehicle);
        size++;
    }

    // Recursive insert
    private Node insertRec(Node root, Vehicle vehicle) {
        if (root == null) {
            return new Node(vehicle);
        }

        // Compare by vehicle number
        int compare = vehicle.getVehicleNumber().compareTo(root.data.getVehicleNumber());

        if (compare < 0) {
            root.left = insertRec(root.left, vehicle);
        } else if (compare > 0) {
            root.right = insertRec(root.right, vehicle);
        } else {
            // Duplicate vehicle number - don't insert
            System.out.println("Vehicle with number " + vehicle.getVehicleNumber() + " already exists!");
            size--;
            return root;
        }

        return root;
    }

    // Search vehicle by vehicle number
    public Vehicle search(String vehicleNumber) {
        return searchRec(root, vehicleNumber);
    }

    private Vehicle searchRec(Node root, String vehicleNumber) {
        if (root == null) {
            return null;
        }

        int compare = vehicleNumber.compareTo(root.data.getVehicleNumber());

        if (compare == 0) {
            return root.data;
        } else if (compare < 0) {
            return searchRec(root.left, vehicleNumber);
        } else {
            return searchRec(root.right, vehicleNumber);
        }
    }

    // Delete vehicle by vehicle number
    public boolean delete(String vehicleNumber) {
        Node result = deleteRec(root, vehicleNumber);
        if (result != null) {
            root = result;
            size--;
            return true;
        }
        return false;
    }

    private Node deleteRec(Node root, String vehicleNumber) {
        if (root == null) {
            return null;
        }

        int compare = vehicleNumber.compareTo(root.data.getVehicleNumber());

        if (compare < 0) {
            root.left = deleteRec(root.left, vehicleNumber);
        } else if (compare > 0) {
            root.right = deleteRec(root.right, vehicleNumber);
        } else {
            // Node to be deleted found
            // Case 1: No children
            if (root.left == null && root.right == null) {
                return null;
            }

            // Case 2: One child
            if (root.left == null) {
                return root.right;
            }
            if (root.right == null) {
                return root.left;
            }

            // Case 3: Two children
            // Find inorder successor (smallest in right subtree)
            Node successor = findMin(root.right);
            root.data = successor.data;
            root.right = deleteRec(root.right, successor.data.getVehicleNumber());
        }

        return root;
    }

    private Node findMin(Node root) {
        while (root.left != null) {
            root = root.left;
        }
        return root;
    }

    // Inorder Traversal (Sorted order by vehicle number)
    public void inorder() {
        System.out.println("=== Inorder Traversal (Sorted by Vehicle Number) ===");
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(Node root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.println(root.data);
            inorderRec(root.right);
        }
    }

    // Preorder Traversal
    public void preorder() {
        System.out.println("=== Preorder Traversal ===");
        preorderRec(root);
        System.out.println();
    }

    private void preorderRec(Node root) {
        if (root != null) {
            System.out.println(root.data);
            preorderRec(root.left);
            preorderRec(root.right);
        }
    }

    // Postorder Traversal
    public void postorder() {
        System.out.println("=== Postorder Traversal ===");
        postorderRec(root);
        System.out.println();
    }

    private void postorderRec(Node root) {
        if (root != null) {
            postorderRec(root.left);
            postorderRec(root.right);
            System.out.println(root.data);
        }
    }

    // Get size
    public int size() {
        return size;
    }

    // Check if empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Clear tree
    public void clear() {
        root = null;
        size = 0;
    }
}