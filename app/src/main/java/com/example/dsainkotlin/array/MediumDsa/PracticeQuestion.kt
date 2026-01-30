package com.example.dsainkotlin.array.MediumDsa
import java.util.PriorityQueue
import java.util.Stack

/**
 * Created by Rishi Porwal
 */



class PracticeQuestion {

//    Write a program in Kotlin to find the k-th smallest element in an array using a PriorityQueue.
//    Input: [7, 10, 4, 3, 20, 15], k = 3
//    Output: 7

    fun ksmallest(){
        var arr = arrayOf(7, 10, 4, 3, 20, 15)
        var kvalue=3
        var maxHeap= PriorityQueue<Int>(compareByDescending { it })

        for(n in arr){
            maxHeap.add(n)
            if(maxHeap.size > kvalue){
                maxHeap.poll()
            }
        }

       println(maxHeap.peek())
    }


//    Write a program in Kotlin to find the k-th largest element in an array using a PriorityQueue.
//    Input: [7, 10, 4, 3, 20, 15], k = 3
//    Output: 10

    fun klargest(){
        var arr = arrayOf(7, 10, 4, 3, 20, 15)
        var kvalue=3
        var maxHeap= PriorityQueue<Int>() // PriorityQueue by default is min

        for(n in arr){
            maxHeap.add(n)
            if(maxHeap.size > kvalue){
                maxHeap.poll()
            }
        }

        println(maxHeap.peek())
    }

//    Write a Kotlin program to calculate the product of array except self without using division.
//    Input: [1, 2, 3, 4]
//    Output: [24, 12, 8, 6]

    fun productExceptSelf(){
        var arr=arrayOf(1, 2, 3, 4)
        var n =arr.size
        var leftArray=MutableList(n){1}
        var rightArray=MutableList(n){1}
        var result=MutableList(n){1}

        for(i in 1 until arr.size){
                leftArray[i]=leftArray[i-1]*arr[i-1]
        }
        for(i in arr.size-2 downTo 0){
            rightArray[i]=rightArray[i+1]*arr[i+1]
        }

        for(i in arr.indices){
            result[i] = leftArray[i] * rightArray[i]
        }
        println(leftArray.joinToString())
        println(rightArray.joinToString())
        println(result.joinToString())
    }


// O(n) complexity solution
//    fun productExceptSelf() {
//        val arr = arrayOf(1, 2, 3, 4)
//        val n = arr.size
//        val result = MutableList(n) { 1 }

//        var prefix = 1
//        for (i in 0 until n) {
//            result[i] = prefix
//            prefix *= arr[i]
//        }


//        var suffix = 1
//        for (i in n - 1 downTo 0) {
//            result[i] *= suffix
//            suffix *= arr[i]
//        }
//
//        println(result.joinToString())
//    }








//    Write a Kotlin program to find the maximum ascending subarray sum.
//    Definition:
//    An ascending subarray means every next element is strictly greater than the previous element.
//    You need to calculate the sum of all ascending subarrays and return the maximum sum.
//    Input:
//    [10, 20, 30, 5, 10, 50]
//    Process (explanation for student):
//    Ascending subarrays are:
//    [10, 20, 30] → sum = 60
//    [5, 10, 50] → sum = 65
//    Maximum sum = 65
//    Output:
//    65

    fun maxSubArraySum(){
        var arr=arrayOf(10, 20, 30, 5, 10, 50)
        var maxSum=0
        for(i in 1 until arr.size){
            if(arr[i] > arr[i-1]){
                maxSum=maxSum+arr[i]
            }else{
                maxSum=arr[i]
            }
        }
        println(maxSum)
    }





//    1. Wave Array
//    Q: Rearrange the array into a wave form such that arr[0] >= arr[1] <= arr[2] >= arr[3] ....
//    Input: [3, 6, 5, 10, 7, 20]
//    Output: [6, 3, 10, 5, 20, 7]

    fun waveArray(){
        var arr=mutableListOf(3, 6, 5, 10, 7, 20)
        for(i in 0 until arr.size){
            if(i%2==0){
                if(i>0 && arr[i]<arr[i-1]){
                    swap(arr,i-1,i)
                }
                if(i < arr.size-1 && arr[i] <arr[i+1]){
                    swap(arr,i+1,i)
                }
            }
        }
        println(arr.joinToString())
    }

    fun swap(arr : MutableList<Int>,i: Int,j: Int){
        var temp = arr[i]
        arr[i] = arr[j]
        arr[j] =temp
    }
    // arr[i] = arr[i - 1].also { arr[i - 1] = arr[i] }





//    2. K Anagram
//    Q: Given two strings and an integer k, check if they are k-anagrams.
//    Input: str1 = "fodr", str2 = "gork", k = 2
//    Output: true

