package dsa.linkedlist.client;

import dsa.linkedlist.api.ILinkedListApi;
import dsa.linkedlist.api.LinkedList;

public class Main {

    public static void main(String[] args) {
        ILinkedListApi<Integer> linkedList = new LinkedList<>(1);
        linkedList.addAtBeginning(2);
        linkedList.addAtEnd(3);
        linkedList.addAtEnd(4);
        linkedList.insertAtIndex(2,5);
        linkedList.insertAtIndex(3,6);
        linkedList.insertAtIndex(5,7);
        linkedList.forEach(System.out::println);
        System.out.println("-------------");
        System.out.println(linkedList.removeAtBeginning());
        System.out.println(linkedList.removeAtBeginning());
        System.out.println(linkedList.removeAtEnd());
        System.out.println(linkedList.removeAtEnd());
}
}
