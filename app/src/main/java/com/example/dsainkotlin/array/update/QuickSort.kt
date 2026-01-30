package com.example.dsainkotlin.array.update

/**
 * Created by Rishi Porwal
 */
class QuickSort {

    fun quickS(arr:IntArray,low:Int,high:Int){
        if(low<high){
            var partitionIdx=partition(arr,low,high)
            quickS(arr, low, partitionIdx-1)
            quickS(arr, partitionIdx+1,high)
        }
    }

    fun partition(arr:IntArray,l:Int,h:Int):Int{
        var pivot=arr[h]
        var i=l-1
        for(j in l until h) {
            if (arr[j] <= pivot) {
                i++
                swap(arr, i, j)
            }
        }
        swap(arr,i+1,h)
        return i+1
    }

    fun swap(arr: IntArray,i:Int,j:Int){
        var temp = arr[i]
        arr[i] = arr[j]
        arr[j] =temp
    }
}

fun main() {
    val array = intArrayOf(38, 27, 43, 3, 9, 82, 10)
    QuickSort().quickS(array,0,array.size-1)
    println("Sorted Array: ${array.joinToString()}")
}
