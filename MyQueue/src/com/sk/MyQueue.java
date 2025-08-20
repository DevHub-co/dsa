package com.sk;

public class MyQueue <T>{

    private Node front;
    private Node rear;
    private int length;

    public MyQueue() {
    }

    public MyQueue(T value){
        Node newNode = nodeFactory(value);
        this.front = newNode;
        this.rear  = newNode;
        this.length++;
    }

    public void enQueue(T value){
        Node newNode = nodeFactory(value);
        if(this.front ==null){
            this.front = newNode;
            this.rear = newNode;
        }else{
            this.rear.setNext(newNode);
            this.rear = newNode;
        }
        this.length++;
    }

    public Node deQueue(){
        if(this.front == null){
            return null;
        }else{
            Node result = this.front;
            this.front = result.getNext();
            result.setNext(null);
            this.length--;
            return result;
        }
    }


    private Node nodeFactory(T value){
        return new Node(value);
    }
    @Override
    public String toString(){
        Node temp = this.front;

        StringBuffer result = new StringBuffer("Queue\n");

        while(temp!=null){
            result.append(temp.getValue()).append("\n");
            temp = temp.getNext();
        }
        return result.toString();
    }
}
