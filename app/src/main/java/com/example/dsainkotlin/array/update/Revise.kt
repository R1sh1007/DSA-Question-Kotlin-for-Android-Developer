package com.example.dsainkotlin.array.update

import java.util.PriorityQueue
import java.util.Stack

/**
 * Created by Rishi Porwal
 * Collection of various algorithms and their implementations
 */
class Revise {
    val arr = arrayOf(2, 1, 15, 3, 4, 5, 21)

    /**
     * Calculates the sum of all elements in the array
     * Time Complexity: O(n) - iterates through all elements once
     * Space Complexity: O(1) - uses only a single variable
     */
    fun sumArray() {
        //arr.sum()
        var sum = 0
        for (a in arr) {
            sum += a
        }
        println("Sum Of array======> ${sum}")
    }

    /**
     * Prints the Fibonacci series up to 10 terms
     * Time Complexity: O(n) - iterates n times (10 in this case)
     * Space Complexity: O(1) - uses only constant space
     */
    fun fibabbonacciSeriest() {
        var n1 = 0
        var n2 = 1
        println(n1)
        for (i in 1..10) {
            val n3 = n1 + n2
            println(n3)
            n1 = n2
            n2 = n3
        }
    }

    /**
     * Rearranges array by sorting then reversing the second half
     * Time Complexity: O(n²) - uses bubble sort which is O(n²)
     * Space Complexity: O(1) - sorts in place with constant extra space
     */
    fun rearrange() {
        // Bubble sort implementation
        for (i in arr.indices) {
            for (j in 0 until arr.size - i - 1) {
                if (arr[j] > arr[j + 1]) {
                    val temp = arr[j + 1]
                    arr[j + 1] = arr[j]
                    arr[j] = temp
                }
            }
        }

        var start = arr.size / 2
        var end = arr.size - 1

        // Reverse the second half
        while (start < end) {
            val temp = arr[end]
            arr[end] = arr[start]
            arr[start] = temp
            start++
            end--
        }
        println(arr.joinToString())
    }

    /**
     * Finds the maximum number in the array
     * Time Complexity: O(n) - single pass through the array
     * Space Complexity: O(1) - uses only constant space
     */
    fun maxNum() {
        var Lmaix = arr[0]
        for (num in arr) {
            if (Lmaix < num) {
                Lmaix = num
            }
        }
        println("max num is ${Lmaix}")
    }

    /**
     * Finds the second maximum number in the array
     * Time Complexity: O(n) - single pass through the array
     * Space Complexity: O(1) - uses only constant space
     */
    fun secondMax() {
        var smax = Int.MIN_VALUE
        var max = Int.MIN_VALUE
        for (num in arr) {
            if (max < num) {
                smax = max
                max = num
            } else if (smax < num && max != num)
                smax = num
        }
        println("max num is ${smax}")
    }

    /**
     * Prints a special number sequence up to 500
     * Time Complexity: O(√n) - grows with square root of n
     * Space Complexity: O(1) - uses only constant space
     */
    fun sequenceNum() {
        var number = 1
        var increment = 2
        while (number <= 500) {
            println(number)
            number = number + increment
            increment += 2
        }
    }

    /**
     * Sorts binary array (0s and 1s) using two-pointer technique
     * Time Complexity: O(n) - single pass through the array
     * Space Complexity: O(1) - sorts in place with constant extra space
     */
    fun zeroOneSort() {
        val arr = arrayOf(1, 0, 0, 1, 0, 1, 0, 1, 1, 0)
        var start = 0
        var end = arr.size - 1
        while (start < end) {
            when {
                arr[start] == 1 && arr[end] == 0 -> {
                    var temp = arr[start]
                    arr[start] = arr[end]
                    arr[end] = temp
                    start++
                    end--
                }
                arr[start] == 0 -> start++
                arr[end] == 1 -> end--
            }
        }
        println(arr.joinToString())
    }

    /**
     * Prints all permutations of a string using backtracking
     * Time Complexity: O(n*n!) - n! permutations, each taking O(n) time
     * Space Complexity: O(n) - recursion stack depth is n
     */
    fun permutation(str: String, ans: String) {
        if (str.isEmpty()) {
            print(ans + ",")
            return
        }
        for (i in str.indices) {
            var charStr = str[i]
            var nstr = str.substring(0, i) + str.substring(i + 1)
            permutation(nstr, ans + charStr)
        }
    }