    fun Kanagram(): Boolean{
        var str1="fodr"
        var str2="gork"
        var kValue=2

        if(str1.length != str2.length){
            return false
        }

        val freq1 = str1.groupingBy { it }.eachCount().toMutableMap()
        val freq2 = str2.groupingBy { it }.eachCount()

        var diff = 0
        for ((ch, count1) in freq1) {
            val count2 = freq2[ch] ?: 0
            if (count1 > count2) {
                diff += count1 - count2
            }
        }
        return diff <= kValue
    }








//    3. Lemon Water Selling (Lemonade Change Problem)
//    Q: Each customer buys lemonade for $5. Bills can be 5, 10, or 20. Check if you can provide change to each customer.
//    Input: [5, 5, 5, 10, 20]
//    Output: true
//    Input: [5, 5, 10, 10, 20]
//    Output: false

    fun lemonWaterSelling(): Boolean{
           var arr=arrayOf(5, 5, 5, 10, 20)
          //var arr=arrayOf(5, 5, 10, 10, 20)

        var five=0
        var ten=0

        for(rupe in arr){

            if(rupe == 5){
                five++
            }else if (rupe == 10){
                if(five >0){
                    five--
                    ten++
                }else{
                    return false
                }

            }else{
                if(five>0 && ten >0){
                    five--
                    ten--
                }else if(five >= 3){
                    five=five-3
                }else{
                   return false
                }
            }
        }
      return true
    }





//    4. String Compression
//    Q: Compress a string using counts of repeated characters.
//    Input: "aaabbc"
//    Output: "a3b2c1"
//    Input: "abc"
//    Output: "abc" (because compressed is not smaller)


    fun stringCompression(){
        var str="aaabbc"
       // var str="abc"
        var stringResult = StringBuilder()

        var charmap =str.groupingBy { it }.eachCount() //.forEach { (ch,vl) -> println(ch +"--->"+vl) }
        for((ch,cout) in charmap){
            stringResult.append(ch).append(cout)
        }
        if (str.length >= stringResult.length){
            println(stringResult.toString())
        }else{
            println(str)
        }
    }

//    5. 132 Pattern
//    Q: Given an array, check if there exists ai, aj, ak such that i < j < k and ai < ak < aj.
//    Input: [3, 1, 4, 2]
//    Output: true (1 < 2 < 4 → forms 132)

    fun patter132(): Boolean{
        var arr=arrayOf(3, 1, 4, 2)
        for(i in 0 until arr.size-2){
            for(j in i+1 until arr.size-1){
                for (k in j+1 until arr.size){
                    if(arr[i] < arr[k] && arr[k] <arr[j]){
                        return true
                    }

                }
            }
        }
        return false
    }

    // O(n) approch
    fun find132patternOptimal(nums: IntArray): Boolean {
        var third = Int.MIN_VALUE
        val stack = Stack<Int>()

        // Right se left traverse karo
        for (i in nums.size - 1 downTo 0) {
            // Agar current element third se chhota hai, toh pattern mil gaya
            if (nums[i] < third) return true

            // Jab tak stack khali nahi hai aur current element stack ke top se bada hai
            while (stack.isNotEmpty() && nums[i] > stack.peek()) {
                third = stack.pop() // Pop karo aur third ko update karo
            }

            stack.push(nums[i]) // Current element ko stack mein daalo
        }

        return false
    }

//    6. Moore’s Voting Algorithm (Majority Element)
//    Q: Find the majority element in an array (element appearing more than n/2 times).
//    Input: [3, 3, 4, 2, 3, 3, 5]
//    Output: 3

    fun majorityElement():Int{
        var arr =arrayOf(2, 2, 1, 1, 1, 2, 2)     //(1, 2, 3)//(1, 2, 3, 2, 2, 1, 2)   //(3, 3, 4, 2, 3, 3, 5)
        var map =mutableMapOf<Int,Int>()
        var appearlimit=arr.size/2
        for(num in arr){
            map[num]=map.getOrDefault(num,0)+1
            if(map[num]!! > appearlimit){
                return num
            }
        }
        return -1
    }



//    7. Remove All Occurrences of a Number

    fun removeAllOccurence(){
        //var arr=intArrayOf(1,2,3,2,4,1,6,2,7,3,5,1,0,10,1,3,8,9).toSet()
        //println(arr.joinToString())

//        var arr=intArrayOf(1,2,3,2,4,1,6,2,7,3,5,1,0,10,1,3,8,9)
//
//        var set =mutableSetOf<Int>()
//        for (i in arr){
//           set.add(i)
//        }
//        println(set.joinToString())

    }



//    Q: Remove all occurrences of val from an array in-place. Return the number of remaining elements.
//    Input: nums = [3, 2, 2, 3], val = 3
//    Output: 2 (Remaining array = [2, 2])

