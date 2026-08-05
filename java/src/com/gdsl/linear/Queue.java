package com.gdsl.linear;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Generic Queue (FIFO - First In First Out).
 * Keeps both a front and a rear pointer so enqueue and dequeue are both O(1).
 *
 * @param <T> any data type
 */
public class Queue<T> implements Iterable<T> {

    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
        }
    }

    private Node<T> front;
    private Node<T> rear;
    private int size;

    /** Adds an element at the rear of the queue. O(1) */
    public void enqueue(T data) {
        Node<T> newNode = new Node<>(data);
        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    /** Removes and returns the element at the front. O(1) */
    public T dequeue() {
        if (front == null) {
            throw new NoSuchElementException("Queue underflow: queue is empty");
        }
        T data = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        return data;
    }

    /** Returns the front element without removing it. O(1) */
    public T peek() {
        if (front == null) {
            throw new NoSuchElementException("Queue is empty");
        }
        return front.data;
    }

    public boolean contains(T key) {
        for (Node<T> temp = front; temp != null; temp = temp.next) {
            if (temp.data == null ? key == null : temp.data.equals(key)) {
                return true;
            }
        }
        return false;
    }

    public int count() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        front = null;
        rear = null;
        size = 0;
    }

    public void display() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("FRONT -> ");
        for (Node<T> temp = front; temp != null; temp = temp.next) {
            sb.append("| ").append(temp.data).append(" | ");
        }
        return sb.append("<- REAR").toString();
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Node<T> curr = front;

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
