import java.util.LinkedList;

public class Queue<T> {
    private LinkedList<T> items = new LinkedList<>();

    public void enqueue(T item) {
        items.addLast(item);
    }

    public T dequeue() {
        if (isEmpty()) throw new RuntimeException("Queue is empty");
        return items.removeFirst();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}
