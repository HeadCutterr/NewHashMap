package Main;

import java.util.Objects;

public class NewHashMap<K, V> {

    private class Entry {
        final K key;
        V value;
        final int hash;
        Entry next;

        Entry(K key, V value, int hash) {
            this.key = key;
            this.value = value;
            this.hash = hash;
        }
    }

    private Entry[] table;
    private int size;
    private static final int DEFAULT_CAPACITY = 16;
    private static final float DEFAULT_LOAD_FACTOR = 0.75f;
    private int threshold;
    private final float loadFactor;

    public NewHashMap() {
        this(DEFAULT_CAPACITY, DEFAULT_LOAD_FACTOR);
    }

    @SuppressWarnings("unchecked")
    public NewHashMap(int initialCapacity, float loadFactor) {
        if (initialCapacity <= 0) initialCapacity = DEFAULT_CAPACITY;
        if (loadFactor <= 0) loadFactor = DEFAULT_LOAD_FACTOR;

        this.table = (Entry[]) java.lang.reflect.Array.newInstance(Entry.class, initialCapacity);
        this.loadFactor = loadFactor;
        this.threshold = (int) (table.length * loadFactor);
    }

    private int hash(Object key) {
        if (key == null) return 0;
        int h = key.hashCode();
        h ^= (h >>> 16);
        return (h & 0x7FFFFFFF) % table.length;
    }

    public V put(K key, V value) {
        int index = hash(key);
        if (table[index] == null) {
            table[index] = new Entry(key, value, index);
            size++;
            if (size >= threshold) resize();
            return null;
        }

        Entry current = table[index];
        while (current != null) {
            if (Objects.equals(current.key, key)) {
                V oldValue = current.value;
                current.value = value;
                return oldValue;
            }
            if (current.next == null) break;
            current = current.next;
        }

        Entry newEntry = new Entry(key, value, index);
        newEntry.next = table[index];
        table[index] = newEntry;
        size++;
        if (size >= threshold) resize();
        return null;
    }

    public V get(K key) {
        int index = hash(key);
        Entry current = table[index];
        while (current != null) {
            if (Objects.equals(current.key, key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    public V remove(K key) {
        int index = hash(key);
        Entry current = table[index];
        Entry prev = null;
        while (current != null) {
            if (Objects.equals(current.key, key)) {
                V removedValue = current.value;
                if (prev == null) {
                    table[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return removedValue;
            }
            prev = current;
            current = current.next;
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        Entry[] oldTable = table;
        int newCapacity = oldTable.length * 2;

        Entry[] newTable = (Entry[]) java.lang.reflect.Array.newInstance(Entry.class, newCapacity);
        table = newTable;
        threshold = (int) (newCapacity * loadFactor);

        for (Entry head : oldTable) {
            Entry current = head;
            while (current != null) {
                Entry next = current.next;
                int newIndex = current.hash % newCapacity;
                if (newTable[newIndex] == null) {
                    newTable[newIndex] = current;
                    current.next = null;
                } else {
                    current.next = newTable[newIndex];
                    newTable[newIndex] = current;
                }
                current = next;
            }
        }
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}