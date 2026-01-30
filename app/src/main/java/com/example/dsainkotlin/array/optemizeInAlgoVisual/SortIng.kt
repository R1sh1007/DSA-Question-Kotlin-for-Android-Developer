package com.example.dsainkotlin.array.optemizeInAlgoVisual

/**
 * Created by Rishi Porwal
 */
class SortIng {

    fun bubbleSort(){
        var arr = intArrayOf(10, 2, 14, 7, 1, 15)
        do {
            var swap =false
            for (i in 1 until arr.size-1){
                if(arr[i]< arr[i-1]){
                    arr[i]=arr[i-1].also { arr[i-1] = arr[i] }
                    swap=true
                }
            }

        }while (swap)
        println(arr.joinToString())
    }

//    Find the smallest element in the unsorted part of the array.
//    Swap it with the first element of the unsorted part.
//    Repeat this for the rest of the array until it’s sorted.

    fun selectionSort(){
        var arr = arrayOf(10, 2, 14, 7, 1)
        var n=arr.size
        println("Before Sort-----> "+arr.joinToString())

        for (i in 0..n-1){
            var minIndex=i

            for(j in i+1 ..n-1){
                if(arr[j] <arr[minIndex]){
                    minIndex=j
                }
            }

            if(minIndex !=i){
                arr[i] =arr[minIndex].also { arr[minIndex] = arr[i] }
            }
        }
        println("After Sort----> "+arr.joinToString())
    }

//    Start with the first element (already "sorted").
//    Pick the next element and insert it into the correct position in the "sorted" part.
//    Repeat until all elements are sorted.

    fun insertionSort(){
        var arr = intArrayOf(10, 2, 14, 7, 1)

        for (i in 1 until arr.size){
            var j=i
            while (j>0 && arr[j]<arr[j-1]){
                arr[j] =arr[j-1].also { arr[j-1] = arr[j] }
                j--
            }
        }
        println(arr.joinToString())
    }




}

fun main(){
    var obj= SortIng()
    //obj.bubbleSort()
    //obj.selectionSort()
    //obj.insertionSort()

}