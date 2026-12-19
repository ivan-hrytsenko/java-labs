package buffer;

public class RingBuffer {
    private final String[] items;
    private int head = 0;
    private int tail = 0;

    public RingBuffer(int capacity) {
        items = new String[capacity + 1];
    }

    public synchronized void put(String item) throws InterruptedException {
        while (next(tail) == head) {
            wait();
        }
        items[tail] = item;
        tail = next(tail);
        notifyAll();
    }

    public synchronized String take() throws InterruptedException {
        while (head == tail) {
            wait();
        }
        String item = items[head];
        head = next(head);
        notifyAll();
        return item;
    }

    private int next(int index) {
        return (index + 1) % items.length;
    }
}