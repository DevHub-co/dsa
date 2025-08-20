package dsa.stacks.api;

import java.util.Iterator;
import java.util.function.Consumer;

public class Stack <T> implements Iterable<T>{

    private Node<T> top;
    private int size;


    public Stack(){
        this.top = null;
        this.size = 0;
    }

    public Stack(T item){
        Node<T> node = new Node<>(item);
        this.top = node;
        this.size +=1;
    }

    public void push(T item){
        if(this.size==0){
            this.top = new Node<T>(item);
        }else{
            Node<T> node = new Node<T>(item);
            node.setNext(top);
            this.top = node;
        }
        this.size +=1;
    }

    public Node<T> pop(){
        if(this.size==0)return null;
        this.top = this.top.getNext();
        return this.top;
    }

    @Override
    public Iterator<T> iterator() {
        return new StackIterator();
    }

//    private class Node{
//        private T item;
//        private Node next;
//
//        private Node(T item){
//            this.item = item;
//        }
//
//        public T getItem() {
//            return item;
//        }
//
//        public void setItem(T item) {
//            this.item = item;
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

    public void iterating(Consumer<T> consumer){
        StackIterator stackIterator = new StackIterator();
        while(stackIterator.hasNext()){
            consumer.accept(stackIterator.next());
        }
    }

    private class StackIterator implements Iterator<T>{
        private Node<T> current = top;

        @Override
        public boolean hasNext() {
            return current != null;
        }

        @Override
        public T next() {
            T result = current.getItem();
            current = current.getNext();
            return result;
        }
    }


}
