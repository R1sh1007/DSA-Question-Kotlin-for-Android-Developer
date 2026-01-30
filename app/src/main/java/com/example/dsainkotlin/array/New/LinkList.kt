package com.example.dsainkotlin.array.New

class LinkList {
    var head:Node?=null
    private var size=0

    class Node(val data:String){
       var next:Node?=null
    }

    fun addFirst(data: String){
        var newNode=Node(data)
        newNode.next =head
        head=newNode
        size++
    }

    fun addLast(data: String){
        var newNode=Node(data)

        if(head ==null){
            head=newNode
            return
        }
        var lastNode =head
        while (lastNode?.next !=null){
            lastNode=lastNode.next
        }
        lastNode?.next =newNode
        size++
    }

    fun getSize():Int{
        return size
    }

    fun addAtPosition(data: String,position:Int){
        var newNode=Node(data)
        var currentPosition=1
        var currentNode =head
        if(position<=0){
            println("position should be greater than 0")
            return
        }

        if(position ==1){
            newNode.next=head
            head=newNode
            return
        }

        if(currentNode!=null && currentPosition<position-1){
            currentNode =currentNode.next
            currentPosition++
        }
        if(currentNode == null){
            println("postion is out of bound")
            return
        }
        newNode.next=currentNode!!.next
        currentNode.next=newNode
        size++
    }

      fun reverse(){
          var current =head
          var previous:Node?=null
          var temp:Node?

          while (current !=null){
              temp=current.next
               current.next=previous
               previous=current
              if (temp != null) {
                  current=temp
              }
           }
         // return previous
      }

    fun printLinkList(){
        var currentNode =head
        while (currentNode !=null){
            print("${currentNode.data} ->")
            currentNode =currentNode.next
        }
        print(null)
        println()
    }
}

fun main(){
    var linkL=LinkList()
    linkL.addFirst("2")
    linkL.addFirst("21")
    linkL.addLast("12")
    linkL.addAtPosition("5",1)
    linkL.addAtPosition("50",3)
    linkL.addAtPosition("51",6)
    linkL .printLinkList()
    linkL.reverse()

    linkL .printLinkList()
    println("LinkedList Size-------"+linkL.getSize())
}