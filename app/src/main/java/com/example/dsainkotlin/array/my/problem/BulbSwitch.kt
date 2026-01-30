package com.example.dsainkotlin.array.my.problem
/*
Problem Statement :

N light bulbs are connected by a wire. Each bulb has a switch associated with it, however due to faulty wiring, a switch also changes the state of all the bulbs to the right of current bulb. Given an inital state of all bulbs, Find the minimum number of switches you have to press to turn on all the bulbs. You can press the same switch multiple times.

Note: 0 represents the bulb is off and 1 represents the bulb is on.

Note: A[] = [0 1 0 1]
Output: 4

Explanation:
Press switch 0: [1 0 1 0] //1
Press switch 1: [1 1 0 1] //2
Press switch 2: [1 1 1 0] //3
Press switch 3: [1 1 1 1] //4

Input: A[] = [1 0 0 0 0]
Output: 1

*/
class BulbSwitch {
    fun bulbSwitch():Int{
        val arr= arrayOf(0,1,0,1)
        var switch=0
        var currentState=0
        for(bulb in arr){
            if(bulb == currentState){
                switch++
                currentState=1-bulb
            }
        }
        return switch
    }

    fun charcterOccureence(){
        val str= "My name is Riship Porwal ".replace(" ","")
        val count= mutableMapOf<Char,Int>()
        for(ch in str){
            count[ch]=count.getOrDefault(ch,0)+1
        }
       // println("chech character Ouccurens ====> ${count}")
        count.forEach{ key,value ->
            println("key ---->${key} value ------> ${value}\n")
        }
    }
}

fun main(){
    var obj = BulbSwitch().bulbSwitch()
   // var obj = BulbSwitch().charcterOccureence()
    println(obj)
}