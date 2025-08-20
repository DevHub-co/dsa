package dsa.linkedlist.problems.mergetwosortedlist;

import dsa.linkedlist.api.LinkedList;
import dsa.linkedlist.api.Node;

public class MergeTwoLists {

    public static void main(String[] args) {
        LinkedList<Integer> list1 = new LinkedList<>(1);
        list1.addAtEnd(3);
        list1.addAtEnd(5);
        list1.addAtEnd(7);
        LinkedList<Integer> list2 = new LinkedList<>(2);
        list2.addAtEnd(4);
        list2.addAtEnd(6);
        Node<Integer> result = mergeTwoLists(list1.getHead(), list2.getHead());
        System.out.println(result);
    }

    public static Node<Integer> mergeTwoLists(Node<Integer> head1, Node<Integer> head2) {
        if(head1 == null){
            return head2;
        }else if(head2 == null){
            return head1;
        }
        Node<Integer> head = new Node<>(0);
        if(head1.getValue()<=head2.getValue()){
            head = head1;
            head.setNext(mergeTwoLists(head1.getNext(),head2));
        }else{
            head = head2;
            head.setNext(mergeTwoLists(head2.getNext(),head1));
        }
         return head;
    }
}
