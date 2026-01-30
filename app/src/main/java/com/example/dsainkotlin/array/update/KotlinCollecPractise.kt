package com.example.dsainkotlin.array.update

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.mapLatest
import java.time.temporal.TemporalAmount

/**
 * Created by Rishi Porwal
 */
suspend fun main(){
    var list =listOf(TransactionData(TransactionStatus.Success,100),
        TransactionData(TransactionStatus.Failed,500),
        TransactionData(TransactionStatus.Success,100),
        TransactionData(TransactionStatus.Pending,300),
        TransactionData(TransactionStatus.Failed,100),
        TransactionData(TransactionStatus.Success,100),
        TransactionData(TransactionStatus.Pending,100)
    )

    //Q1 - show out put like {Success=300, Failed=600, Pending=400}

 var result=   list.groupingBy { it.status }.fold(0){a,e-> a+e.amount}
    // println(result)

    // in fold we put Initial value but in reduce take initial value of list first item. fold is safe for empty list .in empty list reduce give error.

//   list.groupBy {
//        it.status
//    }.mapValues {
//       it.value.sumOf { it.amount }
//   }.forEach {
//       println(it)
//   }

    //Q2 Flat map

    val numbers = listOf(1, 2, 3)
    numbers.flatMap { it ->
      listOf(it*it , it*it*it )
    }
      //  .forEach { println(it) }
    val nestedList = listOf(
        listOf(1, 2),
        listOf(3, 4),
        listOf(5)
    )

    var flatlist =nestedList.flatMap { it }
    //println(flatlist)

    // 🔹 Example 2: filter + map
    // First filter users age > 25, then map to their names
    val userList = mutableListOf(
        UserModel("Rishi", 18),
        UserModel("Porwal", 28),
        UserModel("Gopal", 22),
        UserModel("Abishek", 35),
        UserModel("Shubham", 29),
                UserModel("Prajapati", 29),
    UserModel("Alexa", 29)

    )

    userList.filter { it.age >25 }.map {
    //    println(it.name)
    }

    // map -> transform each element
var nameandAge =userList.map {
    it.name
}
   // println(nameandAge)

    // 🔹 Example 3: mapLatest (from Flow)
    // mapLatest -> works on flow, transforms values but cancels previous work if a new value comes

      var flows= flow{
        emit("A")
        delay(100)
        emit("B")
        delay(100)
        emit("C")
        delay(100)
    }

//    println("MapLastest Print ---> Start")
//
//    flows.mapLatest { it->
//        println("Processing Value ${it}")
//        delay(200)
//        "Done With ${it}"
//    }.collect { println(it) }



//-----------------------------------------------------------------------------------------------------//

    // Q3. If no element matches filter?
    var empty=userList.filter {
        it.age>100
    }
   // println(empty)


//-----------------------------------------------------------------------------------------------------//

    // Q4. Difference between sortedBy and sortedWith?
          // sortedby  for Single properties
          // sortedWith- created for custome coprator

//-----------------------------------------------------------------------------------------------------//

    // Q5. Sort list in descending order by age

    var descending=userList.sortedByDescending {
        it.age
    }
  //  println(descending)


//-----------------------------------------------------------------------------------------------------//

    // Q6. Return top 2 oldest users
    var top2=userList.sortedByDescending {
        it.age
    }.take(2)

//    println(top2)


//-----------------------------------------------------------------------------------------------------//

    // Q7. Group users by age

    var grp=userList.groupBy{it.age}
  //  println(grp)


//-----------------------------------------------------------------------------------------------------//

    // Q8. Sort by name first, then by age

    var sorts=userList.sortedWith (compareBy<UserModel> {
        it.name
    }.thenBy {
        it.age
    }
    )
  //  println(sorts)



//-----------------------------------------------------------------------------------------------------//

    // Q11. Convert list into Map<name, age> using associateBy

    var associateMap=userList.associateBy (
        {it.age} ,{it.name})


 //   println(associateMap)



//-----------------------------------------------------------------------------------------------------//

    // Q12. Check if all users are above 18

    var check =userList.filter {
        it.age >18
    }
    //println(check)


//-----------------------------------------------------------------------------------------------------//

    // Q13. Difference between any, all, none?

    var anyExample=userList.all{it.age>10}
  //  println(anyExample)


//-----------------------------------------------------------------------------------------------------//
    // Q14. Safely find oldest user
    var maxAge=userList.maxByOrNull { it.age }
   // println(maxAge)

//-----------------------------------------------------------------------------------------------------//

    // Q15. Efficient for large list -> use Sequence
         var filterlist=userList.filter {
             it.age > 25
         }.sortedBy { it.name }
    //println(filterlist.joinToString())






}

data class TransactionData(val status: TransactionStatus,val amount: Int)

enum class TransactionStatus(){
    Success,
    Failed,
    Pending
}