    fun removeGivenValue(){
        var arr=arrayOf(3, 2, 2, 3)
        var i=0
        var j=0
        var value=3

        while( j<arr.size){
            if(arr[j] != value){
                arr[i] =arr[j]
                i++
            }
            j++
        }
        println(arr.copyOfRange(0,i).joinToString())
    }

//    8. Maximum Ascending Subarray Sum
//    Q: Find the maximum sum of an ascending subarray.
//    Input: [10, 20, 30, 5, 10, 50]
//    Output: 65 (5+10+50)

    fun maimumAssendingArray(){
        var arr =arrayOf(10, 20, 30, 5, 10, 50)
      //  var maxsum=arr[0]
        var currentsum=arr[0]

        for (i in 1 until arr.size){
            if(arr[i] > arr[i-1]){
                currentsum=currentsum+arr[i]
            }else{
                currentsum=arr[i]
            }
            //maxsum=maxOf(maxsum,currentsum)
        }
        println(currentsum)
    }

//    9. Find Pivot Index
    //You are given an array of integers. The pivot index is the index where the sum of all numbers strictly to the left of the index is equal to the sum of all numbers strictly to the right of the index.
    //Return the leftmost pivot index. If no index exists, return -1.
   // Input: [1, 7, 3, 6, 5, 6]
    //Output: 3

    // Other way Asking this Question  - same solution
    //    Q: Find the index where the sum of numbers on the left is equal to the sum on the right.
//    Input: [1, 7, 3, 6, 5, 6]
//    Output: 3

    fun findPivot():Int{
        var arr=arrayOf(1, 7, 3, 6, 5, 6)
        var leftSum=0
        var rightSum=0
        var totalSum=arr.sum()
        for (i in arr.indices){
            rightSum =totalSum-leftSum-arr[i]
            if(leftSum == rightSum){
                return i
            }
            leftSum=leftSum+arr[i]
        }
        return -1
    }



//    10. Count Distinct Elements in Every Window of Size k
//    Q: Given an array and integer k, count distinct elements in each window of size k.
//    Input: arr = [1, 2, 1, 3, 4, 2, 3], k = 4
//    Output: [3, 4, 4, 3]

    fun disticktElement(){
        var arr=arrayOf(1, 2, 1, 3, 4, 2, 3)
        var result=mutableListOf<Int>()
        var k=4

        for(i in 0 until arr.size-k+1){
            var distictValue=mutableSetOf<Int>()
            for (j in i until i+k){
                distictValue.add(arr[j])
            }
            result.add(distictValue.size)
        }
        println(result.joinToString())

    }

//    11. Minimum Steps to Reach a Number
//    Q: Start from 0, take steps of +1, +2, +3, … until you reach n. Find min steps.
//    Input: n = 5
//    Output: 5

    //other way asking
    //You start at position 0 on an infinite number line. On each step, you can move exactly +k units, where k is the step number (first step: +1, second step: +2, third step: +3, and so on). Find the minimum number of steps required to reach exactly a target position n

    //Find the smallest number k such that the sum of the first k natural numbers (1+2+3+...+k) is at least n, and the difference between the sum and n is even

//    Explanation:
//    Step 1: 0 + 1 = 1
//    Step 2: 1 + 2 = 3
//    Step 3: 3 + 3 = 6 (overshoot by 1)
//    Step 4: 6 + 4 = 10 (overshoot by 5)
//    Step 5: 10 + 5 = 15 (overshoot by 10, which is even)
//    We can flip some steps to get exactly 5.

    fun minStep(){
        var target=5
        var sum=0
        var step =0

        while(sum < target || (sum-target) % 2 !=0){
            step++
            sum=sum+step

        }
        println(step)
    }

//    12. Merge Intervals
//    Q: Merge overlapping intervals.
//    Input: [[1,3],[2,6],[8,10],[15,18]]
//    Output: [[1,6],[8,10],[15,18]]

    fun margeInterVal(){
        var arr =arrayOf(
            intArrayOf(1, 3),
            intArrayOf(2, 6),
            intArrayOf(15, 18),
            intArrayOf(8, 10)
        )
        val merged = mutableListOf<IntArray>()

        println("Before Sort "+arr.joinToString{it.contentToString()})

        arr.sortBy { it[0] }
        var current =arr[0]
        for (i in 1 until arr.size){
            var next =arr[i]
            if(current[1] >= next[0]){
                current[1]= maxOf(current[1],next[1])
            }else{
                current =next
            }
            merged.add(current)
        }
        println("After Sort "+arr.joinToString{it.contentToString()})
        println("After Merge---> "+merged.joinToString{it.contentToString()})
    }



//    13. Maximum Subarray (Kadane’s Algorithm)
//    Q: Find the maximum sum of a contiguous subarray.
//    Input: [-2,1,-3,4,-1,2,1,-5,4]
//    Output: 6 ([4,-1,2,1])

