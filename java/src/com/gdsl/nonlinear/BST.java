package com.gdsl.nonlinear;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Generic Binary Search Tree.
 * For every node, all keys in the left subtree are smaller and all keys in the
 * right subtree are larger. Duplicates are ignored.
 *
 * @param <T> any comparable data type
 */
public class BST<T extends Comparable<T>> {

    private static class Node<T> {
        T data;
        Node<T> left;
        Node<T> right;

        Node(T data) {
            this.data = data;
        }
    }

    private Node<T> root;
    private int size;

    /** Inserts a key. Returns false if the key already exists. */
    public boolean insert(T data) {
        if (data == null) {
            throw new IllegalArgumentException("BST does not accept null keys");
        }
        int before = size;
        root = insertRec(root, data);
        return size > before;
    }

    private Node<T> insertRec(Node<T> node, T data) {
        if (node == null) {
            size++;
            return new Node<>(data);
        }
        int cmp = data.compareTo(node.data);
        if (cmp < 0) {
            node.left = insertRec(node.left, data);
        } else if (cmp > 0) {
            node.right = insertRec(node.right, data);
        }
        return node;
    }

    /** Returns true if the key is present. Average O(log n). */
    public boolean search(T key) {
        Node<T> curr = root;
        while (curr != null) {
            int cmp = key.compareTo(curr.data);
            if (cmp == 0) {
                return true;
            }
            curr = (cmp < 0) ? curr.left : curr.right;
        }
        return false;
    }

    /** Deletes a key. Returns false if the key was not found. */
    public boolean delete(T key) {
        int before = size;
        root = deleteRec(root, key);
        return size < before;
    }

    private Node<T> deleteRec(Node<T> node, T key) {
        if (node == null) {
            return null;
        }
        int cmp = key.compareTo(node.data);
        if (cmp < 0) {
            node.left = deleteRec(node.left, key);
        } else if (cmp > 0) {
            node.right = deleteRec(node.right, key);
        } else {
            // Case 1 & 2: zero or one child.
            if (node.left == null) {
                size--;
                return node.right;
            }
            if (node.right == null) {
                size--;
                return node.left;
            }
            // Case 3: two children - replace with the inorder successor.
            Node<T> successor = node.right;
            while (successor.left != null) {
                successor = successor.left;
            }
            node.data = successor.data;
            node.right = deleteRec(node.right, successor.data);
        }
        return node;
    }

    public T min() {
        if (root == null) {
            throw new NoSuchElementException("Tree is empty");
        }
        Node<T> curr = root;
        while (curr.left != null) {
            curr = curr.left;
        }
        return curr.data;
    }

    public T max() {
        if (root == null) {
            throw new NoSuchElementException("Tree is empty");
        }
        Node<T> curr = root;
        while (curr.right != null) {
            curr = curr.right;
        }
        return curr.data;
    }

    /** Left - Root - Right. Always yields the keys in sorted order. */
    public List<T> inorder() {
        List<T> out = new ArrayList<>();
        inorderRec(root, out);
        return out;
    }

    private void inorderRec(Node<T> node, List<T> out) {
        if (node == null) {
            return;
        }
        inorderRec(node.left, out);
        out.add(node.data);
        inorderRec(node.right, out);
    }

    /** Root - Left - Right. */
    public List<T> preorder() {
        List<T> out = new ArrayList<>();
        preorderRec(root, out);
        return out;
    }

    private void preorderRec(Node<T> node, List<T> out) {
        if (node == null) {
            return;
        }
        out.add(node.data);
        preorderRec(node.left, out);
        preorderRec(node.right, out);
    }

    /** Left - Right - Root. */
    public List<T> postorder() {
        List<T> out = new ArrayList<>();
        postorderRec(root, out);
        return out;
    }

    private void postorderRec(Node<T> node, List<T> out) {
        if (node == null) {
            return;
        }
        postorderRec(node.left, out);
        postorderRec(node.right, out);
        out.add(node.data);
    }

    /** Breadth first traversal, level by level. */
    public List<T> levelorder() {
        List<T> out = new ArrayList<>();
        if (root == null) {
            return out;
        }
        LinkedList<Node<T>> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            Node<T> curr = queue.removeFirst();
            out.add(curr.data);
            if (curr.left != null) {
                queue.add(curr.left);
            }
            if (curr.right != null) {
                queue.add(curr.right);
            }
        }
        return out;
    }

    public int count() {
        return size;
    }

    /** Number of nodes with no children. */
    public int countLeaves() {
        return countLeavesRec(root);
    }

    private int countLeavesRec(Node<T> node) {
        if (node == null) {
            return 0;
        }
        if (node.left == null && node.right == null) {
            return 1;
        }
        return countLeavesRec(node.left) + countLeavesRec(node.right);
    }

    /** Number of nodes having exactly two children. */
    public int countParents() {
        return countParentsRec(root);
    }

    private int countParentsRec(Node<T> node) {
        if (node == null) {
            return 0;
        }
        int self = (node.left != null && node.right != null) ? 1 : 0;
        return self + countParentsRec(node.left) + countParentsRec(node.right);
    }

    /** Height in edges; an empty tree is -1 and a single node is 0. */
    public int height() {
        return heightRec(root);
    }

    private int heightRec(Node<T> node) {
        if (node == null) {
            return -1;
        }
        return 1 + Math.max(heightRec(node.left), heightRec(node.right));
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        root = null;
        size = 0;
    }

    /** Prints the tree rotated 90 degrees counter-clockwise. */
    public void display() {
        displayRec(root, 0);
    }

    private void displayRec(Node<T> node, int depth) {
        if (node == null) {
            return;
        }
        displayRec(node.right, depth + 1);
        for (int i = 0; i < depth; i++) {
            System.out.print("      ");
        }
        System.out.println(node.data);
        displayRec(node.left, depth + 1);
    }

    @Override
    public String toString() {
        return inorder().toString();
    }
}
