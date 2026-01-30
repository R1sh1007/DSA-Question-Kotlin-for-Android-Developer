package com.example.dsainkotlin.array.update

/**
 * Created by Rishi Porwal
 */
class Mearg {

    fun mergeSort(arr: IntArray): IntArray {
        if (arr.size <= 1) {
            return arr
        }
        val mid = arr.size / 2
        val left = arr.sliceArray(0 until mid)
        val right = arr.sliceArray(mid until arr.size)
        return merge(mergeSort(left), mergeSort(right))
    }

    fun merge(left: IntArray, right: IntArray): IntArray {
        var i = 0
        var j = 0
        val mergeList = mutableListOf<Int>()

        // Corrected loop conditions
        while (i < left.size && j < right.size) {
            if (left[i] <= right[j]) {
                mergeList.add(left[i])
                i++
            } else {
                mergeList.add(right[j])
                j++
            }
        }

        while (i < left.size) {
            mergeList.add(left[i])
            i++
        }
        while (j < right.size) {
            mergeList.add(right[j])
            j++
        }

        return mergeList.toIntArray()
    }
}

fun main() {
    val array = intArrayOf(38, 27, 43, 3, 9, 82, 10)
    val sortedArray = Mearg().mergeSort(array)
    println("Sorted Array: ${sortedArray.joinToString(", ")}")
}
