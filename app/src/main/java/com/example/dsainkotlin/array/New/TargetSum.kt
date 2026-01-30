package com.example.dsainkotlin.array.New

import java.util.Stack

class TargetSum {

    fun targetSum(array: IntArray, targetSum: Int): List<Pair<Int, Int>>? {
        var map = mutableSetOf<Int>()
        var list = mutableListOf<Pair<Int, Int>>()
        for (item in array) {
            var diff = targetSum - item
            if(diff in map){
                list.add(Pair(diff, item))
            }
//            if (map.contains(diff)) {
//                list.add(Pair(diff, item))
//            }
            map.add(item)
        }
        return list
    }

    //  var arr= intArrayOf(10,4,15,7,18,9,2)
    // O/P [15,15,18,18,-1,-1,-1]
    fun nextGreaterElement(arr: IntArray): IntArray{
        var result =IntArray(arr.size)
        var stack = Stack<Int>()

        for (i in arr.size - 1 downTo 0) {
            if (stack.isNotEmpty() && stack.peek() <= arr[i]) {
                stack.pop()
            }
            result[i] = if (stack.isNotEmpty()) stack.peek() else -1
            stack.push(arr[i])
        }
        return result
    }
}

fun main(){
    var arr= intArrayOf(10,4,15,7,18,9,2)
    println(TargetSum().nextGreaterElement(arr)?.joinToString())

    // var arr= intArrayOf(1,2,7,11,5,8,4,15,3,24,6)
    //println(TargetSum().targetSum(arr,8)?.joinToString())
}