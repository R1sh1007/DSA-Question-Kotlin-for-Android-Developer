package com.example.dsainkotlin.array.New

/**
 * Created by Rishi Porwal
 */
class ReverandDuplicationArray {

    fun duplicateAndRevers(){
        val arr= intArrayOf(3,2,5,9,6,12,2,6,3,5,32,21,78,21)
        val reverseElement=reverse(arr)
        println("Reverse Element--------${reverseElement.joinToString()}")
        println("Duplicate Element--------${duplicate(reverseElement).joinToString()}")

    }

    fun reverse(array: IntArray):IntArray{
        var i=0
        var j=array.size-1
        while (i<j){
            val temp = array[i]
            array[i]= array[j]
            array[j] =temp
            i++
            j--
        }
        return array
    }

    fun duplicate(array: IntArray):Set<Int>{
        var check= mutableSetOf<Int>()
        var duplicate= mutableSetOf<Int>()
        for(a in array) {
            if (!check.add(a)) {
                duplicate.add(a)
            }
        }
        return duplicate
    }
}

fun main(){
    var obj=ReverandDuplicationArray().duplicateAndRevers()
    println(obj)
}