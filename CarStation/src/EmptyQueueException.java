public class EmptyQueueException extends RuntimeException {
    public EmptyQueueException() {
        super("the queue is empty");
    }
}
