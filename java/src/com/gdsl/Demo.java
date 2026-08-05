package com.gdsl;

import com.gdsl.algo.Searching;
import com.gdsl.algo.Sorting;
import com.gdsl.linear.DoublyCircularLL;
import com.gdsl.linear.DoublyLinearLL;
import com.gdsl.linear.Queue;
import com.gdsl.linear.SinglyCircularLL;
import com.gdsl.linear.SinglyLinearLL;
import com.gdsl.linear.Stack;
import com.gdsl.nonlinear.BST;

import java.util.Arrays;
import java.util.Comparator;

/**
 * Client application that exercises every structure and algorithm in the
 * Generalised Data Structures Library.
 */
public class Demo {

    private static void banner(String title) {
        System.out.println();
        System.out.println("=========================================================");
        System.out.println("  " + title);
        System.out.println("=========================================================");
    }

    public static void main(String[] args) {
        System.out.println("#########################################################");
        System.out.println("   GENERALISED DATA STRUCTURES LIBRARY - JAVA EDITION");
        System.out.println("#########################################################");

        singlyLinearDemo();
        singlyCircularDemo();
        doublyLinearDemo();
        doublyCircularDemo();
        stackDemo();
        queueDemo();
        bstDemo();
        searchingDemo();
        sortingDemo();
        genericProofDemo();

        System.out.println();
        System.out.println("All demonstrations completed successfully.");
    }

    // ---------------------------------------------------------------- lists
    private static void singlyLinearDemo() {
        banner("1. Singly Linear Linked List <Integer>");
        SinglyLinearLL<Integer> list = new SinglyLinearLL<>();

        list.insertFirst(30);
        list.insertFirst(20);
        list.insertFirst(10);
        list.insertLast(40);
        list.insertLast(50);
        System.out.print("After inserts        : ");
        list.display();

        list.insertAtPos(25, 3);
        System.out.print("Insert 25 at pos 3   : ");
        list.display();

        System.out.println("Count                : " + list.count());
        System.out.println("Search 40            : position " + list.search(40));
        System.out.println("Search 99            : position " + list.search(99));
        System.out.println("Element at pos 2     : " + list.get(2));

        System.out.println("Deleted first        : " + list.deleteFirst());
        System.out.println("Deleted last         : " + list.deleteLast());
        System.out.println("Deleted at pos 2     : " + list.deleteAtPos(2));
        System.out.print("After deletes        : ");
        list.display();

        list.reverse();
        System.out.print("After reverse        : ");
        list.display();

        System.out.print("Enhanced for loop    : ");
        for (int value : list) {
            System.out.print(value + " ");
        }
        System.out.println();
    }

    private static void singlyCircularDemo() {
        banner("2. Singly Circular Linked List <String>");
        SinglyCircularLL<String> list = new SinglyCircularLL<>();

        list.insertLast("Java");
        list.insertLast("C++");
        list.insertLast("Python");
        list.insertFirst("C");
        System.out.print("After inserts        : ");
        list.display();

        list.insertAtPos("Go", 3);
        System.out.print("Insert Go at pos 3   : ");
        list.display();

        System.out.println("Count                : " + list.count());
        System.out.println("Search \"Python\"      : position " + list.search("Python"));
        System.out.println("Deleted first        : " + list.deleteFirst());
        System.out.println("Deleted last         : " + list.deleteLast());
        System.out.print("Final list           : ");
        list.display();
    }

    private static void doublyLinearDemo() {
        banner("3. Doubly Linear Linked List <Integer>");
        DoublyLinearLL<Integer> list = new DoublyLinearLL<>();

        list.insertLast(11);
        list.insertLast(22);
        list.insertLast(33);
        list.insertFirst(5);
        System.out.print("Forward              : ");
        list.display();
        System.out.print("Backward             : ");
        list.displayReverse();

        list.insertAtPos(17, 3);
        System.out.print("Insert 17 at pos 3   : ");
        list.display();

        System.out.println("Count                : " + list.count());
        System.out.println("Deleted at pos 2     : " + list.deleteAtPos(2));
        System.out.print("Final list           : ");
        list.display();
    }

