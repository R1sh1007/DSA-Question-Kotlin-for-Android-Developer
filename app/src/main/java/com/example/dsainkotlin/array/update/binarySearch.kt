package com.example.dsainkotlin.array.update

/**
 * Created by Rishi Porwal
 */
class BinarySearch {

    fun binarySearch(arr: IntArray, target: Int): Int {
        var left = 0
        var right = arr.size - 1

        while (left <= right) {
            val mid = (left + right) / 2
            when {
                arr[mid] == target -> return mid
                arr[mid] < target -> left = mid + 1
                else -> right = mid - 1
            }
        }
        return -1
    }
}

fun main() {
    val array = intArrayOf(3, 9, 10, 27, 38, 43, 82)
    val result = BinarySearch().binarySearch(array, 43)
    if (result != -1) {
        println("Element found at index: $result")
    } else {
        println("Element not found")
    }
}
