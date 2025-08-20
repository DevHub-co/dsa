package dsa.linkedlist.api;

import java.util.Iterator;

public class LinkedList<T> implements ILinkedListApi<T>{

    private Node<T> head;
    private int length;

    public LinkedList(){
        this.head = null;
        this.length = 0;
    }

    public LinkedList(T value){
        this.head = new Node<>(value);
        this.length = 1;
    }
    public boolean isEmpty(){
        return this.length == 0;
    }

    public int size(){
        return this.length;
    }

    @Override
    public Iterator<T> iterator() {
        return new LinkedListIterator();
    }

    @Override
    public void addAtBeginning(T value) {
        Node<T> newNode = new Node<>(value);
        if(this.isEmpty()){
            this.head = newNode;
        }else{
            newNode.setNext(this.head);
            this.head = newNode;
        }
        this.length++;
    }

    @Override
    public void addAtEnd(T value) {
        Node<T> newNode = new Node<>(value);
        if(this.isEmpty()) {
            this.head = newNode;
        }else{
            Node temp = this.head;
            while(temp.getNext()!=null){
                temp = temp.getNext();
            }
            temp.setNext(newNode);
        }
        this.length += 1;
    }



    @Override
    public void insertAtIndex(int index, T value) {
        if(index < 0 || index > this.length){
            throw new IllegalArgumentException("Invalid index");
        }else{
            int i=0;
            Node<T> temp = this.head;
            while(i<(index-1)){
                temp=temp.getNext();
                i++;
            }
            Node<T> newNode = new Node<>(value);
            newNode.setNext(temp.getNext());
            temp.setNext(newNode);
            this.length += 1;
        }
    }

    @Override
    public T removeAtBeginning() {
        if(this.isEmpty()){
            return null;
        }else{
            T result = this.head.getValue();
            this.head = this.head.getNext();
            this.length--;
            return result;
        }
    }

    @Override
    public T removeAtEnd() {
        if(this.isEmpty()){
            return null;
        }else{
            Node secondLast = this.head;
            T result = null;
            while(secondLast.getNext().getNext()!=null){
                secondLast = secondLast.getNext();
            }
            result = (T) secondLast.getNext().getValue();
            secondLast.setNext(null);
            this.length -= 1;
            return result;
        }
    }

    @Override
    public Node<T> getHead(){
        return this.head;
    }
//    //Node class
//    private class Node{
//        private T value;
//        private Node next;
//
//        public Node(T value){
//            this.value = value;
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

    // LinkedListIterator
    private class LinkedListIterator implements Iterator<T>{
        private Node current = head;
        @Override
        public boolean hasNext() {
            return current != null;
        }

        @Override
        public T next() {
            Node temp = current;
            current = current.getNext();
            return (T) temp.getValue();
        }
    }
}


