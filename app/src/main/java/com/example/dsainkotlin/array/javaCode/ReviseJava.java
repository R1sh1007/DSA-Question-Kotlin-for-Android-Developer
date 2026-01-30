package com.example.dsainkotlin.array.update;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Created by Rishi Porwal
 * Collection of various algorithms and their implementations
 */
public class ReviseJava {
    private int[] arr = {2, 1, 15, 3, 4, 5, 21};

    /**
     * Calculates the sum of all elements in the array
     * Time Complexity: O(n) - iterates through all elements once
     * Space Complexity: O(1) - uses only a single variable
     */
    public void sumArray() {
        int sum = 0;
        for (int a : arr) {
            sum += a;
        }
        System.out.println("Sum Of array======> " + sum);
    }

    /**
     * Prints the Fibonacci series up to 10 terms
     * Time Complexity: O(n) - iterates n times (10 in this case)
     * Space Complexity: O(1) - uses only constant space
     */
    public void fibabbonacciSeriest() {
        int n1 = 0;
        int n2 = 1;
        System.out.println(n1);
        for (int i = 1; i <= 10; i++) {
            int n3 = n1 + n2;
            System.out.println(n3);
            n1 = n2;
            n2 = n3;
        }
    }

    /**
     * Rearranges array by sorting then reversing the second half
     * Time Complexity: O(n²) - uses bubble sort which is O(n²)
     * Space Complexity: O(1) - sorts in place with constant extra space
     */
    public void rearrange() {
        // Bubble sort implementation
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j + 1];
                    arr[j + 1] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        int start = arr.length / 2;
        int end = arr.length - 1;