    private static void doublyCircularDemo() {
        banner("4. Doubly Circular Linked List <Character>");
        DoublyCircularLL<Character> list = new DoublyCircularLL<>();

        list.insertLast('A');
        list.insertLast('B');
        list.insertLast('C');
        list.insertFirst('Z');
        System.out.print("Forward              : ");
        list.display();
        System.out.print("Backward             : ");
        list.displayReverse();

        System.out.println("Count                : " + list.count());
        System.out.println("Search 'B'           : position " + list.search('B'));
        System.out.println("Deleted first        : " + list.deleteFirst());
        System.out.println("Deleted last         : " + list.deleteLast());
        System.out.print("Final list           : ");
        list.display();
    }

    // --------------------------------------------------------------- stack
    private static void stackDemo() {
        banner("5. Stack <Integer> (LIFO)");
        Stack<Integer> stack = new Stack<>();

        for (int i = 10; i <= 50; i += 10) {
            stack.push(i);
            System.out.println("Pushed               : " + i);
        }
        System.out.print("Stack                : ");
        stack.display();
        System.out.println("Peek                 : " + stack.peek());
        System.out.println("Popped               : " + stack.pop());
        System.out.println("Popped               : " + stack.pop());
        System.out.print("Stack                : ");
        stack.display();
        System.out.println("Count                : " + stack.count());

        System.out.println("Use case - reverse   : " + reverseUsingStack("MARVELLOUS"));
    }

