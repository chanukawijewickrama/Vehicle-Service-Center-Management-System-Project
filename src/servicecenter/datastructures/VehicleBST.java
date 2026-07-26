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
            System.out.println("  ⚠️ Already exists!");
            size--;
            return root;
        }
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

    public int size() { return size; }
}