        // Reverse the second half
        while (start < end) {
            int temp = arr[end];
            arr[end] = arr[start];
            arr[start] = temp;
            start++;
            end--;
        }
        System.out.println(Arrays.toString(arr));
    }

    /**
     * Finds the maximum number in the array
     * Time Complexity: O(n) - single pass through the array
     * Space Complexity: O(1) - uses only constant space
     */
    public void maxNum() {
        int Lmaix = arr[0];
        for (int num : arr) {
            if (Lmaix < num) {
                Lmaix = num;
            }
        }
        System.out.println("max num is " + Lmaix);
    }

    /**
     * Finds the second maximum number in the array
     * Time Complexity: O(n) - single pass through the array
     * Space Complexity: O(1) - uses only constant space
     */
    public void secondMax() {
        int smax = Integer.MIN_VALUE;
        int max = Integer.MIN_VALUE;
        for (int num : arr) {
            if (max < num) {
                smax = max;
                max = num;
            } else if (smax < num && max != num) {
                smax = num;
            }
        }
        System.out.println("max num is " + smax);
    }

    /**
     * Prints a special number sequence up to 500
     * Time Complexity: O(√n) - grows with square root of n
     * Space Complexity: O(1) - uses only constant space
     */
    public void sequenceNum() {
        int number = 1;
        int increment = 2;
        while (number <= 500) {
            System.out.println(number);
            number = number + increment;
            increment += 2;
        }
    }

    /**
     * Sorts binary array (0s and 1s) using two-pointer technique
     * Time Complexity: O(n) - single pass through the array
     * Space Complexity: O(1) - sorts in place with constant extra space
     */
    public void zeroOneSort() {
        int[] arr = {1, 0, 0, 1, 0, 1, 0, 1, 1, 0};
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            if (arr[start] == 1 && arr[end] == 0) {
                int temp = arr[start];
                arr[start] = arr[end];
                arr[end] = temp;
                start++;
                end--;
            } else if (arr[start] == 0) {
                start++;
            } else if (arr[end] == 1) {
                end--;
            }
        }
        System.out.println(Arrays.toString(arr));
    }

    /**
     * Prints all permutations of a string using backtracking
     * Time Complexity: O(n*n!) - n! permutations, each taking O(n) time
     * Space Complexity: O(n) - recursion stack depth is n
     */
    public void permutation(String str, String ans) {
        if (str.isEmpty()) {
            System.out.print(ans + ",");
            return;
        }
        for (int i = 0; i < str.length(); i++) {
            char charStr = str.charAt(i);
            String nstr = str.substring(0, i) + str.substring(i + 1);
            permutation(nstr, ans + charStr);
        }
    }

    /**
     * Finds the length of the longest substring without repeating characters
     * Time Complexity: O(n) - each character is visited at most twice
     * Space Complexity: O(min(n, m)) - where m is character set size
     */
    public void longestSubstring(String str) {
        int startCount = 0;
        int maxValue = 0;
        Set<Character> set = new HashSet<>();
        for (int i = 0; i < str.length(); i++) {
            while (set.contains(str.charAt(i))) {
                set.remove(str.charAt(startCount++));
            }
            set.add(str.charAt(i));
            maxValue = Math.max(maxValue, i - startCount + 1);
        }
        System.out.println(maxValue);
    }

    /**
     * Counts character occurrences in a string
     * Time Complexity: O(n) - single pass through the string
     * Space Complexity: O(k) - where k is number of distinct characters
     */
    public void charOccurance(String str) {
        Map<Character, Integer> count = new HashMap<>();
        for (char ch : str.toCharArray()) {
            count.put(ch, count.getOrDefault(ch, 0) + 1);
        }
        System.out.println(count);
    }

    /**
     * Counts minimum bulb switches needed to turn all bulbs on
     * Time Complexity: O(n) - single pass through the array
     * Space Complexity: O(1) - uses only constant space
     */
    public void bulbSwitch() {
        int[] arr = {1, 0, 0, 1};
        int switchbtn = 0;
        int currentState = 0;
        for (int bulb : arr) {
            if (bulb == currentState) {
                switchbtn++;
                currentState = 1 - bulb;
            }
        }
        System.out.println(switchbtn);
    }

    /**
     * Counts number of carries when adding two numbers digit by digit
     * Time Complexity: O(log10(max(num1, num2))) - processes each digit
     * Space Complexity: O(1) - uses only constant space
     */
    public void carriesNum() {
        int num1 = 451;
        int num2 = 349;
        int carries = 0;
        int totalcarries = 0;
        int sum;
        while (num1 > 0 || num2 > 0) {
            sum = num1 % 10 + num2 % 10 + carries;
            if (sum > 9) {
                carries = 1;
                totalcarries++;
            } else {
                carries = 0;
            }
            num1 = num1 / 10;
            num2 = num2 / 10;
        }
        System.out.println(totalcarries);
    }

    /**
     * Finds minimum difference between max and min in any subarray of given size
     * Time Complexity: O(n log n) - due to sorting, then O(n) for scanning
     * Space Complexity: O(1) - uses only constant space (assuming in-place sort)
     */
    public void choclet() {
        int[] chocoletArr = {7, 3, 2, 4, 9, 12, 56};
        Arrays.sort(chocoletArr);
        int student = 3;
        int minValue = Integer.MAX_VALUE;

        for (int i = 0; i < chocoletArr.length - 3; i++) {
            int diff = chocoletArr[i + student - 1] - chocoletArr[i];
            if (diff <= minValue) {
                minValue = diff;
            }
        }
        System.out.println(minValue);
    }

    /**
     * Encodes a number by squaring each digit
     * Time Complexity: O(d) - where d is number of digits
     * Space Complexity: O(d) - creates a string of length d
     */
    public void encode() {
        int num = 34;
        String result = "";
        while (num > 0) {
            int temp = num % 10;
            result = (temp * temp) + result;
            num = num / 10;
        }
        System.out.println(result);
    }

    /**
     * Finds equilibrium index where left sum equals right sum
     * Time Complexity: O(n) - two passes through the array
     * Space Complexity: O(1) - uses only constant space
     */
    public void equilibriumSum() {
        int[] arr = {3, 4, 3, 1, 6};
        int leftSum = 0;
        int rightSum = 0;
        int totalSum = Arrays.stream(arr).sum();
        for (int i = 0; i < arr.length; i++) {
            rightSum = totalSum - arr[i] - leftSum;
            if (leftSum == rightSum) {
                System.out.println(i);
            }
            leftSum = leftSum + arr[i];
        }
    }

    /**
     * Prints Floyd's triangle pattern
     * Time Complexity: O(n²) - nested loops
     * Space Complexity: O(1) - uses only constant space
     */
    public void floyd() {
        int count = 1;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < i + 1; j++) {
                System.out.print(count);
                count++;
            }
            System.out.println(" ");
        }
    }

    /**
     * Finds all pairs of numbers that sum to a target value
     * Time Complexity: O(n) - single pass through the array
     * Space Complexity: O(n) - uses a set to store visited elements
     */
    public void pairSum() {
        int[] arr = {5, 7, 3, 4, 6, 8, 2};
        int target = 9;
        List<String> sumResult = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        for (int n : arr) {
            int diff = target - n;
            if (set.contains(diff)) {
                sumResult.add("(" + diff + ", " + n + ")");
            } else {
                set.add(n);
            }
        }
        System.out.println(sumResult);
    }

    /**
     * Checks if parentheses in a string are balanced
     * Time Complexity: O(n) - single pass through the string
     * Space Complexity: O(n) - uses stack which can grow to size n
     */
    public boolean paranthesesBlance() {
        String str = "{([])}";
        Stack<Character> stack = new Stack<>();
        for (char ch : str.toCharArray()) {
            if (ch == '[' || ch == '{' || ch == '(') {
                stack.push(ch);
            } else if (ch == ']' || ch == '}' || ch == ')') {
                if (stack.isEmpty()) {
                    return false;
                }
                char last = stack.pop();
                if (!mismatch(last, ch)) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    /**
     * Helper function for paranthesesBlance()
     * Checks if opening and closing parentheses match
     */
    private boolean mismatch(char open, char close) {
        return (open == '(' && close == ')') || (open == '{' && close == '}') || (open == '[' && close == ']');
    }

    /**
     * Checks if a string is a palindrome
     * Time Complexity: O(n) - processes half the string
     * Space Complexity: O(1) - uses only constant space
     */
    public void strPaligdrome() {
        String str = "laal";
        int start = 0;
        int end = str.length() - 1;
        while (start < end) {
            if (str.charAt(start) != str.charAt(end)) {
                System.out.println(" not Parigdrome");
                return;
            } else {
                start++;
                end--;
            }
        }
        System.out.println(" Yes Paligdrom");
    }

    /**
     * Reverses a character array in place
     * Time Complexity: O(n) - processes half the array
     * Space Complexity: O(1) - reverses in place
     */
    public void reversString() {
        char[] str = "Rishi".toCharArray();
        int start = 0;
        int end = str.length - 1;
        while (start < end) {
            char temp = str[start];
            str[start] = str[end];
            str[end] = temp;
            start++;
            end--;
        }
        System.out.println(new String(str));
    }

    /**
     * Moves all zeros to the end while maintaining relative order of non-zero elements
     * Time Complexity: O(n) - two passes through the array
     * Space Complexity: O(1) - modifies array in place
     */
    public void siftNonzero() {
        int[] arr = {0, 1, 10, 0, 3, 0, 5, 8, 0, 6, 2};

        int count = 0;
        // First pass: move non-zero elements to the front
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[count++] = arr[i];
            }
        }
        // Second pass: fill remaining positions with zeros
        while (count < arr.length) {
            arr[count++] = 0;
        }
        System.out.println(Arrays.toString(arr));
    }

    /**
     * Alternative approach using sorting
     * Time Complexity: O(n log n) due to sorting
     * Space Complexity: O(n) for creating character arrays
     */
    public boolean isAnagramUsingSorting(String str1, String str2) {
        if (str1.length() != str2.length()) return false;

        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        return Arrays.equals(arr1, arr2);
    }

    /**
     * Alternative approach using Java's built-in functions
     * Time Complexity: O(n) - grouping is linear time
     * Space Complexity: O(n) - creates frequency maps
     */
    public boolean isAnagramUsingGroupBy(String str1, String str2) {
        if (str1.length() != str2.length()) return false;

        Map<Character, Long> char1 = str1.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()));

        Map<Character, Long> char2 = str2.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()));

        return char1.equals(char2);
    }

    public void chckOccur() {
        String str = "abscabddertgekasksfktk";
        Map<Character, Integer> map = new HashMap<>();
        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        map.entrySet().stream()
                .filter(entry -> entry.getValue() == 1)
                .forEach(entry -> System.out.println(entry.getKey()));

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            System.out.print("(" + entry.getKey() + " -> " + entry.getValue() + ") , ");
        }
    }

    public boolean isPrime(int num) {
        if (num < 2) return false;
        int i = 2;
        while (i * i <= num) {
            if (num % i == 0) return false;
            i++;
        }
        return true;
    }

    public void printPrime() {
        int start = 1;
        int end = 50;
        System.out.println("Prime numbers between " + start + " and " + end + ":");
        for (int num = start; num <= end; num++) {
            if (isPrime(num)) {
                System.out.print(num + " ");
            }
        }
        System.out.println();
    }

    public void sequenceValueCount() {
        int[] arr = {1, 0, 1, 0, 1, 0, 1, 0, 0, 0, 0, 0, 1, 0, 1};

        int count = 0;
        int maxzero = 0;

        for (int i : arr) {
            if (i == 0) {
                count++;
                maxzero = Math.max(maxzero, count);
            } else {
                count = 0;
            }
        }
        System.out.println(maxzero);
    }

    public void sorted012() {
        int[] arr = {2, 0, 2, 1, 1, 0};
        int low = 0, mid = 0, high = arr.length - 1;

        while (mid <= high) {
            switch (arr[mid]) {
                case 0:
                    swap(arr, low, mid);
                    low++;
                    mid++;
                    break;
                case 1:
                    mid++;
                    break;
                case 2:
                    swap(arr, mid, high);
                    high--;
                    break;
            }
        }
        System.out.println(Arrays.toString(arr));
    }

    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // filter use older than 25, sorted alphabetically
    static class UserModel {
        String name;
        int age;

        public UserModel(String name, int age) {
            this.name = name;
            this.age = age;
        }

        @Override
        public String toString() {
            return "UserModel{name='" + name + "', age=" + age + "}";
        }
    }

    public void userSorted() {
        List<UserModel> userList = Arrays.asList(
                new UserModel("Rishi", 18),
                new UserModel("Porwal", 28),
                new UserModel("Gopal", 22),
                new UserModel("Abishek", 35),
                new UserModel("Shubham", 29)
        );

        List<UserModel> results = userList.stream()
                .filter(user -> user.age > 25)
                .sorted(Comparator.comparing(user -> user.name))
                .collect(Collectors.toList());

        System.out.println(results);
    }

    public static void main(String[] args) {
        Revise revise = new Revise();
        revise.userSorted();
        // revise.printPrime();
        // revise.sequenceValueCount();
        // revise.chckOccur();
        // System.out.println(revise.isAnagramUsingGroupBy("listen", "silent"));
        // revise.fibabbonacciSeriest();
        // revise.siftNonzero();
        // revise.reversString();
        // if(revise.paranthesesBlance()) System.out.println("Yes") else System.out.println("No");
        // revise.strPaligdrome();
        // revise.pairSum();
        // revise.floyd();
        // revise.equilibriumSum();
        // revise.encode();
        // revise.choclet();
        // revise.carriesNum();
        // revise.bulbSwitch();
        // revise.charOccurance("abcddabcdbdwer");
        // revise.longestSubstring("abccd");
        // revise.permutation("abcd", "");
        // revise.zeroOneSort();
        // revise.sumArray();
        // revise.rearrange();
        // revise.secondMax();
        // revise.sequenceNum();
    }
}