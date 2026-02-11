import java.util.LinkedList;

public class Deque<T> {
    private LinkedList<T> items = new LinkedList<>();

    public void addFront(T item) {
        items.addFirst(item);
    }

    public void addRear(T item) {
        items.addLast(item);
    }

    public T removeFront() {
        if (isEmpty()) throw new RuntimeException("Deque is empty");
        return items.removeFirst();
    }

    public T removeRear() {
        if (isEmpty()) throw new RuntimeException("Deque is empty");
        return items.removeLast();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public int size() {
        return items.size();
    }
}
