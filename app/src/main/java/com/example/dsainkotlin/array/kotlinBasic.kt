package com.example.dsainkotlin.array

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Created by Rishi Porwal
 */


fun main() {
   //var add=calculate1(2,4){a,b-> a+b}
  //  println(add)
  //  var multiply=calculate2 { a,b-> a*b }
  // println(multiply(2,3))
  // println(calculate1(5,4,::add))

   // println("Add Value ${4.addEx(5)}")
   // println("ss dd dd".removeSpace())
   // println("ADD With Infix ${4 addEx 8}")
   //  coroutine()

//    val success= NetworkResult.Success("Data loaded Successfully")
//    val error= NetworkResult.Error("NetWork timeout",480)
//    val loading= NetworkResult.Loading

//    handleNetworkResult(success)
//    handleNetworkResult(error)
//    handleNetworkResult(loading)

//    val listt=listOf(2,4,6,4)
//    val list =mutableListOf(1, 2,3,4 ) // here we can't reassign list object .but we can update and /remove list item .
//     list.add(4,2)
//    println(list.joinToString())



}


// Higher Order Function
fun add(a: Int,b: Int)=a+b
fun calculate1(a:Int,b:Int,op:(Int,Int)->Int):Int=op(a,b)
fun calculate2(op:(Int,Int)->Int) =op
//fun calculated3(op:()->T):T=op


//Extension Function
fun String.removeSpace(): String{
    return this.replace(" ","")
}


//Infix Uses
infix fun Int.addEx(a: Int):Int{
    return this+a
}


// Coroutine
fun coroutine(){
    var job = Job()
    var scope = CoroutineScope(Dispatchers.IO+job)

    scope.launch {
        mock()
    }
}


suspend fun mock(){
    (1..10).forEach {it->
        println(it)
    }
    delay(1000)
}

//Sealed Class ->Restricted Inheritance,No else branch needed,Great for state management,Compiler knows all possible subtypes

sealed class NetworkResult {
    data class Success(val data: String) : NetworkResult()
    data class Error(val message: String, val code: Int) : NetworkResult()
    object Loading : NetworkResult()
}

fun handleNetworkResult(result: NetworkResult){
    when(result){
         NetworkResult.Loading ->{ println("Loading...")}
         is NetworkResult.Error ->{ println("Error:${result.message}")}
         is NetworkResult.Success -> { println("Success:${result.data}")}
    }
}


















