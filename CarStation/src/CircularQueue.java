public class CircularQueue<T> implements Queue<T> {
    private Object[] items;
    private int head;
    private int count;

    public CircularQueue(int capacity) {
        items = new Object[capacity];
        head = 0;
        count = 0;
    }

    @Override
    public void enqueue(T item) {
        if (isFull()) {
            throw new QueueFullException("the circular queue is full (capacity " + items.length + ")");
        }
        int tail = (head + count) % items.length;
        items[tail] = item;
        count++;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) {
            throw new EmptyQueueException();
        }
        T item = (T) items[head];
        items[head] = null;
        head = (head + 1) % items.length;
        count--;
        return item;
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public boolean isEmpty() {
        return count == 0;
    }

    @Override
    public boolean isFull() {
        return count == items.length;
    }
}
