package lab25_27;

import java.util.LinkedList;
import java.util.Queue;

class SharedBuffer {
    private final Queue<Integer> queue = new LinkedList<>();
    private final int CAPACITY = 3;

    public synchronized void produce(int item) throws InterruptedException {
        while (queue.size() == CAPACITY) {
            System.out.println("Buffer FULL. Producer waiting...");
            wait();
        }
        queue.add(item);
        System.out.println("Produced: " + item + " | Buffer: " + queue);
        notifyAll();
    }

    public synchronized int consume() throws InterruptedException {
        while (queue.isEmpty()) {
            System.out.println("Buffer EMPTY. Consumer waiting...");
            wait();
        }
        int item = queue.poll();
        System.out.println("Consumed: " + item + " | Buffer: " + queue);
        notifyAll();
        return item;
    }
}