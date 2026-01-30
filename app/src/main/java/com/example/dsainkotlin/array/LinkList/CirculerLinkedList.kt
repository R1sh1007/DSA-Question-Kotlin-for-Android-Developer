package com.example.dsainkotlin.array.LinkList

/**
 * Created by Rishi Porwal
 */

class CirculerLinkedList {

    var head:Node?=null

   fun add(value: Int){
       var newNode=Node(value)
       if(head == null) return

       var temp =head

       do {
           temp?.next=newNode
       }while (temp?.next == head)
   }

}