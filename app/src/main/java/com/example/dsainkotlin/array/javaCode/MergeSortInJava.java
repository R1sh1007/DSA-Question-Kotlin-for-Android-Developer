package com.example.dsainkotlin.array.javaCode;


import java.util.Arrays;

/**
 * Created by Rishi Porwal
 */
public class MergeSortInJava {

    public int[] mergeSort(int[] arr) {
        if (arr.length <= 1) {
            return arr;
        }
        int mid = arr.length / 2;
        int[] left = Arrays.copyOfRange(arr, 0, mid);
        int[] right = Arrays.copyOfRange(arr, mid, arr.length);
        return merge(mergeSort(left), mergeSort(right));
    }

    public int[] merge(int[] left, int[] right) {
        int i = 0;
        int j = 0;
        int[] mergeArray = new int[left.length + right.length];
        int k = 0;

        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                mergeArray[k] = left[i];
                i++;
            } else {
                mergeArray[k] = right[j];
                j++;
            }
            k++;
        }

        while (i < left.length) {
            mergeArray[k] = left[i];
            i++;
            k++;
        }
        while (j < right.length) {
            mergeArray[k] = right[j];
            j++;
            k++;
        }

        return mergeArray;
    }

    public static void main(String[] args) {
        int[] array = {38, 27, 43, 3, 9, 82, 10};
        MergeSortInJava mearg = new MergeSortInJava();
        int[] sortedArray = mearg.mergeSort(array);

        System.out.print("Sorted Array: ");
        for (int i = 0; i < sortedArray.length; i++) {
            System.out.print(sortedArray[i]);
            if (i < sortedArray.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}