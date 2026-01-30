package com.example.dsainkotlin.array.New

/**
 * Created by Rishi Porwal
 */
/*matrix 100001100 write a program so that whenever 1 occure in matrix their corresponding row and column should also be 1 in kotlin*/
class MatrixProblem {
    val matrix = arrayOf(
        intArrayOf(1, 0, 0),
        intArrayOf(0, 0, 1),
        intArrayOf(0, 0, 0)
    )
    fun updateMatrix(){
    //  println("Original Matrix--------${matrix.joinToString()}")
        val rows=matrix.size
        val colum =matrix[0].size
         val rowsUpdate=BooleanArray(rows)
         val coloumUpdate=BooleanArray(colum)

        for(r in 0 until matrix.size){
            for (c in 0 until matrix[0].size){
                if(matrix[r][c]==1){
                    //matrix[r][c] =1
                    rowsUpdate[r]=true
                    coloumUpdate[c]=true
                }
            }
        }
        for(r in 0 until matrix.size){
            for (c in 0 until matrix[0].size){
                if(rowsUpdate[r] || coloumUpdate[c]){
                    matrix[r][c] =1
                }
            }
        }
        for (row in matrix){
            println(row.joinToString())
        }

    }

}

fun main(){
    //val obj =
        MatrixProblem().updateMatrix()

}