    /**
     * Finds the length of the longest substring without repeating characters
     * Time Complexity: O(n) - each character is visited at most twice
     * Space Complexity: O(min(n, m)) - where m is character set size
     */
    fun longestSubstring(str: String) {
        var startCount = 0
        var maxValue = 0
        var set = mutableSetOf<Char>()
        for (i in str.indices) {
            while (set.contains(str[i])) {
                set.remove(str[startCount++])
            }
            set.add(str[i])
            maxValue = maxOf(maxValue, i - startCount + 1)
        }
        println(maxValue)
    }

    /**
     * Counts character occurrences in a string
     * Time Complexity: O(n) - single pass through the string
     * Space Complexity: O(k) - where k is number of distinct characters
     */
    fun charOccurance(str: String) {
        var count = mutableMapOf<Char, Int>()
        for (ch in str) {
            count[ch] = count.getOrDefault(ch, 0) + 1
        }
           println(count)
    }

    /**
     * Counts minimum bulb switches needed to turn all bulbs on
     * Time Complexity: O(n) - single pass through the array
     * Space Complexity: O(1) - uses only constant space
     */
    fun bulbSwitch() {
        var arr = arrayOf(1, 0, 0, 1)
        var switchbtn = 0
        var currentState = 0
        for (bulb in arr) {
            if (bulb == currentState) {
                switchbtn++
                currentState = 1 - bulb
            }
        }
        println(switchbtn)
    }

    /**
     * Counts number of carries when adding two numbers digit by digit
     * Time Complexity: O(log10(max(num1, num2))) - processes each digit
     * Space Complexity: O(1) - uses only constant space
     */
    fun carriesNum() {
        var num1 = 451
        var num2 = 349
        var carries = 0
        var totalcarries = 0
        var sum: Int
        while (num1 > 0 || num2 > 0) {
            sum = num1 % 10 + num2 % 10 + carries
            if (sum > 9) {
                carries = 1
                totalcarries++
            } else {
                carries = 0
            }
            num1 = num1 / 10
            num2 = num2 / 10
        }
        println(totalcarries)
    }

    /**
     * Finds minimum difference between max and min in any subarray of given size
     * Time Complexity: O(n log n) - due to sorting, then O(n) for scanning
     * Space Complexity: O(1) - uses only constant space (assuming in-place sort)
     */
    fun choclet() {
        var chocoletArr = arrayOf(7, 3, 2, 4, 9, 12, 56).apply { sort() }
        var student = 3
        var minValue = Int.MAX_VALUE

        for (i in 0 until chocoletArr.size - 3) {
            var diff = chocoletArr[i + student - 1] - chocoletArr[i]
            if (diff <= minValue) {
                minValue = diff
            }
        }
        println(minValue)
    }

    /**
     * Encodes a number by squaring each digit
     * Time Complexity: O(d) - where d is number of digits
     * Space Complexity: O(d) - creates a string of length d
     */
    fun encode() {
        var num = 34
        var result = ""
        while (num > 0) {
            var temp = num % 10
            result = "${temp * temp}" + result
            num = num / 10
        }
        println(result)
    }

    /**
     * Finds equilibrium index where left sum equals right sum
     * Time Complexity: O(n) - two passes through the array
     * Space Complexity: O(1) - uses only constant space
     */
    fun equilibriumSum() {
        var arr = arrayOf(3, 4, 3, 1, 6)
        var leftSum = 0
        var rightSum = 0
        var totalSum = arr.sum()
        for (i in arr.indices) {
            rightSum = totalSum - arr[i] - leftSum
            if (leftSum == rightSum) {
                println(i)
            }
            leftSum = leftSum + arr[i]
        }
    }

    /**
     * Prints Floyd's triangle pattern
     * Time Complexity: O(n²) - nested loops
     * Space Complexity: O(1) - uses only constant space
     */
    fun floyd() {
        var count = 1
        for (i in 0 until 5) {
            for (j in 0 until i + 1) {
                print(count)
                count++
            }
            println(" ")
        }
    }

