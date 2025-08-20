package dsa.linkedlist.api;



public interface ILinkedListApi<T> extends Iterable<T>{

    public void addAtBeginning(T value);
    public void addAtEnd(T value);
    public void insertAtIndex(int index, T value);
    public T removeAtBeginning();
    public T removeAtEnd();
    public Node<T> getHead();
}
