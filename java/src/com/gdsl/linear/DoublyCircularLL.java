package com.gdsl.linear;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Generic Doubly Circular Linked List.
 * tail.next points to head and head.prev points to tail,
 * so the list can be traversed endlessly in both directions.
 *
 * @param <T> any data type
 */
public class DoublyCircularLL<T> implements Iterable<T> {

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

    private void link() {
        tail.next = head;
        head.prev = tail;
    }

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
        link();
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
        link();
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
            link();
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
            link();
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

    /** Prints the list backwards starting from the tail. */
    public void displayReverse() {
        StringBuilder sb = new StringBuilder();
        Node<T> temp = tail;
        for (int i = 0; i < size; i++) {
            sb.append("| ").append(temp.data).append(" | <-> ");
            temp = temp.prev;
        }
        System.out.println(sb.append("(back to tail)").toString());
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Node<T> temp = head;
        for (int i = 0; i < size; i++) {
            sb.append("| ").append(temp.data).append(" | <-> ");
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
