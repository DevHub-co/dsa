package dsa.linkedlist.problems.kthfromend;

import dsa.linkedlist.api.ILinkedListApi;
import dsa.linkedlist.api.Node;

public interface KthNodeFromEnd<T> {

    public Node<T> getKthFromEnd(ILinkedListApi <T> list, int k);
}
