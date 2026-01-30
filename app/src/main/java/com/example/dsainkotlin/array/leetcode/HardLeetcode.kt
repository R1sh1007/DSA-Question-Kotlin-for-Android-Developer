package com.example.dsainkotlin.array.leetcode

/**
 * Created by Rishi Porwal
 */
class HardLeetcode {

    fun tictoe(moves : Array<IntArray>):String{
        val rows= IntArray(3)
        val coloums= IntArray(3)
        var dia=0
        var antidia=0

        for (i in moves.indices){
            val row =moves[i][0]
            val col =moves[i][1]
            val player = if(i%2 == 0 ) 1 else -1
            rows[row] =rows[row]+player
            coloums[col] +=player

            if(row == col) dia +=player
            if(row+col==2) antidia +=player

            if(rows[row] ==3 || coloums[col]==3||antidia==3||dia==3){
                return "A"
            }
            if(rows[row]==-3||coloums[col]==-3||antidia==-3||dia==-3){
                return "B"
            }
        }

        return if (moves.size == 9) "Draw" else "pending"
    }
}

fun main(){
    var hard=HardLeetcode()
    val moves1 = arrayOf(
        intArrayOf(0, 0),
        intArrayOf(2, 0),
        intArrayOf(1, 1),
        intArrayOf(2, 1),
        intArrayOf(2, 2)
    )
    println(hard.tictoe(moves1))
}