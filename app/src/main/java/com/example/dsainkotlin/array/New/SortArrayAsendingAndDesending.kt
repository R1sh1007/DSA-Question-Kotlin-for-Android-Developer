package com.example.dsainkotlin.array.New

/**
 * Created by Rishi Porwal
 */
class SortArrayAsendingAndDesending {
    val array = intArrayOf(3, 1, 4, 5, 2, 8, 6, 7)

    fun sortArray(){
       array.sort()
        val mid =array.size/2
        var start =mid
        var end =array.size-1

        while (start < end){
            val temp = array[start]
            array[start] = array[end]
            array[end] = temp
            start++
            end--
        }
        println("Half Assending and Half Desending Sort Array-------${array.joinToString()}")
    }

}

fun main(){
    SortArrayAsendingAndDesending().sortArray()
}