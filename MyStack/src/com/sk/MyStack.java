package com.sk;

public class MyStack <T>{

    private Node top;
    private int length;

    public MyStack() {
    }

    public MyStack(T value){
        this.top = nodeFactory(value);
        length++;
    }

    public Node getTop() {
        return top;
    }

    public void setTop(Node top) {
        this.top = top;
    }

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    /*
     * Adding node to the stack
     */
    public void push(T value){
        Node newTop = nodeFactory(value);
        if(this.top == null){
            this.top = newTop;
        }else{
            newTop.setNext(this.top);
            this.top = newTop;
        }
        length++;
    }

    public Node pop(){
        if(this.top==null){
            return null;
        }else{
            Node result = this.top;
            this.top = result.getNext();
            result.setNext(null);
            this.length--;
            return result;
        }
    }

    public Node peek(){
        return this.top!= null ?this.top : null;
    }

    private Node nodeFactory(T value){
        return new Node(value);
    }
    @Override
    public String toString() {
        Node temp = this.top;
        StringBuffer result = new StringBuffer("Stack\n");
        while(temp != null){
            result.append(temp.getValue()+"\n");
            temp=temp.getNext();
        }
        return result.toString();
    }
}