    /**
     * Finds all pairs of numbers that sum to a target value
     * Time Complexity: O(n) - single pass through the array
     * Space Complexity: O(n) - uses a set to store visited elements
     */
    fun pairSum() {
        val arr = intArrayOf(5, 7, 3, 4, 6, 8, 2)
        var target = 9
        var sumResult = mutableListOf<Pair<Int, Int>>()
        var map = mutableSetOf<Int>()
        for (n in arr) {
            var diff = target - n
            if (diff in map) {
                sumResult.add(Pair(diff, n))
            } else {
                map.add(n)
            }
        }
        println(sumResult.joinToString())
    }

    /**
     * Checks if parentheses in a string are balanced
     * Time Complexity: O(n) - single pass through the string
     * Space Complexity: O(n) - uses stack which can grow to size n
     */
    fun paranthesesBlance(): Boolean {
        var str = "{([])}"
        var stack = Stack<Char>()
        for (ch in str) {
            when (ch) {
                '[', '{', '(' -> stack.push(ch)
                ']', '}', ')' -> {
                    if (stack.isEmpty()) {
                        return false
                    }
                    var last = stack.pop()
                    if (!mismatch(last, ch)) {
                        return false
                    }
                }
            }
        }
        return stack.isEmpty()
    }

    /**
     * Helper function for paranthesesBlance()
     * Checks if opening and closing parentheses match
     */
    private fun mismatch(open: Char, close: Char): Boolean {
        return (open == '(' && close == ')') || (open == '{' && close == '}') || (open == '[' && close == ']')
    }

    /**
     * Checks if a string is a palindrome
     * Time Complexity: O(n) - processes half the string
     * Space Complexity: O(1) - uses only constant space
     */
    fun strPaligdrome() {
        var str = "laal"
        var start = 0
        var end = str.length - 1
        while (start < end) {
            if (str[start] != str[end]) {
                println(" not Parigdrome")
                return
            } else {
                start++
                end--
            }
        }
        println(" Yes Paligdrom")
    }

    /**
     * Reverses a character array in place
     * Time Complexity: O(n) - processes half the array
     * Space Complexity: O(1) - reverses in place
     */
    fun reversString() {
        var str = "Rishi".toCharArray()
        var start = 0
        var end = str.size - 1
        while (start < end) {
            var temp = str[start]
            str[start] = str[end]
            str[end] = temp
            start++
            end--
        }
        println(str)
    }

    /**
     * Moves all zeros to the end while maintaining relative order of non-zero elements
     * Time Complexity: O(n) - two passes through the array
     * Space Complexity: O(1) - modifies array in place
     */
    fun siftNonzero() {
        var arr = arrayOf(0, 1, 10, 0, 3, 0, 5, 8, 0, 6, 2)

        var count = 0
        // First pass: move non-zero elements to the front
        for (n in 0 until arr.size - 1) {
            if (arr[n] != 0) {
                arr[count++] = arr[n]
            }
        }
        // Second pass: fill remaining positions with zeros
        while (count < arr.size) {
            arr[count++] = 0
        }
        println(arr.joinToString(","))
    }


    /**
     * Alternative approach using sorting
     *
     * Time Complexity: O(n log n) due to sorting
     * Space Complexity: O(n) for creating character arrays
     */
    fun isAnagramUsingSorting(str1: String, str2: String): Boolean {
        if (str1.length != str2.length) return false

        val arr1 = str1.toCharArray()
        val arr2 = str2.toCharArray()
        arr1.sort()
        arr2.sort()
        return arr1.contentEquals(arr2)
    }

    /**
     * Alternative approach using Kotlin's built-in functions
     * Time Complexity: O(n) - groupBy is linear time
     * Space Complexity: O(n) - creates frequency maps
     */
    fun isAnagramUsingGroupBy(str1: String, str2: String): Boolean {
         if (str1.length != str2.length) return false

          var char1=str1.groupBy { it }
          var char2=str2.groupBy { it }
          return char1 == char2
    }


    fun chckOccur(){
        var str="abscabddertgekasksfktk"
        var map =mutableMapOf<Char, Int>()
        str.groupBy { it->
        map[it]= map.getOrDefault(it,0)+1
       //  print(it)
        }
      //  map.filter { it -> it.value ==1 }.forEach { println(it) }
        map.forEach { (ch, i) -> print("(${ch} -> ${i}) , ") }
       // println(map)
    }


