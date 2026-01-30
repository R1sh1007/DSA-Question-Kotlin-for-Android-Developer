package com.example.dsainkotlin.array.javaCode;

/**
 * Created by Rishi Porwal
 */
public class BinarySerchInjava {

    public int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

//    public void product(){
//         int[] arr= {1, 2, 4, 2, 1, -3};
//         int pro=1;
//         for(int i=0 ; i<arr.length-1;i++){
//             pro =pro*arr[i];
//         }
//         System.out.println(pro);
//    }

    public static void main(String[] args) {
        int[] array = {3, 9, 10, 27, 38, 43, 82};
        BinarySerchInjava binarySearch = new BinarySerchInjava();

        int result = binarySearch.binarySearch(array, 43);

        if (result != -1) {
            System.out.println("Element found at index: " + result);
        } else {
            System.out.println("Element not found");
        }
    }
}
