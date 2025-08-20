package dsa.queue.api;

public interface IQueue<T> extends Iterable<T>{

    public void enQueue(T value);
    public T deQueue();

    public boolean isEmpty();
    public int size();
}
