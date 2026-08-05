package com.gdsl.algo;

import java.util.Comparator;

/**
 * Generic sorting algorithms.
 * Each algorithm is implemented once against a Comparator, with a convenience
 * overload that sorts by the type's natural ordering.
 */
public final class Sorting {

    private Sorting() {
        // utility class
    }

    // ------------------------------------------------------------------
    // Bubble Sort - repeatedly swaps adjacent out of order pairs.
    // Best O(n) when already sorted, Worst O(n^2). Stable, in place.
    // ------------------------------------------------------------------
    public static <T extends Comparable<? super T>> void bubbleSort(T[] arr) {
        bubbleSort(arr, Comparator.<T>naturalOrder());
    }

    public static <T> void bubbleSort(T[] arr, Comparator<? super T> cmp) {
        if (arr == null || arr.length < 2) {
            return;
        }
        for (int i = 0; i < arr.length - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (cmp.compare(arr[j], arr[j + 1]) > 0) {
                    swap(arr, j, j + 1);
                    swapped = true;
                }
            }
            if (!swapped) {
                break; // already sorted, stop early
            }
        }
    }

    // ------------------------------------------------------------------
    // Selection Sort - picks the smallest remaining element each pass.
    // Always O(n^2) comparisons but at most n-1 swaps.
    // ------------------------------------------------------------------
    public static <T extends Comparable<? super T>> void selectionSort(T[] arr) {
        selectionSort(arr, Comparator.<T>naturalOrder());
    }

    public static <T> void selectionSort(T[] arr, Comparator<? super T> cmp) {
        if (arr == null || arr.length < 2) {
            return;
        }
        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (cmp.compare(arr[j], arr[minIndex]) < 0) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                swap(arr, i, minIndex);
            }
        }
    }

    // ------------------------------------------------------------------
    // Insertion Sort - grows a sorted prefix one element at a time.
    // Best O(n), Worst O(n^2). Stable and very fast on nearly sorted data.
    // ------------------------------------------------------------------
    public static <T extends Comparable<? super T>> void insertionSort(T[] arr) {
        insertionSort(arr, Comparator.<T>naturalOrder());
    }

    public static <T> void insertionSort(T[] arr, Comparator<? super T> cmp) {
        if (arr == null || arr.length < 2) {
            return;
        }
        for (int i = 1; i < arr.length; i++) {
            T key = arr[i];
            int j = i - 1;
            while (j >= 0 && cmp.compare(arr[j], key) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    // ------------------------------------------------------------------
    // Merge Sort - divide and conquer.
    // Always O(n log n), stable, needs O(n) extra space.
    // ------------------------------------------------------------------
    public static <T extends Comparable<? super T>> void mergeSort(T[] arr) {
        mergeSort(arr, Comparator.<T>naturalOrder());
    }

    public static <T> void mergeSort(T[] arr, Comparator<? super T> cmp) {
        if (arr == null || arr.length < 2) {
            return;
        }
        Object[] aux = new Object[arr.length];
        mergeSortRec(arr, aux, 0, arr.length - 1, cmp);
    }

    private static <T> void mergeSortRec(T[] arr, Object[] aux, int low, int high, Comparator<? super T> cmp) {
        if (low >= high) {
            return;
        }
        int mid = low + (high - low) / 2;
        mergeSortRec(arr, aux, low, mid, cmp);
        mergeSortRec(arr, aux, mid + 1, high, cmp);
        merge(arr, aux, low, mid, high, cmp);
    }

    @SuppressWarnings("unchecked")
    private static <T> void merge(T[] arr, Object[] aux, int low, int mid, int high, Comparator<? super T> cmp) {
        for (int i = low; i <= high; i++) {
            aux[i] = arr[i];
        }
        int left = low;
        int right = mid + 1;
        for (int i = low; i <= high; i++) {
            if (left > mid) {
                arr[i] = (T) aux[right++];
            } else if (right > high) {
                arr[i] = (T) aux[left++];
            } else if (cmp.compare((T) aux[right], (T) aux[left]) < 0) {
                arr[i] = (T) aux[right++];
            } else {
                arr[i] = (T) aux[left++];
            }
        }
    }

    // ------------------------------------------------------------------
    // Quick Sort - partition around a pivot, then sort both halves.
    // Average O(n log n), worst O(n^2). In place, not stable.
    // ------------------------------------------------------------------
    public static <T extends Comparable<? super T>> void quickSort(T[] arr) {
        quickSort(arr, Comparator.<T>naturalOrder());
    }

    public static <T> void quickSort(T[] arr, Comparator<? super T> cmp) {
        if (arr == null || arr.length < 2) {
            return;
        }
        quickSortRec(arr, 0, arr.length - 1, cmp);
    }

    private static <T> void quickSortRec(T[] arr, int low, int high, Comparator<? super T> cmp) {
        if (low >= high) {
            return;
        }
        int pivotIndex = partition(arr, low, high, cmp);
        quickSortRec(arr, low, pivotIndex - 1, cmp);
        quickSortRec(arr, pivotIndex + 1, high, cmp);
    }

    private static <T> int partition(T[] arr, int low, int high, Comparator<? super T> cmp) {
        T pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (cmp.compare(arr[j], pivot) <= 0) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    // ------------------------------------------------------------------
    // Helpers
    // ------------------------------------------------------------------
    private static <T> void swap(T[] arr, int i, int j) {
        T temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    /** Returns true if the array is sorted in ascending natural order. */
    public static <T extends Comparable<? super T>> boolean isSorted(T[] arr) {
        return isSorted(arr, Comparator.<T>naturalOrder());
    }

    public static <T> boolean isSorted(T[] arr, Comparator<? super T> cmp) {
        if (arr == null || arr.length < 2) {
            return true;
        }
        for (int i = 1; i < arr.length; i++) {
            if (cmp.compare(arr[i - 1], arr[i]) > 0) {
                return false;
            }
        }
        return true;
    }
}
