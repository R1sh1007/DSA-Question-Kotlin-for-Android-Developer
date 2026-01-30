package com.example.dsainkotlin.array.javaCode;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Created by Rishi Porwal
 */
public class PracticeQuestionInJava {

    // Write a program in Java to find the k-th smallest element in an array using a PriorityQueue.
    // Input: [7, 10, 4, 3, 20, 15], k = 3
    // Output: 7
    public void ksmallest() {
        Integer[] arr = {7, 10, 4, 3, 20, 15};
        int kvalue = 3;
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        for (int n : arr) {
            maxHeap.add(n);
            if (maxHeap.size() > kvalue) {
                maxHeap.poll();
            }
        }

        System.out.println(maxHeap.peek());
    }

    // Write a program in Java to find the k-th largest element in an array using a PriorityQueue.
    // Input: [7, 10, 4, 3, 20, 15], k = 3
    // Output: 10
    public void klargest() {
        Integer[] arr = {7, 10, 4, 3, 20, 15};
        int kvalue = 3;
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int n : arr) {
            minHeap.add(n);
            if (minHeap.size() > kvalue) {
                minHeap.poll();
            }
        }

        System.out.println(minHeap.peek());
    }

    // Write a Java program to calculate the product of array except self without using division.
    // Input: [1, 2, 3, 4]
    // Output: [24, 12, 8, 6]
    public void productExceptSelf() {
        int[] arr = {1, 2, 3, 4};
        int n = arr.length;
        int[] leftArray = new int[n];
        int[] rightArray = new int[n];
        int[] result = new int[n];

        Arrays.fill(leftArray, 1);
        Arrays.fill(rightArray, 1);

        for (int i = 1; i < n; i++) {
            leftArray[i] = leftArray[i - 1] * arr[i - 1];
        }

        for (int i = n - 2; i >= 0; i--) {
            rightArray[i] = rightArray[i + 1] * arr[i + 1];
        }

        for (int i = 0; i < n; i++) {
            result[i] = leftArray[i] * rightArray[i];
        }

        System.out.println(Arrays.toString(leftArray));
        System.out.println(Arrays.toString(rightArray));
        System.out.println(Arrays.toString(result));
    }

    // O(n) complexity solution
    public void productExceptSelfOptimized() {
        int[] arr = {1, 2, 3, 4};
        int n = arr.length;
        int[] result = new int[n];
        Arrays.fill(result, 1);

        int prefix = 1;
        for (int i = 0; i < n; i++) {
            result[i] = prefix;
            prefix *= arr[i];
        }

        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            result[i] *= suffix;
            suffix *= arr[i];
        }

        System.out.println(Arrays.toString(result));
    }

    // Write a Java program to find the maximum ascending subarray sum.
    public void maxSubArraySum() {
        int[] arr = {10, 20, 30, 5, 10, 50};
        int maxSum = 0;
        int currentSum = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[i - 1]) {
                currentSum += arr[i];
            } else {
                currentSum = arr[i];
            }
            maxSum = Math.max(maxSum, currentSum);
        }
        System.out.println(maxSum);
    }

    // 1. Wave Array
    public void waveArray() {
        List<Integer> arr = new ArrayList<>(Arrays.asList(3, 6, 5, 10, 7, 20));

        for (int i = 0; i < arr.size(); i++) {
            if (i % 2 == 0) {
                if (i > 0 && arr.get(i) < arr.get(i - 1)) {
                    swap(arr, i - 1, i);
                }
                if (i < arr.size() - 1 && arr.get(i) < arr.get(i + 1)) {
                    swap(arr, i + 1, i);
                }
            }
        }
        System.out.println(arr);
    }

    private void swap(List<Integer> arr, int i, int j) {
        int temp = arr.get(i);
        arr.set(i, arr.get(j));
        arr.set(j, temp);
    }

    // 2. K Anagram
    public boolean Kanagram() {
        String str1 = "fodr";
        String str2 = "gork";
        int kValue = 2;

        if (str1.length() != str2.length()) {
            return false;
        }

        Map<Character, Integer> freq1 = new HashMap<>();
        Map<Character, Integer> freq2 = new HashMap<>();

        for (char c : str1.toCharArray()) {
            freq1.put(c, freq1.getOrDefault(c, 0) + 1);
        }

        for (char c : str2.toCharArray()) {
            freq2.put(c, freq2.getOrDefault(c, 0) + 1);
        }

        int diff = 0;
        for (Map.Entry<Character, Integer> entry : freq1.entrySet()) {
            char ch = entry.getKey();
            int count1 = entry.getValue();
            int count2 = freq2.getOrDefault(ch, 0);
            if (count1 > count2) {
                diff += count1 - count2;
            }
        }
        return diff <= kValue;
    }

    // 3. Lemon Water Selling (Lemonade Change Problem)
    public boolean lemonWaterSelling() {
        int[] arr = {5, 5, 5, 10, 20};
        int five = 0;
        int ten = 0;

        for (int rupe : arr) {
            if (rupe == 5) {
                five++;
            } else if (rupe == 10) {
                if (five > 0) {
                    five--;
                    ten++;
                } else {
                    return false;
                }
            } else {
                if (five > 0 && ten > 0) {
                    five--;
                    ten--;
                } else if (five >= 3) {
                    five -= 3;
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    // 4. String Compression
    public void stringCompression() {
        String str = "aaabbc";
        StringBuilder stringResult = new StringBuilder();

        Map<Character, Integer> charmap = new HashMap<>();
        for (char c : str.toCharArray()) {
            charmap.put(c, charmap.getOrDefault(c, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : charmap.entrySet()) {
            stringResult.append(entry.getKey()).append(entry.getValue());
        }

        if (str.length() >= stringResult.length()) {
            System.out.println(stringResult.toString());
        } else {
            System.out.println(str);
        }
    }

    // 5. 132 Pattern
    public boolean patter132() {
        int[] arr = {3, 1, 4, 2};
        for (int i = 0; i < arr.length - 2; i++) {
            for (int j = i + 1; j < arr.length - 1; j++) {
                for (int k = j + 1; k < arr.length; k++) {
                    if (arr[i] < arr[k] && arr[k] < arr[j]) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    // O(n) approach
    public boolean find132patternOptimal(int[] nums) {
        int third = Integer.MIN_VALUE;
        Stack<Integer> stack = new Stack<>();

        for (int i = nums.length - 1; i >= 0; i--) {
            if (nums[i] < third) return true;

            while (!stack.isEmpty() && nums[i] > stack.peek()) {
                third = stack.pop();
            }

            stack.push(nums[i]);
        }
        return false;
    }

    // 6. Moore's Voting Algorithm (Majority Element)
    public int majorityElement() {
        int[] arr = {2, 2, 1, 1, 1, 2, 2};
        Map<Integer, Integer> map = new HashMap<>();
        int appearlimit = arr.length / 2;

        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
            if (map.get(num) > appearlimit) {
                return num;
            }
        }
        return -1;
    }

    // 7. Remove All Occurrences of a Number
    public void removeGivenValue() {
        int[] arr = {3, 2, 2, 3};
        int i = 0;
        int j = 0;
        int value = 3;

        while (j < arr.length) {
            if (arr[j] != value) {
                arr[i] = arr[j];
                i++;
            }
            j++;
        }
        System.out.println(Arrays.toString(Arrays.copyOfRange(arr, 0, i)));
    }

    // 8. Maximum Ascending Subarray Sum
    public void maimumAssendingArray() {
        int[] arr = {10, 20, 30, 5, 10, 50};
        int maxsum = arr[0];
        int currentsum = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[i - 1]) {
                currentsum += arr[i];
            } else {
                currentsum = arr[i];
            }
            maxsum = Math.max(maxsum, currentsum);
        }
        System.out.println(maxsum);
    }

    // 9. Find Pivot Index
    public int findPivot() {
        int[] arr = {1, 7, 3, 6, 5, 6};
        int leftSum = 0;
        int totalSum = Arrays.stream(arr).sum();

        for (int i = 0; i < arr.length; i++) {
            int rightSum = totalSum - leftSum - arr[i];
            if (leftSum == rightSum) {
                return i;
            }
            leftSum += arr[i];
        }
        return -1;
    }

    // 10. Count Distinct Elements in Every Window of Size k
    public void disticktElement() {
        int[] arr = {1, 2, 1, 3, 4, 2, 3};
        List<Integer> result = new ArrayList<>();
        int k = 4;

        for (int i = 0; i < arr.length - k + 1; i++) {
            Set<Integer> distinctValue = new HashSet<>();
            for (int j = i; j < i + k; j++) {
                distinctValue.add(arr[j]);
            }
            result.add(distinctValue.size());
        }
        System.out.println(result);
    }

    // 11. Minimum Steps to Reach a Number
    public void minStep() {
        int target = 5;
        int sum = 0;
        int step = 0;

        while (sum < target || (sum - target) % 2 != 0) {
            step++;
            sum += step;
        }
        System.out.println(step);
    }

    // 12. Merge Intervals
    public void margeInterVal() {
        int[][] arr = {
                {1, 3},
                {2, 6},
                {15, 18},
                {8, 10}
        };
        List<int[]> merged = new ArrayList<>();

        System.out.println("Before Sort " + Arrays.deepToString(arr));
        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

        int[] current = arr[0];
        for (int i = 1; i < arr.length; i++) {
            int[] next = arr[i];
            if (current[1] >= next[0]) {
                current[1] = Math.max(current[1], next[1]);
            } else {
                merged.add(current);
                current = next;
            }
        }
        merged.add(current);

        System.out.println("After Sort " + Arrays.deepToString(arr));
        System.out.println("After Merge---> " + merged.stream()
                .map(Arrays::toString)
                .collect(Collectors.joining(", ", "[", "]")));
    }

    // 13. Maximum Subarray (Kadane's Algorithm)
    public void maximunSubarray() {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int maxsum = arr[0];
        int currentSum = arr[0];

        for (int i = 1; i < arr.length; i++) {
            currentSum = Math.max(arr[i], currentSum + arr[i]);
            maxsum = Math.max(maxsum, currentSum);
        }
        System.out.println("Max Sum is -->" + maxsum);
    }

    // 14. Trapping Rain Water
    public void rainWater() {
        // Implementation would go here
    }

    // 15. Subarray with Given Sum
    public void subArraySum() {
        int[] arr = {1, 4, 20, 3, 10, 5};
        int target = 33;
        int left = 0;
        int currentSum = 0;

        for (int right = 0; right < arr.length; right++) {
            currentSum += arr[right];
            while (currentSum > target && left <= right) {
                currentSum -= arr[left];
                left++;
            }
            if (currentSum == target) {
                System.out.println(Arrays.toString(Arrays.copyOfRange(arr, left, right + 1)));
                return;
            }
        }
    }

    // 16. Median of Two Sorted Arrays
    public void mergeAndMedian() {
        int[] arr1 = {1, 2};
        int[] arr2 = {3, 4};

        int[] mergeArray = new int[arr1.length + arr2.length];
        int i = 0, j = 0, k = 0;

        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] < arr2[j]) {
                mergeArray[k++] = arr1[i++];
            } else {
                mergeArray[k++] = arr2[j++];
            }
        }

        while (i < arr1.length) {
            mergeArray[k++] = arr1[i++];
        }
        while (j < arr2.length) {
            mergeArray[k++] = arr2[j++];
        }

        int mergeArraySize = mergeArray.length;
        if (mergeArraySize % 2 == 1) {
            System.out.println("Array size is Odd Then Median is middle element " +
                    mergeArray[mergeArraySize / 2]);
        } else {
            double evenMedian = (mergeArray[mergeArraySize / 2 - 1] +
                    mergeArray[mergeArraySize / 2]) / 2.0;
            System.out.println("Array size is Even Then Median is middle element and first front from median " + evenMedian);
        }
    }

    // 17. Missing Number in Array (1 to N)
    public void findmissingNum() {
        int[] arr = {1, 2, 4, 5, 6};
        int n = arr.length + 1;
        int totalsum = (n * (n + 1)) / 2;
        int arrsum = Arrays.stream(arr).sum();
        System.out.println(totalsum - arrsum);
    }

    // Other way
    public int findMissingNumberSorting(int[] arr) {
        Arrays.sort(arr);
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != i + 1) {
                return i + 1;
            }
        }
        return arr.length + 1;
    }

    // 18. Partition Labels
    public void partitionLabels() {
        String str = "ababcbacadefegdehijhklij";
        Map<Character, Integer> lastIndex = new HashMap<>();

        for (int i = 0; i < str.length(); i++) {
            lastIndex.put(str.charAt(i), i);
        }

        List<Integer> result = new ArrayList<>();
        int end = 0;
        int start = 0;

        for (int i = 0; i < str.length(); i++) {
            end = Math.max(end, lastIndex.get(str.charAt(i)));
            if (i == end) {
                result.add(i - start + 1);
                start = i + 1;
            }
        }
        System.out.println(result);
    }

    public static void main(String[] args) {
        PracticeQuestionInJava obj = new PracticeQuestionInJava();
        // Call methods here to test
        // obj.ksmallest();
        // obj.klargest();
        // obj.productExceptSelf();
        // obj.maxSubArraySum();
        obj.waveArray();
    }
}