    fun maximunSubarray(){
        var arr=arrayOf(-2,1,-3,4,-1,2,1,-5,4)
        var maxsum=arr[0]
        var currentSum=arr[0]
        for(i in 1 until arr.size){
                currentSum =maxOf(arr[i],currentSum+arr[i])
                maxsum=maxOf(maxsum,currentSum)
        }
        println("Max Sum is -->${maxsum}")
    }

//    14. Trapping Rain Water
//    Q: Given an elevation map, find how much rainwater can be trapped.
//    Input: [0,1,0,2,1,0,1,3,2,1,2,1]
//    Output: 6

    fun rainWater(){

    }

//    15. Subarray with Given Sum
//    Q: Find a subarray with a given sum.
//    Input: arr = [1, 4, 20, 3, 10, 5], sum = 33
//    Output: [20, 3, 10]

    fun subArraySum(){
        var arr=arrayOf(1, 4, 20, 3, 10, 5)
        var target=33
        var left=0
        var currentSum=0
        for(i in 0 until arr.size){
            currentSum =currentSum+arr[i]
            while (currentSum > target && left <= i){
                currentSum =currentSum-arr[left]
                left++
            }
            if(currentSum == target){
                println(arr.copyOfRange(left,i+1).joinToString())
            }
        }
    }


//    16. Median of Two Sorted Arrays
//    Q: Find the median of two sorted arrays.
//    Input: nums1 = [1, 3], nums2 = [2]
//    Output: 2.0

    fun mergeAndMedian(){
        var arr1= intArrayOf(1,2)
        var arr2= intArrayOf(4,3)

        var mergeArray=IntArray(arr1.size + arr2.size)
        var i=0
        var j=0
        var k=0

        while (i< arr1.size && j < arr2.size){
            if(arr1[i] <arr2[j]){
                mergeArray[k++]=arr1[i++]
            }else{
                mergeArray[k++]=arr2[j++]
            }
        }

        while (i < arr1.size){
            mergeArray[k++]=arr1[i++]
        }
        while (j < arr2.size){
            mergeArray[k++]=arr2[j++]
        }

        var mergeArraySize= mergeArray.size

        if (mergeArraySize % 2 ==1){
            println("Array size is Odd Then Median is middle element ${mergeArray[mergeArraySize/2].toDouble()}")
        }else{
            var evenMedian = (mergeArray[mergeArraySize / 2 - 1] + mergeArray[mergeArraySize / 2]) / 2.0
            println("Array size is Even Then Median is middle element and first front from midian  ${evenMedian}")
        }
    }





//    17. Missing Number in Array (1 to N)
//    Q: Given an array of size n-1 with distinct numbers from 1 to n, find the missing number.
//    Input: [1, 2, 4, 5, 6]
//    Output: 3

    fun findmissingNum(){
        var arr=arrayOf(1, 2, 4, 5, 6)
        var n=arr.size+1
        var totalsum=(n*(n+1))/2
        var arrsum=arr.sum()
        println(totalsum-arrsum)
    }

    //other way
    fun findMissingNumberSorting(arr: IntArray): Int {
        arr.sort()
        for (i in arr.indices) {
            if (arr[i] != i + 1) {
                return i + 1
            }
        }
        return arr.size + 1  // Agar last number missing hai
    }

//    18. Partition Labels
//    Q: Partition a string into as many parts as possible so that each letter appears in at most one part.
//    Input: "ababcbacadefegdehijhklij"
//    Output: [9, 7, 8]

    fun partitionLabels(){
          var str="ababcbacadefegdehijhklij"

        val lastIndex=mutableMapOf<Char,Int>()
        str.forEachIndexed { index, ch ->
            lastIndex[ch] =index
        }
        println(lastIndex)

        var result =mutableListOf<Int>()
        var end=0
        var start=0

        for (index in str.indices){
            end = maxOf(end ,lastIndex[str[index]]!!)

            if(index == end){
                result.add(index-start+1)
                start = index+1
            }
        }
        println(result)

    }


}
fun main(){
    var obj=PracticeQuestion()
   // obj.margeInterVal()
//obj.maximunSubarray()
   // obj.mergeAndMedian()
   // obj.partitionLabels()
    //obj.ksmallest()
    //obj.klargest()
    //obj.productExceptSelf()
    //obj.maxSubArraySum()
    obj.waveArray()
    //obj.Kanagram()
    // println(obj.lemonWaterSelling())
    //obj.stringCompression()
    //println(obj.patter132())
    //println(obj.majorityElement())
    // obj.removeAllOccurence()
    //obj.removeGivenValue()
    // obj.maimumAssendingArray()
    //println(obj.findPivot())
    // obj.disticktElement()
    //obj.minStep()
    // obj.subArraySum()
   // obj.findmissingNum()
}