package servicecenter.datastructures;

import servicecenter.model.Vehicle;

public class VehicleBST {
    Node root;
    int size;

    class Node {
        Vehicle data;
        Node left, right;
        Node(Vehicle data) { this.data = data; }
    }

    public void insert(Vehicle v) {
        root = insertRec(root, v);
        size++;
    }

    Node insertRec(Node root, Vehicle v) {
        if (root == null) return new Node(v);

        if (v.number.compareTo(root.data.number) < 0) {
            root.left = insertRec(root.left, v);
        } else if (v.number.compareTo(root.data.number) > 0) {
            root.right = insertRec(root.right, v);
        } else {
            // System.out.println("  ⚠️ Already exists!");
            size--;
            return root;
        }
        return root;
    }

    public Vehicle search(String number) {
        return searchRec(root, number);
    }

    Vehicle searchRec(Node root, String number) {
        if (root == null) return null;
        if (number.compareTo(root.data.number) == 0) return root.data;
        else if (number.compareTo(root.data.number) < 0) return searchRec(root.left, number);
        else return searchRec(root.right, number);
    }

    public boolean delete(String number) {
        Node result = deleteRec(root, number);
        if (result != null) {
            root = result;
            size--;
            return true;
        }
        return false;
    }

    Node deleteRec(Node root, String number) {
        if (root == null) return null;
        if (number.compareTo(root.data.number) < 0) {
            root.left = deleteRec(root.left, number);
        } else if (number.compareTo(root.data.number) > 0) {
            root.right = deleteRec(root.right, number);
        } else {
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;
            Node successor = findMin(root.right);
            root.data = successor.data;
            root.right = deleteRec(root.right, successor.data.number);
        }
        return root;
    }

    Node findMin(Node root) {
        while (root.left != null) root = root.left;
        return root;
    }

    public void inorder() {
        System.out.println("  BST Inorder (Sorted):");
        inorderRec(root);
        System.out.println();
    }

    void inorderRec(Node root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.println("    " + root.data);
            inorderRec(root.right);
        }
    }

    public void preorder() {
        System.out.println("  BST Preorder:");
        preorderRec(root);
        System.out.println();
    }

    void preorderRec(Node root) {
        if (root != null) {
            System.out.println("    " + root.data);
            preorderRec(root.left);
            preorderRec(root.right);
        }
    }

    public void postorder() {
        System.out.println("  BST Postorder:");
        postorderRec(root);
        System.out.println();
    }

    void postorderRec(Node root) {
        if (root != null) {
            postorderRec(root.left);
            postorderRec(root.right);
            System.out.println("    " + root.data);
        }
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }
}