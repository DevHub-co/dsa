package dsa.linkedlist.client.doubly;

import dsa.linkedlist.api.doubly.DoublyList;

public class Main {

    public static void main(String[] args) {
        DoublyList<Integer> list = new DoublyList<>(1);
        list.addAtEnd(2);
        list.addAtEnd(3);
        list.addAtStart(4);
        list.addAtStart(5);
        list.addAtStart(6);
        list.addAtIndex(4,10);
        list.removeAtStart();
        list.removeAtEnd();
        list.removeAtIndex(2);
        list.forEach(System.out::println);
        System.out.println("Size: "+list.size());
    }
}
