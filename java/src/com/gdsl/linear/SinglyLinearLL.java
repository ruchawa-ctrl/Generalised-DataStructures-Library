package com.gdsl.linear;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Generic Singly Linear Linked List.
 * Each node holds a reference to the next node; the last node points to null.
 *
 * @param <T> any data type
 */
public class SinglyLinearLL<T> implements Iterable<T> {

    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node<T> head;
    private int size;

    public SinglyLinearLL() {
        this.head = null;
        this.size = 0;
    }

    /** Inserts an element at the start of the list. O(1) */
    public void insertFirst(T data) {
        Node<T> newNode = new Node<>(data);
        newNode.next = head;
        head = newNode;
        size++;
    }

    /** Inserts an element at the end of the list. O(n) */
    public void insertLast(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
        } else {
            Node<T> temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
        size++;
    }

    /** Inserts an element at a 1-based position. */
    public void insertAtPos(T data, int pos) {
        if (pos < 1 || pos > size + 1) {
            throw new IndexOutOfBoundsException("Invalid position: " + pos);
        }
        if (pos == 1) {
            insertFirst(data);
        } else if (pos == size + 1) {
            insertLast(data);
        } else {
            Node<T> temp = head;
            for (int i = 1; i < pos - 1; i++) {
                temp = temp.next;
            }
            Node<T> newNode = new Node<>(data);
            newNode.next = temp.next;
            temp.next = newNode;
            size++;
        }
    }

    /** Removes and returns the first element. O(1) */
    public T deleteFirst() {
        if (head == null) {
            throw new NoSuchElementException("List is empty");
        }
        T data = head.data;
        head = head.next;
        size--;
        return data;
    }

    /** Removes and returns the last element. O(n) */
    public T deleteLast() {
        if (head == null) {
            throw new NoSuchElementException("List is empty");
        }
        T data;
        if (head.next == null) {
            data = head.data;
            head = null;
        } else {
            Node<T> temp = head;
            while (temp.next.next != null) {
                temp = temp.next;
            }
            data = temp.next.data;
            temp.next = null;
        }
        size--;
        return data;
    }

    /** Removes and returns the element at a 1-based position. */
    public T deleteAtPos(int pos) {
        if (pos < 1 || pos > size) {
            throw new IndexOutOfBoundsException("Invalid position: " + pos);
        }
        if (pos == 1) {
            return deleteFirst();
        }
        if (pos == size) {
            return deleteLast();
        }
        Node<T> temp = head;
        for (int i = 1; i < pos - 1; i++) {
            temp = temp.next;
        }
        T data = temp.next.data;
        temp.next = temp.next.next;
        size--;
        return data;
    }

    /** Returns the element at a 1-based position without removing it. */
    public T get(int pos) {
        if (pos < 1 || pos > size) {
            throw new IndexOutOfBoundsException("Invalid position: " + pos);
        }
        Node<T> temp = head;
        for (int i = 1; i < pos; i++) {
            temp = temp.next;
        }
        return temp.data;
    }

    /** Returns the 1-based position of key, or -1 if absent. */
    public int search(T key) {
        Node<T> temp = head;
        int pos = 1;
        while (temp != null) {
            if (temp.data == null ? key == null : temp.data.equals(key)) {
                return pos;
            }
            temp = temp.next;
            pos++;
        }
        return -1;
    }

    public boolean contains(T key) {
        return search(key) != -1;
    }

    /** Reverses the list in place. */
    public void reverse() {
        Node<T> prev = null;
        Node<T> curr = head;
        while (curr != null) {
            Node<T> next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    public int count() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        head = null;
        size = 0;
    }

    public void display() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("NULL <- ");
        for (Node<T> temp = head; temp != null; temp = temp.next) {
            sb.append("| ").append(temp.data).append(" | -> ");
        }
        return sb.append("NULL").toString();
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Node<T> curr = head;

            @Override
            public boolean hasNext() {
                return curr != null;
            }

            @Override
            public T next() {
                if (curr == null) {
                    throw new NoSuchElementException();
                }
                T data = curr.data;
                curr = curr.next;
                return data;
            }
        };
    }
}
