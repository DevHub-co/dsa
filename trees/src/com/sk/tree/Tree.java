package com.sk.tree;

import java.sql.Array;
import java.util.*;

public class Tree {
    private Node root;
    private int level;

    public Tree(int data){
        this.root = new Node(data);
    }

    public Node getRoot() {
        return root;
    }

    public void setRoot(Node root) {
        this.root = root;
    }

    @Override
    public String toString() {
        return "Tree{" +
                "root=" + root +
                '}';
    }

    public void inOrderRecursiveTraversal(Node node){
        if(node !=null){
            System.out.print(node.getData()+"->");
            inOrderRecursiveTraversal(node.getLeftChild());
            inOrderRecursiveTraversal(node.getRightChild());
        }
    }

    public List<Node> inOrderNonRecursiveTraversal(Node node){
        List<Node> result= new ArrayList<>();
        Stack<Node> nodeStack = new Stack<>();
        nodeStack.push(node);

        while(!nodeStack.empty()) {
            Node currentNode = nodeStack.pop();
            result.add(currentNode);
            if (currentNode.getRightChild() != null) {
                nodeStack.push(currentNode.getRightChild());
            }
            if (currentNode.getLeftChild() != null) {
                nodeStack.push(currentNode.getLeftChild());
            }

        }
        return result;
    }

    public void preOrderRecursiveTraversal(Node node){
        if(node!=null){
            preOrderRecursiveTraversal(node.getLeftChild());
            System.out.print(node.getData()+"->");
            preOrderRecursiveTraversal(node.getRightChild());
        }
    }

    public List<Node>  preOrderNonRecursiveTraversal(Node node){
        List<Node> result = new ArrayList<>();
        Stack<Node> nodeStack = new Stack<>();
        boolean done=false;
        Node currentNode = node;
        while(!done){
            if(currentNode!=null){
                nodeStack.push(currentNode);
                currentNode = currentNode.getLeftChild();
            }else{
                if(nodeStack.empty()){
                    done = true;
                }else{
                    currentNode=nodeStack.pop();
                    result.add(currentNode);
                    currentNode = currentNode.getRightChild();
                }

            }
        }
        return result;
    }

    public void postOrderRecursiveTraversal(Node node){
        if(node!=null){
            postOrderRecursiveTraversal(node.getLeftChild());
            postOrderRecursiveTraversal(node.getRightChild());
            System.out.print(node.getData()+"->");
        }
    }

    public List<Node> postOrderNonRecursiveTraversal(Node node){
        List<Node> result = new ArrayList<>();
        Stack<Node> nodeStack = new Stack<>();
        Node previousNode=null;
        nodeStack.push(node);
        while(!nodeStack.isEmpty()){
            Node currentNode = nodeStack.peek();
            if(previousNode == null || previousNode.getLeftChild() == currentNode || previousNode.getRightChild()==currentNode){
                if(currentNode.getLeftChild() != null){
                    nodeStack.push(currentNode.getLeftChild());
                }else if(currentNode.getRightChild()!=null){
                    nodeStack.push(currentNode.getRightChild());
                }
            }else if(currentNode.getLeftChild()==previousNode){
                if(currentNode.getRightChild()!=null){
                    nodeStack.push(currentNode.getRightChild());
                }
            }else{
                result.add(currentNode);
                nodeStack.pop();
            }
            previousNode=currentNode;
        }
        return result;
    }

    public List<List<Node>> levelOrderTraversal(Node node){
        List<List<Node>> result = new ArrayList<>();
        List<Node> tempList = new ArrayList<>();
        Queue<Node> queue = new LinkedList<>();
        queue.offer(node);
        queue.offer(null);
        while(!queue.isEmpty()){
            Node currentNode = queue.poll();
            if(currentNode!=null){
                tempList.add(currentNode);
                if(currentNode.getLeftChild()!=null){
                    queue.offer(currentNode.getLeftChild());
                }
                if(currentNode.getRightChild()!=null){
                    queue.offer(currentNode.getRightChild());
                }
            }else{
                result.add(new ArrayList<>(tempList));
                tempList.clear();
                if(!queue.isEmpty()){
                    queue.offer(null);
                }
            }

        }
        return result;
    }
}
