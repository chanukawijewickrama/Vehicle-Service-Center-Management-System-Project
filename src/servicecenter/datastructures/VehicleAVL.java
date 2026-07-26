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
            // System.out.println("  ⚠️ Already exists!");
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

    Node deleteRec(Node node, String number) {
        if (node == null) return null;
        if (number.compareTo(node.data.number) < 0) {
            node.left = deleteRec(node.left, number);
        } else if (number.compareTo(node.data.number) > 0) {
            node.right = deleteRec(node.right, number);
        } else {
            if (node.left == null || node.right == null) {
                Node temp = (node.left != null) ? node.left : node.right;
                if (temp == null) return null;
                else return temp;
            } else {
                Node successor = findMin(node.right);
                node.data = successor.data;
                node.right = deleteRec(node.right, successor.data.number);
            }
        }
        node.height = 1 + Math.max(height(node.left), height(node.right));
        int bal = balance(node);
        if (bal > 1 && balance(node.left) >= 0) return rightRotate(node);
        if (bal > 1 && balance(node.left) < 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }
        if (bal < -1 && balance(node.right) <= 0) return leftRotate(node);
        if (bal < -1 && balance(node.right) > 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }
        return node;
    }

    Node findMin(Node root) {
        while (root.left != null) root = root.left;
        return root;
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

    public void preorder() {
        System.out.println("  AVL Preorder:");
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
        System.out.println("  AVL Postorder:");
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