package org.example.excel.Model;

public class Queue<T> {
    LinkedList linkedList=new LinkedList();

    public int size(){
        return linkedList.getSize();
    }

    public boolean isEmpty(){
        return linkedList.isEmpty();
    }

    public void enQueue(T value){
        linkedList.addLast(value);
    }

    public T deQueue(){
        if (linkedList.isEmpty())
            return null;

        T temp= (T) linkedList.first().getValue();
        linkedList.removeFirst();
        return temp;
    }

    public T first(){
        if (linkedList.isEmpty())
            return null;

        return (T)linkedList.first().getValue();
    }


}
