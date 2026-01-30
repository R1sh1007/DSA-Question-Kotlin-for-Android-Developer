package com.example.dsainkotlin.array

/**
 * Created by Rishi Porwal
 */

fun main(){
    var arr= arrayOf(2,3,5,7,1,9)
    var pos=3
   // 7,1,9,2,3,5
   // 7,5,3,2,9,1
   // var list=arr.copyOfRange(3,arr.size)





   // var list =arr.copyOfRange(3,arr.size)+arr.copyOfRange(0,3)
  //println(list.joinToString())


    rearrang(arr,0,pos)
    rearrang(arr,pos+1,arr.size-1)
    println(arr.joinToString())

}

fun rearrang(arr: Array<Int>,s:Int,l:Int){
    var start=s
    var end =l
    while (start<end){
        var temp =arr[end]
        arr[end]=arr[start]
        arr[start] =temp
        start++
        end--
    }
}


