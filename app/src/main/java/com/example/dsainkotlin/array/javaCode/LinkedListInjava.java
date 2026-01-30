package com.example.dsainkotlin.array.LinkList;

/**
 * Created by Rishi Porwal
 */
public class LinkedListInjava {

    // Node class
    private static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head = null;

    public void add(int value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
            return;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    public void delete(int value) {
        if (head == null) {
            return;
        }
        if (head.data == value) {
            head = head.next;
            return;
        }

        Node temp = head;
        while (temp.next != null) {
            if (temp.next.data == value) {
                temp.next = temp.next.next;
                return;
            }
            temp = temp.next;
        }
    }

    public void update(int oldValue, int newValue) {
        if (head == null) {
            return;
        }
        if (head.data == oldValue) {
            head.data = newValue;
            return;
        }

        Node temp = head;
        while (temp != null) {
            if (temp.data == oldValue) {
                temp.data = newValue;
                return;
            }
            temp = temp.next;
        }
    }

    // search Items
    public int getItemIndex(int value) {
        if (head == null) {
            System.out.println("In LinkedList Data Not Found");
            return -1;
        }

        int indexValue = 0;
        if (head.data == value) {
            return indexValue;
        }

        Node temp = head;
        while (temp != null) {
            if (temp.data == value) {
                return indexValue;
            } else {
                indexValue++;
                temp = temp.next;
            }
        }
        return -1;
    }

    public void reverse() {
        Node previous = null;
        Node current = head;
        Node next = null;

        while (current != null) {
            next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        head = previous;
    }

    public void printlist() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        LinkedListInjava list = new LinkedListInjava();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        // list.update(50, 5);
        // list.delete(30);
        // list.reverse();
        // list.printlist();

        System.out.println(list.getItemIndex(30));
    }
}