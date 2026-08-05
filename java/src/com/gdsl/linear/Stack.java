package com.gdsl.linear;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Generic Stack (LIFO - Last In First Out).
 * Built on top of a singly linked chain, so push/pop/peek are all O(1)
 * and the stack grows without any fixed capacity limit.
 *
 * @param <T> any data type
 */
public class Stack<T> implements Iterable<T> {

    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
        }
    }

    private Node<T> top;
    private int size;

    /** Pushes an element onto the top of the stack. O(1) */
    public void push(T data) {
        Node<T> newNode = new Node<>(data);
        newNode.next = top;
        top = newNode;
        size++;
    }

    /** Removes and returns the top element. O(1) */
    public T pop() {
        if (top == null) {
            throw new NoSuchElementException("Stack underflow: stack is empty");
        }
        T data = top.data;
        top = top.next;
        size--;
        return data;
    }

    /** Returns the top element without removing it. O(1) */
    public T peek() {
        if (top == null) {
            throw new NoSuchElementException("Stack is empty");
        }
        return top.data;
    }

    public boolean contains(T key) {
        for (Node<T> temp = top; temp != null; temp = temp.next) {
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
        top = null;
        size = 0;
    }

    public void display() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("TOP -> ");
        for (Node<T> temp = top; temp != null; temp = temp.next) {
            sb.append("| ").append(temp.data).append(" | ");
        }
        return sb.append("<- BOTTOM").toString();
    }

    /** Iterates from top to bottom. */
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Node<T> curr = top;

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