    /** Classic stack use case: reversing a string. */
    private static String reverseUsingStack(String input) {
        Stack<Character> stack = new Stack<>();
        for (char ch : input.toCharArray()) {
            stack.push(ch);
        }
        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty()) {
            sb.append(stack.pop());
        }
        return sb.toString();
    }

    // --------------------------------------------------------------- queue
    private static void queueDemo() {
        banner("6. Queue <String> (FIFO)");
        Queue<String> queue = new Queue<>();

        queue.enqueue("Ticket-1");
        queue.enqueue("Ticket-2");
        queue.enqueue("Ticket-3");
        queue.enqueue("Ticket-4");
        System.out.print("Queue                : ");
        queue.display();

        System.out.println("Peek                 : " + queue.peek());
        System.out.println("Served               : " + queue.dequeue());
        System.out.println("Served               : " + queue.dequeue());
        System.out.print("Queue                : ");
        queue.display();
        System.out.println("Count                : " + queue.count());
    }

    // ----------------------------------------------------------------- bst
    private static void bstDemo() {
        banner("7. Binary Search Tree <Integer>");
        BST<Integer> tree = new BST<>();

        int[] keys = {50, 30, 70, 20, 40, 60, 80, 35};
        for (int key : keys) {
            tree.insert(key);
        }
        System.out.println("Inserted             : " + Arrays.toString(keys));
        System.out.println("Duplicate insert 50  : " + tree.insert(50) + " (rejected)");

        System.out.println();
        System.out.println("Tree (rotated 90 degrees, right subtree on top):");
        tree.display();
        System.out.println();

        System.out.println("Inorder   (sorted)   : " + tree.inorder());
        System.out.println("Preorder             : " + tree.preorder());
        System.out.println("Postorder            : " + tree.postorder());
        System.out.println("Levelorder           : " + tree.levelorder());

        System.out.println("Node count           : " + tree.count());
        System.out.println("Leaf count           : " + tree.countLeaves());
        System.out.println("Nodes with 2 children: " + tree.countParents());
        System.out.println("Height (edges)       : " + tree.height());
        System.out.println("Minimum / Maximum    : " + tree.min() + " / " + tree.max());

        System.out.println("Search 40            : " + tree.search(40));
        System.out.println("Search 45            : " + tree.search(45));

        tree.delete(20);
        System.out.println("Delete 20 (leaf)     : " + tree.inorder());
        tree.delete(30);
        System.out.println("Delete 30 (1 child)  : " + tree.inorder());
        tree.delete(50);
        System.out.println("Delete 50 (2 childs) : " + tree.inorder());
    }

    // ----------------------------------------------------------- searching
    private static void searchingDemo() {
        banner("8. Searching Algorithms");
        Integer[] unsorted = {42, 8, 15, 4, 23, 16};
        Integer[] sorted = {4, 8, 15, 16, 23, 42};

        System.out.println("Unsorted array       : " + Arrays.toString(unsorted));
        System.out.println("Linear search 23     : index " + Searching.linearSearch(unsorted, 23));
        System.out.println("Linear search 99     : index " + Searching.linearSearch(unsorted, 99));

        System.out.println("Sorted array         : " + Arrays.toString(sorted));
        System.out.println("Binary search 16     : index " + Searching.binarySearch(sorted, 16));
        System.out.println("Binary search 5      : index " + Searching.binarySearch(sorted, 5));
        System.out.println("Recursive binary 42  : index " + Searching.binarySearchRecursive(sorted, 42));

        String[] names = {"Amit", "Priya", "Rahul", "Amit", "Sneha"};
        System.out.println("Names                : " + Arrays.toString(names));
        System.out.println("Frequency of Amit    : " + Searching.frequency(names, "Amit"));
    }

    // ------------------------------------------------------------- sorting
    private static void sortingDemo() {
        banner("9. Sorting Algorithms");
        Integer[] source = {64, 25, 12, 22, 11, 90, 1};
        System.out.println("Original             : " + Arrays.toString(source));

        Integer[] a = source.clone();
        Sorting.bubbleSort(a);
        System.out.println("Bubble sort          : " + Arrays.toString(a));

        Integer[] b = source.clone();
        Sorting.selectionSort(b);
        System.out.println("Selection sort       : " + Arrays.toString(b));

        Integer[] c = source.clone();
        Sorting.insertionSort(c);
        System.out.println("Insertion sort       : " + Arrays.toString(c));

        Integer[] d = source.clone();
        Sorting.mergeSort(d);
        System.out.println("Merge sort           : " + Arrays.toString(d));

        Integer[] e = source.clone();
        Sorting.quickSort(e);
        System.out.println("Quick sort           : " + Arrays.toString(e));
        System.out.println("isSorted check       : " + Sorting.isSorted(e));

        String[] words = {"mango", "apple", "cherry", "banana"};
        Sorting.quickSort(words);
        System.out.println("Strings quick sorted : " + Arrays.toString(words));

        Integer[] desc = source.clone();
        Sorting.mergeSort(desc, Comparator.reverseOrder());
        System.out.println("Descending (custom)  : " + Arrays.toString(desc));
    }

    // ------------------------------------------------------- custom object
    private static void genericProofDemo() {
        banner("10. Same Library, Custom Objects");

        Employee[] staff = {
            new Employee(103, "Sanskar", 85000),
            new Employee(101, "Riya", 92000),
            new Employee(105, "Karan", 61000),
            new Employee(102, "Neha", 74000)
        };

        Sorting.insertionSort(staff);
        System.out.println("Sorted by id         : " + Arrays.toString(staff));

        Sorting.mergeSort(staff, Comparator.<Employee>comparingDouble(Employee::getSalary));
        System.out.println("Sorted by salary     : " + Arrays.toString(staff));

        BST<Employee> tree = new BST<>();
        for (Employee emp : staff) {
            tree.insert(emp);
        }
        System.out.println("BST inorder by id    : " + tree.inorder());
        System.out.println("Lowest id employee   : " + tree.min());

        Queue<Employee> onboarding = new Queue<>();
        for (Employee emp : staff) {
            onboarding.enqueue(emp);
        }
        System.out.println("Onboarding queue     : " + onboarding);
        System.out.println("Next to onboard      : " + onboarding.dequeue());

        SinglyLinearLL<Employee> roster = new SinglyLinearLL<>();
        roster.insertLast(staff[0]);
        roster.insertLast(staff[1]);
        System.out.println("Roster list          : " + roster);
    }
}
