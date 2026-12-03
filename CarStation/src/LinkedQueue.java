public class LinkedQueue<T> implements Queue<T> {

    private class Node {
        T value;
        Node next;

        Node(T value) {
            this.value = value;
        }
    }

    private Node first;
    private Node last;
    private int count;

    @Override
    public void enqueue(T item) {
        Node node = new Node(item);
        if (isEmpty()) {
            first = node;
        } else {
            last.next = node;
        }
        last = node;
        count++;
    }

    @Override
    public T dequeue() {
        if (isEmpty()) {
            throw new EmptyQueueException();
        }
        T item = first.value;
        first = first.next;
        if (first == null) {
            last = null;
        }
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
}
