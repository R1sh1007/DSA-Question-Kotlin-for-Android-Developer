package com.example.dsainkotlin.array.New

/**
 * Created by Rishi Porwal
 */
class SortZeroAndOne {

    fun sortOnlyUseOneLoop():String{
        val array = intArrayOf(0, 1, 1, 0, 1, 0, 0, 1)
        var left=0
        var right=array.size-1

        while (left<right){
            when{
                array[left] ==1 && array[right]==0->{
                    val temp =array[left]
                    array[left] = array[right]
                    array[right] = temp
                    left++
                    right--
                }
                array[left]==0->left++
                array[right]==1->right--
            }
        }
        return array.joinToString()
    }
}

fun main(){
    val obj=SortZeroAndOne().sortOnlyUseOneLoop()
    println(obj)
}