package dsa.linkedlist.problems;

import dsa.linkedlist.api.ILinkedListApi;
import dsa.linkedlist.api.LinkedList;
import dsa.linkedlist.api.Node;
import dsa.linkedlist.problems.kthfromend.FindKthNodeFromEnd;
import dsa.linkedlist.problems.kthfromend.KthNodeFromEnd;

public class MainProblems {

    public static void main(String[] args) {

        KthNodeFromEnd<Integer> kthNodeStrategy = new FindKthNodeFromEnd<>();
        ILinkedListApi<Integer> linkedList = new LinkedList<>();
        linkedList.addAtEnd(1);
        linkedList.addAtEnd(2);
        linkedList.addAtEnd(3);
        linkedList.addAtEnd(4);
        linkedList.addAtEnd(5);
        linkedList.addAtEnd(6);
        System.out.println("Kth node from end: "+ kthNodeStrategy.getKthFromEnd(linkedList,7).getValue());
    }



}
