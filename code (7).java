import java.util.LinkedList;

public class HashTable<K, V> {
    private class Entry {
        K key;
        V value;
        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private int size = 10;
    private LinkedList<Entry>[] table;

    @SuppressWarnings("unchecked")
    public HashTable() {
        table = new LinkedList[size];
        for (int i = 0; i < size; i++) {
            table[i] = new LinkedList<>();
        }
    }

    private int hash(K key) {
        return Math.abs(key.hashCode()) % size;
    }

    public void set(K key, V value) {
        int index = hash(key);
        LinkedList<Entry> bucket = table[index];
        for (Entry entry : bucket) {
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }
        bucket.add(new Entry(key, value));
    }

    public V get(K key) {
        int index = hash(key);
        LinkedList<Entry> bucket = table[index];
        for (Entry entry : bucket) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }
        throw new RuntimeException("Key not found");
    }

    public void remove(K key) {
        int index = hash(key);
        LinkedList<Entry> bucket = table[index];
        Entry toRemove = null;
        for (Entry entry : bucket) {
            if (entry.key.equals(key)) {
                toRemove = entry;
                break;
            }
        }
        if (toRemove != null) {
            bucket.remove(toRemove);
        } else {
            throw new RuntimeException("Key not found");
        }
    }
}
