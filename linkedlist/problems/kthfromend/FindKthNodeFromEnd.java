package dsa.linkedlist.problems.kthfromend;

import dsa.linkedlist.api.ILinkedListApi;
import dsa.linkedlist.api.Node;

public class FindKthNodeFromEnd <T> implements  KthNodeFromEnd<T> {

    @Override
    public Node<T> getKthFromEnd(ILinkedListApi<T> list, int k) {
        Node<T> slow = list.getHead();
        Node<T> fast = list.getHead();
        int i=0;
        while(fast!=null){
            if(i>=k){
                slow = slow.getNext();
            }
            fast = fast.getNext();
            i++;
        }
        return slow;
    }
}
