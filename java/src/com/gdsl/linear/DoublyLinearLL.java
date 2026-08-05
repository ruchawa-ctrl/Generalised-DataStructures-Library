package com.gdsl.linear;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Generic Doubly Linear Linked List.
 * Every node keeps a link to both its previous and next node,
 * allowing traversal in either direction.
 *
 * @param <T> any data type
 */
public class DoublyLinearLL<T> implements Iterable<T> {

    private static class Node<T> {
        T data;
        Node<T> next;
        Node<T> prev;

        Node(T data) {
            this.data = data;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public void insertFirst(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }

    public void insertLast(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }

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
            newNode.prev = temp;
            temp.next.prev = newNode;
            temp.next = newNode;
            size++;
        }
    }

    public T deleteFirst() {
        if (head == null) {
            throw new NoSuchElementException("List is empty");
        }
        T data = head.data;
        if (size == 1) {
            head = null;
            tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }
        size--;
        return data;
    }

    public T deleteLast() {
        if (head == null) {
            throw new NoSuchElementException("List is empty");
        }
        T data = tail.data;
        if (size == 1) {
            head = null;
            tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
        }
        size--;
        return data;
    }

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
        for (int i = 1; i < pos; i++) {
            temp = temp.next;
        }
        T data = temp.data;
        temp.prev.next = temp.next;
        temp.next.prev = temp.prev;
        size--;
        return data;
    }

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

    public int count() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    public void display() {
        System.out.println(this);
    }

    /** Prints the list from tail to head, proving the backward links work. */
    public void displayReverse() {
        StringBuilder sb = new StringBuilder("NULL <- ");
        for (Node<T> temp = tail; temp != null; temp = temp.prev) {
            sb.append("| ").append(temp.data).append(" | <-> ");
        }
        System.out.println(sb.append("NULL").toString());
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("NULL <- ");
        for (Node<T> temp = head; temp != null; temp = temp.next) {
            sb.append("| ").append(temp.data).append(" | <-> ");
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
