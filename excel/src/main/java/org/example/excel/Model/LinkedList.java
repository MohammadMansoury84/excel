package org.example.excel.Model;

import javafx.scene.Node;

public class LinkedList {
    private Node head;
    private Node tail;
    private int size;

    class Node{
        Object value;
        Node next;

        Node(Object value,Node next){
            this.value=value;
            this.next=next;
        }

        public Node getNext() {
            return next;
        }

        public void setNext(Node next) {
            this.next = next;
        }

        public Object getValue() {
            return value;
        }

        public void setValue(Object value) {
            this.value = value;
        }
    }

    public int getSize() {
        return size;
    }

    public Node last() {
        return tail;
    }

    public Node first() {
        return head;
    }

    public boolean isEmpty(){
        return size==0;
    }

    public void addFirst(Object value) {
        Node newNode = new Node(value, head);
        head = newNode;

        if (tail == null) {
            tail = newNode;
        }

        size++;
    }

    public void addLast(Object value){
        Node newNode=new Node(value,null);
        if(isEmpty()){
            head=newNode;
        }
        else {
            tail.setNext(newNode);
        }
        tail =newNode;
        size++;
    }

    public void removeFirst() {
        if (head == null)
            return;

        head = head.next;
        size--;

        if (head == null) {
            tail = null;
        }
    }





}