    fun isPrime(num: Int): Boolean {
        if (num < 2) return false
        var i = 2
//        var s=Math.sqrt(num.toDouble()).toInt()
//        for (j in 2 ..s ){
//            if (num % i == 0) return false
//        }
        while (i * i <= num) {   // no Math.sqrt used
            if (num % i == 0) return false
            i++
        }
        return true
    }

    fun printPrime() {
        val start = 1
        val end = 50
        println("Prime numbers between $start and $end:")
        for (num in start..end) {
            if (isPrime(num)) {
                print("$num ")
            }
        }
    }

    fun sequenceValueCount() {
        var arr =arrayOf(1,0,1,0,1,0,1,0,0,0,0,0,1,0,1)
        var count=0
        var maxzero=0
        for(i in arr){
            if(i == 0){
                count++
                maxzero=maxOf(maxzero,count)
            }else{
                count=0
            }
        }
        println(maxzero)
    }

//    You are given an array nums containing only 0, 1, and 2.
//    Sort the array in ascending order without using any built-in sort function.
//
//    For example:
//
//    Input: [2, 0, 2, 1, 1, 0]
//    Output: [0, 0, 1, 1, 2, 2]

    fun Sorted012(){
        var arr=intArrayOf(2, 0, 2, 1, 1, 0)
        var l=0
        var h=arr.size-1
        var mid=0

        while (mid<=h){
            when (arr[mid]){
                0 -> {
                    arr[l] =arr[mid].also { arr[mid] = arr[l] }
                    l++
                    mid++
                }
                1 -> {
                    mid++
                }
                2->{
                    arr[mid] =arr[h].also { arr[h]= arr[mid] }
                    h--
                }
            }
        }
        println(arr.joinToString())
    }

    // filter usee older than 25 , sorted by alphbatically
    data class UserModel(var name:String,var age:Int)

    fun  userSorted(){
        var userList =mutableListOf(UserModel("Rishi",18),UserModel("Porwal",28),UserModel("Gopal",22),UserModel("Abishek",35),UserModel("Shubham",29))
        var results= userList.filter{it -> it.age >25}.sortedBy{it.name}
            println(results)
    }

    fun checkVowel(){
        var str="Rishi"
        var vowel="aeiouAEIOU"

        for(ch in str){
            if(ch.isLetter()){
                if(ch in vowel){
                    println("vowel---->"+ch)
                }else{
                    println("novowel---->"+ch)
                }
            }
        }
    }


    //    Input: "aaabbc"
//    Output: "a3b2c1"

    fun strCompression(){
        var str="aaabbc"
        var strbuilder= StringBuilder()

        str.groupingBy { it }.eachCount().forEach { k,v->
           (strbuilder.append(k).append(v))
        }
        print(strbuilder.toString())
    }

     //    Input: "aaabbc"
    //    Output: "a3b2c1"
    fun strCompression1(){
        var str="a3b2c1"
         var sappend= StringBuilder()

         for(i in 0 until str.length-1){
             if((str[i+1]).isDigit()){
                 var value=(str[i+1]).digitToInt()
                 repeat(value){
                  sappend.append(str[i])
                 }
             }
         }
         println(sappend.toString())
    }


}

fun main() {
    val revise = Revise()
    revise.strCompression1()
   // revise.strCompression()
    //revise.Sorted012()
    //revise.checkVowel()
    //revise.userSorted()
    //revise.printPrime()
    //revise.sequenceValueCount()
    //revise.chckOccur()
  // println( revise.isAnagramUsingGroupBy("listen", "silent"))
   // revise.fibabbonacciSeriest()
    // revise.siftNonzero()
    // revise.reversString()
    // if(revise.paranthesesBlance()) println("Yes") else println("No")
    // revise.strPaligdrome()
    // revise.pairSum()
    // revise.floyd()
    // revise.equilibriumSum()
    // revise.encode()
    // revise.choclet()
    // revise.carriesNum()
    // revise.bulbSwitch()
    // revise.charOccurance("abcddabcdbdwer")
    // revise.longestSubstring("abccd")
    // revise.permutation("abcd","")
    // revise.zeroOneSort()
    // revise.sumArray()
    // revise.rearrange()
    // revise.secondMax()
    // revise.sequenceNum()
}