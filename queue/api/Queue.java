package dsa.queue.api;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class Queue<T> implements IQueue<T>{
    private Node<T> head;
    private int length;

    public Queue(){
        this.length = 0;
        this.head = null;
    }

    public Queue(T value){
        this.head = new Node<>(value);
        this.length = 1;
    }

    @Override
    public Iterator<T> iterator() {
        return new QueueIterator();
    }

    @Override
    public void enQueue(T value) {
        Node<T> newNode = new Node<>(value);
        if(this.isEmpty()){
            this.head = newNode;
        }else{
            Node<T> temp = this.head;
            while(temp.getNext()!=null){
                temp = temp.getNext();
            }
            temp.setNext(newNode);
        }
        this.length++;
    }

    @Override
    public T deQueue() {
        if(this.isEmpty()){
            throw new NoSuchElementException("Queue is empty");
        }else{
            Node temp = this.head;
            this.head = temp.getNext();
            temp.setNext(null);
            this.length-=1;
            return (T) temp.getItem();
        }
    }

    @Override
    public boolean isEmpty() {
        return this.length == 0;
    }

    @Override
    public int size() {
        return this.length;
    }


//    //Node
//    private class Node{
//        private T value;
//        private Node next;
//
//        public Node(T value){
//            this.value = value;
//            this.next = null;
//        }
//
//        public T getValue() {
//            return value;
//        }
//
//        public void setValue(T value) {
//            this.value = value;
//        }
//
//        public Node getNext() {
//            return next;
//        }
//
//        public void setNext(Node next) {
//            this.next = next;
//        }
//    }

    // QueueIterator
    private class QueueIterator implements Iterator<T>{

        private Node current = head;

        @Override
        public boolean hasNext() {
            return current!=null;
        }

        @Override
        public T next() {
            T result = (T)current.getItem();
            current = current.getNext();
            return result;
        }
    }
}
