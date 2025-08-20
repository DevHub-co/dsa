package dsa.queue.client;


import dsa.queue.api.IQueue;
import dsa.queue.api.Queue;

public class Main {

    public static void main(String[] args) {
        IQueue<Integer> queue = new Queue<>();
        System.out.println(queue.isEmpty());
        queue.enQueue(1);
        queue.enQueue(2);
        System.out.println(queue.deQueue());
        System.out.println(queue.deQueue());
        System.out.println(queue.deQueue());
    }
}
