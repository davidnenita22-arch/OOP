public class QueueDemo {

    public static void main(String[] args) {
        Queue<Integer> circular = new CircularQueue<>(3);
        Queue<String> linked = new LinkedQueue<>();
        Queue<Integer> array = new ArrayQueue<>(2);

        System.out.println("--- CircularQueue<Integer> (capacity 3) ---");
        circular.enqueue(1);
        circular.enqueue(2);
        circular.enqueue(3);
        System.out.println("full: " + circular.isFull());
        try {
            circular.enqueue(4);
        } catch (QueueFullException e) {
            System.out.println("enqueue(4): " + e.getMessage());
        }
        System.out.println("dequeue: " + circular.dequeue());
        circular.enqueue(4);
        while (!circular.isEmpty()) {
            System.out.println("dequeue: " + circular.dequeue());
        }

        System.out.println("--- LinkedQueue<String> ---");
        linked.enqueue("first");
        linked.enqueue("second");
        linked.enqueue("third");
        System.out.println("size: " + linked.size());
        while (!linked.isEmpty()) {
            System.out.println("dequeue: " + linked.dequeue());
        }
        try {
            linked.dequeue();
        } catch (EmptyQueueException e) {
            System.out.println("dequeue on empty: " + e.getMessage());
        }

        System.out.println("--- ArrayQueue<Integer> (starts with 2, grows) ---");
        for (int i = 10; i <= 50; i += 10) {
            array.enqueue(i);
        }
        System.out.println("size: " + array.size() + ", full: " + array.isFull());
        while (!array.isEmpty()) {
            System.out.println("dequeue: " + array.dequeue());
        }
    }
}
