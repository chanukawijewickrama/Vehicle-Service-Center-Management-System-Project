package servicecenter.datastructures;

import servicecenter.model.Vehicle;

public class VehicleAVL {
    Node root;
    int size;

    class Node {
        Vehicle data;
        Node left, right;
        int height;
        Node(Vehicle data) { this.data = data; height = 1; }
    }

    int height(Node n) { return n == null ? 0 : n.height; }
    int balance(Node n) { return n == null ? 0 : height(n.left) - height(n.right); }

    Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;
        x.right = y;
        y.left = T2;
        y.height = 1 + Math.max(height(y.left), height(y.right));
        x.height = 1 + Math.max(height(x.left), height(x.right));
        return x;
    }

    Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;
        y.left = x;
        x.right = T2;
        x.height = 1 + Math.max(height(x.left), height(x.right));
        y.height = 1 + Math.max(height(y.left), height(y.right));
        return y;
    }

    public void insert(Vehicle v) {
        root = insertRec(root, v);
        size++;
    }

    Node insertRec(Node node, Vehicle v) {
        if (node == null) return new Node(v);

        if (v.number.compareTo(node.data.number) < 0) {
            node.left = insertRec(node.left, v);
        } else if (v.number.compareTo(node.data.number) > 0) {
            node.right = insertRec(node.right, v);
        } else {
            System.out.println("  ⚠️ Already exists!");
            size--;
            return node;
        }

        node.height = 1 + Math.max(height(node.left), height(node.right));
        int bal = balance(node);

        if (bal > 1 && v.number.compareTo(node.left.data.number) < 0) return rightRotate(node);
        if (bal < -1 && v.number.compareTo(node.right.data.number) > 0) return leftRotate(node);
        if (bal > 1 && v.number.compareTo(node.left.data.number) > 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }
        if (bal < -1 && v.number.compareTo(node.right.data.number) < 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }
        return node;
    }

    public void inorder() {
        System.out.println("  AVL Inorder (Sorted):");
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