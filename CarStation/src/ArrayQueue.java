public class ArrayQueue<T> implements Queue<T> {
    private Object[] items;
    private int count;

    public ArrayQueue(int startCapacity) {
        items = new Object[startCapacity];
        count = 0;
    }

    @Override
    public void enqueue(T item) {
        if (count == items.length) {
            grow();
        }
        items[count] = item;
        count++;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) {
            throw new EmptyQueueException();
        }
        T item = (T) items[0];
        for (int i = 1; i < count; i++) {
            items[i - 1] = items[i];
        }
        items[count - 1] = null;
        count--;
        return item;
    }

    private void grow() {
        Object[] bigger = new Object[items.length * 2];
        for (int i = 0; i < count; i++) {
            bigger[i] = items[i];
        }
        items = bigger;
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public boolean isEmpty() {
        return count == 0;
    }
}
