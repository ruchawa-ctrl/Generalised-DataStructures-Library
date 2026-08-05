package com.gdsl.algo;

import java.util.Comparator;

/**
 * Generic searching algorithms.
 * Every method works on an array of any type, either by natural ordering
 * or by a caller supplied Comparator.
 */
public final class Searching {

    private Searching() {
        // utility class
    }

    /**
     * Linear Search - checks every element from left to right.
     * Works on unsorted data. Time: O(n), Space: O(1).
     *
     * @return index of the first match, or -1 if not found
     */
    public static <T> int linearSearch(T[] arr, T key) {
        if (arr == null) {
            return -1;
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == null ? key == null : arr[i].equals(key)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Binary Search - repeatedly halves the search space.
     * The array MUST already be sorted in ascending order.
     * Time: O(log n), Space: O(1).
     *
     * @return index of a match, or -1 if not found
     */
    public static <T extends Comparable<? super T>> int binarySearch(T[] arr, T key) {
        return binarySearch(arr, key, Comparator.<T>naturalOrder());
    }

    /** Binary Search using a custom ordering. The array must be sorted by the same Comparator. */
    public static <T> int binarySearch(T[] arr, T key, Comparator<? super T> cmp) {
        if (arr == null) {
            return -1;
        }
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int result = cmp.compare(arr[mid], key);
            if (result == 0) {
                return mid;
            } else if (result < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    /** Recursive flavour of binary search, kept for teaching purposes. */
    public static <T extends Comparable<? super T>> int binarySearchRecursive(T[] arr, T key) {
        if (arr == null) {
            return -1;
        }
        return binarySearchRec(arr, key, 0, arr.length - 1);
    }

    private static <T extends Comparable<? super T>> int binarySearchRec(T[] arr, T key, int low, int high) {
        if (low > high) {
            return -1;
        }
        int mid = low + (high - low) / 2;
        int result = arr[mid].compareTo(key);
        if (result == 0) {
            return mid;
        }
        if (result < 0) {
            return binarySearchRec(arr, key, mid + 1, high);
        }
        return binarySearchRec(arr, key, low, mid - 1);
    }

    /** Returns how many times key occurs in the array. */
    public static <T> int frequency(T[] arr, T key) {
        int freq = 0;
        if (arr == null) {
            return 0;
        }
        for (T element : arr) {
            if (element == null ? key == null : element.equals(key)) {
                freq++;
            }
        }
        return freq;
    }
}
