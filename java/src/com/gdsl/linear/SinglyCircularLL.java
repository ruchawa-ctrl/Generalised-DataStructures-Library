package com.gdsl.linear;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Generic Singly Circular Linked List.
 * The last node points back to the first node, forming a cycle.
 *
 * @param <T> any data type
 */
public class SinglyCircularLL<T> implements Iterable<T> {

    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public SinglyCircularLL() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public void insertFirst(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
        tail.next = head;
        size++;
    }

    public void insertLast(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        tail.next = head;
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
            tail.next = head;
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
            Node<T> temp = head;
            while (temp.next != tail) {
                temp = temp.next;
            }
            temp.next = head;
            tail = temp;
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
        for (int i = 1; i < pos - 1; i++) {
            temp = temp.next;
        }
        T data = temp.next.data;
        temp.next = temp.next.next;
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
        for (int pos = 1; pos <= size; pos++) {
            if (temp.data == null ? key == null : temp.data.equals(key)) {
                return pos;
            }
            temp = temp.next;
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

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Node<T> temp = head;
        for (int i = 0; i < size; i++) {
            sb.append("| ").append(temp.data).append(" | -> ");
            temp = temp.next;
        }
        return sb.append("(back to head)").toString();
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Node<T> curr = head;
            private int visited = 0;

            @Override
            public boolean hasNext() {
                return visited < size;
            }

            @Override
            public T next() {
                if (visited >= size) {
                    throw new NoSuchElementException();
                }
                T data = curr.data;
                curr = curr.next;
                visited++;
                return data;
            }
        };
    }
}
