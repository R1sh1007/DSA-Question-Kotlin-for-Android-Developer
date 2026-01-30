package com.example.dsainkotlin.array.New

class combinationPhoneNumber {
    val digitLetter = mapOf( '2' to "abc", '3' to "def", '4' to "ghi", '5' to "jkl",
        '6' to "mno", '7' to "pqrs", '8' to "tuv", '9' to "wxyz")

    fun phoneCombination(digits:String):List<String>{
        if(digits.isEmpty()){
            return emptyList()
        }
        fun combine(index :Int,current:String,result:MutableList<String>){
            if(index == digits.length){
                result.add(current)
                return
            }
            val letter =digitLetter[digits[index]] ?:return
            for (ch in letter){
                combine(index+1,current+ch,result)
            }
        }

       val  result= mutableListOf<String>()
        combine(0,"",result)
        return result
    }

}

fun main(){
    val phoneNumber = "23"
   // println(combinationPhoneNumber().bruteForceApproch(phoneNumber))

    println(combinationPhoneNumber().phoneCombination(phoneNumber))
}