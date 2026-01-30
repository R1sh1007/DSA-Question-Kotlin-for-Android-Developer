package com.example.dsainkotlin.array.javaCode;

import java.util.Arrays;

/**
 * Created by Rishi Porwal
 */
public class SortingJava {

    public void bubbleSort() {
        int[] arr = {10, 2, 14, 7, 1, 15};
        boolean swap;
        do {
            swap = false;
            for (int i = 1; i < arr.length; i++) {
                if (arr[i] < arr[i - 1]) {
                    // Swap elements
                    int temp = arr[i];
                    arr[i] = arr[i - 1];
                    arr[i - 1] = temp;
                    swap = true;
                }
            }
        } while (swap);
        System.out.println(Arrays.toString(arr));
    }

    /*
     * Find the smallest element in the unsorted part of the array.
     * Swap it with the first element of the unsorted part.
     * Repeat this for the rest of the array until it's sorted.
     */
    public void selectionSort() {
        int[] arr = {10, 2, 14, 7, 1};
        int n = arr.length;
        System.out.println("Before Sort-----> " + Arrays.toString(arr));

        for (int i = 0; i < n; i++) {
            int minIndex = i;

            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            if (minIndex != i) {
                // Swap elements
                int temp = arr[i];
                arr[i] = arr[minIndex];
                arr[minIndex] = temp;
            }
        }
        System.out.println("After Sort----> " + Arrays.toString(arr));
    }

    /*
     * Start with the first element (already "sorted").
     * Pick the next element and insert it into the correct position in the "sorted" part.
     * Repeat until all elements are sorted.
     */
    public void insertionSort() {
        int[] arr = {10, 2, 14, 7, 1};

        for (int i = 1; i < arr.length; i++) {
            int j = i;
            while (j > 0 && arr[j] < arr[j - 1]) {
                // Swap elements
                int temp = arr[j];
                arr[j] = arr[j - 1];
                arr[j - 1] = temp;
                j--;
            }
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void main(String[] args) {
        SortingJava obj = new SortingJava();
        // obj.bubbleSort();
        // obj.selectionSort();
        // obj.insertionSort();
    }
}