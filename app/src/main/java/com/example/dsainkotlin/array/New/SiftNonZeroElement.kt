package com.example.dsainkotlin.array.New

/**
 * Created by Rishi Porwal
 */
class SiftNonZeroElement {

    fun siftLeft(arr: IntArray) {
        var count = 0 // Keeps track of the position to place non-zero elements

        // Move all non-zero elements to the left
        for (i in arr.indices) {
            if (arr[i] != 0) {
                arr[count++] = arr[i]
            }
        }

        // Fill the rest of the array with zeros
        while (count < arr.size) {
            arr[count++] = 0
        }

        println(arr.joinToString())
    }

    fun siftRight(arr: IntArray) {
        var count = arr.size-1 // Keeps track of the position to place non-zero elements

        // Move all non-zero elements to the left
        for (i in arr.size-1 downTo 0) {
            if (arr[i] != 0) {
                arr[count--] = arr[i]
            }
        }

        // Fill the rest of the array with zeros
        while (count >=0) {
            arr[count--] = 0
        }

        println(arr.joinToString())
    }

}

fun main(){
    var arr= intArrayOf(0,1,10,0,3,0,5,8,0,6,2)

    SiftNonZeroElement().siftLeft(arr)
    SiftNonZeroElement().siftRight(arr)


}