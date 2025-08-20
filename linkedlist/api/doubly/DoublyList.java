package dsa.linkedlist.api.doubly;

import java.util.Iterator;

public class DoublyList <T> implements Iterable<T>{

    private DoublyNode<T> head;
    private int length;

    public DoublyList() {
    }

    public DoublyList(T data){
        this.head = new DoublyNode<>(data);
        this.length+=1;
    }

    public DoublyNode<T> getHead() {
        return head;
    }

    public void setHead(DoublyNode<T> head) {
        this.head = head;
    }

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    // Functionalities
    public boolean isEmpty(){
        return head == null;
    }

    public int size(){
        return this.length;
    }

    public void addAtStart(T data){
        DoublyNode<T> newNode = new DoublyNode<>(data);
        if(this.isEmpty()){
            this.head = newNode;
        }else{
            this.head.setPrev(newNode);
            newNode.setNext(this.head);
            this.head = newNode;
        }
        this.length+=1;
    }

    public void addAtEnd(T data){
        DoublyNode<T> newNode = new DoublyNode<>(data);
        DoublyNode<T> temp = this.head;

        while(temp.getNext() != null){
            temp = temp.getNext();
        }
        temp.setNext(newNode);
        newNode.setPrev(temp);
        this.length+=1;
    }

    public void addAtIndex(int index, T data){
        if(index>=this.length){
            addAtEnd(data);
            return;
        }
        DoublyNode<T> newNode = new DoublyNode<>(data);
        DoublyNode<T> temp = this.head;
        int i=0;
        while(i!=index-1){
            temp = temp.getNext();
            i++;
        }
        newNode.setNext(temp.getNext());
        temp.getNext().setPrev(newNode);
        temp.setNext(newNode);
        newNode.setPrev(temp);
        this.length++;
    }

    public void removeAtIndex(int index){
        if(index>=this.length){
            return;
        }
        DoublyNode<T> temp = this.head;
        int i=0;
        while(i!=index){
            temp = temp.getNext();
            i++;
        }
        DoublyNode<T> prev = temp.getPrev();
        DoublyNode<T> next = temp.getNext();
        prev.setNext(next);
        next.setPrev(prev);
        this.length-=1;
    }

    public void removeAtStart(){
        DoublyNode<T> temp = this.head;
        this.head = this.head.getNext();
        this.head.setPrev(null);
        this.length-=1;
    }
    public void removeAtEnd(){
        DoublyNode<T> temp = this.head;
        while(temp.getNext()!=null){
            temp = temp.getNext();
        }
        temp.getPrev().setNext(null);
        temp.setPrev(null);
        this.length--;
    }

    @Override
    public String toString() {
        return "DoublyList{" +
                "head=" + head +
                ", length=" + length +
                '}';
    }

    @Override
    public Iterator<T> iterator() {
        return new DoublyLinkedListIterator();
    }

    private  class DoublyLinkedListIterator implements Iterator<T>{
        DoublyNode<T> current = head;

        @Override
        public boolean hasNext() {
            return current != null;
        }

        @Override
        public T next() {
            DoublyNode<T> temp = current;
            current = current.getNext();
            return (T)temp.getData();
        }
    }
}
