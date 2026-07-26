package servicecenter.datastructures;

import servicecenter.model.Vehicle;

public class VehicleAVL {
    private Node root;
    private int size;

    // Inner Node class
    private static class Node {
        Vehicle data;
        Node left;
        Node right;
        int height;

        Node(Vehicle data) {
            this.data = data;
            this.left = null;
            this.right = null;
            this.height = 1;
        }
    }

    // Constructor
    public VehicleAVL() {
        root = null;
        size = 0;
    }

    // Get height of node
    private int height(Node node) {
        return node == null ? 0 : node.height;
    }

    // Get balance factor
    private int getBalance(Node node) {
        return node == null ? 0 : height(node.left) - height(node.right);
    }

    // Update height of node
    private void updateHeight(Node node) {
        if (node != null) {
            node.height = 1 + Math.max(height(node.left), height(node.right));
        }
    }

    // Right Rotation
    private Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        // Perform rotation
        x.right = y;
        y.left = T2;

        // Update heights
        updateHeight(y);
        updateHeight(x);

        return x;
    }

    // Left Rotation
    private Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        // Perform rotation
        y.left = x;
        x.right = T2;

        // Update heights
        updateHeight(x);
        updateHeight(y);

        return y;
    }

    // Insert vehicle (public method)
    public void insert(Vehicle vehicle) {
        root = insertRec(root, vehicle);
        size++;
    }

    // Recursive insert with AVL balancing
    private Node insertRec(Node node, Vehicle vehicle) {
        if (node == null) {
            return new Node(vehicle);
        }

        int compare = vehicle.getVehicleNumber().compareTo(node.data.getVehicleNumber());

        if (compare < 0) {
            node.left = insertRec(node.left, vehicle);
        } else if (compare > 0) {
            node.right = insertRec(node.right, vehicle);
        } else {
            System.out.println("Vehicle with number " + vehicle.getVehicleNumber() + " already exists!");
            size--;
            return node;
        }

        // Update height
        updateHeight(node);

        // Check balance and rotate if needed
        int balance = getBalance(node);

        // Left-Left Case
        if (balance > 1 && vehicle.getVehicleNumber().compareTo(node.left.data.getVehicleNumber()) < 0) {
            return rightRotate(node);
        }

        // Right-Right Case
        if (balance < -1 && vehicle.getVehicleNumber().compareTo(node.right.data.getVehicleNumber()) > 0) {
            return leftRotate(node);
        }

        // Left-Right Case
        if (balance > 1 && vehicle.getVehicleNumber().compareTo(node.left.data.getVehicleNumber()) > 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // Right-Left Case
        if (balance < -1 && vehicle.getVehicleNumber().compareTo(node.right.data.getVehicleNumber()) < 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    // Search vehicle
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

    // Delete vehicle
    public boolean delete(String vehicleNumber) {
        Node result = deleteRec(root, vehicleNumber);
        if (result != null) {
            root = result;
            size--;
            return true;
        }
        return false;
    }

    private Node deleteRec(Node node, String vehicleNumber) {
        if (node == null) {
            return null;
        }

        int compare = vehicleNumber.compareTo(node.data.getVehicleNumber());

        if (compare < 0) {
            node.left = deleteRec(node.left, vehicleNumber);
        } else if (compare > 0) {
            node.right = deleteRec(node.right, vehicleNumber);
        } else {
            // Node to delete found
            if (node.left == null || node.right == null) {
                Node temp = (node.left != null) ? node.left : node.right;
                if (temp == null) {
                    return null;
                } else {
                    return temp;
                }
            } else {
                Node successor = findMin(node.right);
                node.data = successor.data;
                node.right = deleteRec(node.right, successor.data.getVehicleNumber());
            }
        }

        // Update height
        updateHeight(node);

        // Check balance and rotate if needed
        int balance = getBalance(node);

        // Left-Left Case
        if (balance > 1 && getBalance(node.left) >= 0) {
            return rightRotate(node);
        }

        // Left-Right Case
        if (balance > 1 && getBalance(node.left) < 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // Right-Right Case
        if (balance < -1 && getBalance(node.right) <= 0) {
            return leftRotate(node);
        }

        // Right-Left Case
        if (balance < -1 && getBalance(node.right) > 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    private Node findMin(Node root) {
        while (root.left != null) {
            root = root.left;
        }
        return root;
    }

    // Traversals
    public void inorder() {
        System.out.println("=== AVL Inorder Traversal ===");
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

    public void preorder() {
        System.out.println("=== AVL Preorder Traversal ===");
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

    public void postorder() {
        System.out.println("=== AVL Postorder Traversal ===");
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

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        root = null;
        size = 0;
    }
}