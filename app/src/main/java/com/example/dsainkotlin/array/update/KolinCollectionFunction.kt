package com.example.dsainkotlin.array.update

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.mapLatest

/**
 * Created by Rishi Porwal
 */
data class UserModel(val name: String, val age: Int)

suspend fun main() {
    val userList = mutableListOf(
        UserModel("Rishi", 18),
        UserModel("Porwal", 28),
        UserModel("Gopal", 22),
        UserModel("Abishek", 35),
        UserModel("Shubham", 29)
    )

    // 🔹 Basic Level

    var name=userList.map {
        it.age
    }
    println("My Map=====>${name}")
    



    // map -> transform each element
    val names = userList.map { it.name }
    println("map -> names: $names")


   //  map → transforms each element into one output.
   //  flatMap → transforms each element into a list (or collection), and then flattens (merges) all lists into a single list.
    val numbers = listOf(1, 2, 3)
    // Each number mapped to a list of its square and cube
    val result = numbers.flatMap { num ->
        listOf(num * num, num * num * num)
    }
    println(result)



    val nestedList = listOf(
        listOf(1, 2),
        listOf(3, 4),
        listOf(5)
    )
    val flatList = nestedList.flatMap { it }
    println(flatList)
    // Output: [1, 2, 3,





    // 🔹 Example 2: filter + map
    // First filter users age > 25, then map to their names
    val filteredNames = userList.filter { it.age > 25 }.map { it.name }
    println("filter + map -> names with age > 25: $filteredNames")

    // 🔹 Example 3: mapLatest (from Flow)
    // mapLatest -> works on flow, transforms values but cancels previous work if a new value comes
    val flowExample = flow {
        emit("A")
        delay(100)
        emit("B")
        delay(100)
        emit("C")
    }

    println("mapLatest -> start")
    flowExample
        .mapLatest { value ->
            println("Processing $value ...")
            delay(200) // pretend it's heavy work
            "Done with $value"
        }.collect { println(it) }


    // Q1. Difference between mutableListOf and listOf?
    val readOnly = listOf("A", "B")
    val modifiable = mutableListOf("X", "Y")
    modifiable.add("Z")
    println("Q1 -> readOnly: $readOnly, modifiable: $modifiable")

    // Q2. How filter works?
    val filtered = userList.filter { it.age > 25 }
    println("Q2 -> filtered (age > 25): $filtered")

    // Q3. If no element matches filter?
    val emptyList = userList.filter { it.age > 100 }
    println("Q3 -> emptyList: $emptyList")

    // Q4. Difference between sortedBy and sortedWith?
    val sortedByName = userList.sortedBy { it.name }
    val sortedWithCustom = userList.sortedWith(compareBy<UserModel> { it.name }.thenBy { it.age })
    println("Q4 -> sortedByName: $sortedByName")
    println("Q4 -> sortedWithCustom: $sortedWithCustom")

    // Q5. Sort list in descending order by age
    val descByAge = userList.sortedByDescending { it.age }
    println("Q5 -> descByAge: $descByAge")


    // 🔹 Intermediate Level

    // Q6. Return top 2 oldest users
    val top2Oldest = userList.sortedByDescending { it.age }.take(2)
    println("Q6 -> top2Oldest: $top2Oldest")

    // Q7. Group users by age
    val groupedByAge = userList.groupBy { it.age }
    println("Q7 -> groupedByAge: $groupedByAge")

    // Q8. Sort by name first, then by age
    val sortByNameThenAge = userList.sortedWith(compareBy<UserModel> { it.name }.thenBy { it.age })
    println("Q8 -> sortByNameThenAge: $sortByNameThenAge")

    // Q9. Difference between map and flatMap?
    val userNames = userList.map { it.name }
    println("Q9 -> userNames: $userNames")

    // Q10. Output type of filter?
    val resultType: List<UserModel> = userList.filter { it.age > 20 }
    println("Q10 -> resultType (age > 20): $resultType")


    // 🔹 Advanced Level

    // Q11. Convert list into Map<name, age> using associateBy
    val nameAgeMap = userList.associateBy({ it.name }, { it.age })
    println("Q11 -> nameAgeMap: $nameAgeMap")

    // Q12. Check if all users are above 18
    val allAbove18 = userList.all { it.age > 18 }
    println("Q12 -> allAbove18: $allAbove18")

    // Q13. Difference between any, all, none?
    val anyAbove30 = userList.any { it.age > 30 }
    val allAbove10 = userList.all { it.age > 10 }
    val noneAbove40 = userList.none { it.age > 40 }
    println("Q13 -> anyAbove30: $anyAbove30, allAbove10: $allAbove10, noneAbove40: $noneAbove40")

    // Q14. Safely find oldest user
    val oldestUser = userList.maxByOrNull { it.age }
    println("Q14 -> oldestUser: $oldestUser")

    // Q15. Efficient for large list -> use Sequence
    val efficient = userList.asSequence()
        .filter { it.age > 25 }
        .sortedBy { it.name }
        .toList()
    println("Q15 -> efficient with sequence: $efficient")
}
