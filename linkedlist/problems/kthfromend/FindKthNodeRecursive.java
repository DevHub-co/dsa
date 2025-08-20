package dsa.linkedlist.problems.kthfromend;

import dsa.linkedlist.api.ILinkedListApi;
import dsa.linkedlist.api.Node;

public class FindKthNodeRecursive<T> implements KthNodeFromEnd<T> {
    int count =0;
    @Override
    public Node<T> getKthFromEnd(ILinkedListApi<T> list, int k) {
        return getKthElement(list.getHead(),k);
    }

    private Node<T> getKthElement(Node<T> node , int k){
        if(node == null){
            return null;
        }
        Node<T> recursiveResult = getKthElement(node.getNext(),k);
        count++;
        if(count == k){
        return recursiveResult;
        }
        return null;
    }
}
