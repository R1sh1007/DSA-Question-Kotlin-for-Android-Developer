package com.example.dsainkotlin.array.my.problem

class TripleSum {

    fun findTripleSum(arr:IntArray,target:Int):List<Triple<Int,Int,Int>>{
        var list = mutableListOf<Triple<Int,Int,Int>>()
        for(i in 0 until arr.size-2){
            if(i>0 && arr[i] ==arr[i-1]){
                continue //this method remove duplicate
            }
            var start=i+1
            var end=arr.size-1
            while (start<end){
                if(arr[i]+arr[start]+arr[end]==target){
                    list.add(Triple(arr[i],arr[start],arr[end]))
                    start++
                    end--
                }else if (arr[i]+arr[start]+arr[end]<target){
                    start++
                }else if (arr[i]+arr[start]+arr[end]>target){
                    end--
                }
            }
        }
     return list
    }
}
fun main(){
    var arr= intArrayOf( -1, 0, 1, 2, -1, -4).apply { sort() }


    //var arr= intArrayOf(1,4,45,6,10,8).apply { sort() }
    println(TripleSum().findTripleSum(arr,0))
}