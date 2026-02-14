package org.example.excel.Model;

public class Stack<T> {
   LinkedList linkedList=new LinkedList();

   public int size(){
       return linkedList.getSize();
   }

   public boolean isEmpty(){
       return linkedList.isEmpty();
   }

   public void push(T value){
       linkedList.addFirst(value);
   }

   public T pop(){
       if (linkedList.isEmpty())
           return null;

       T temp= (T) linkedList.first().getValue();
       linkedList.removeFirst();
       return temp;
   }

   public T top(){
       if (linkedList.isEmpty())
           return null;

       return (T) linkedList.first().getValue();
   }



}
