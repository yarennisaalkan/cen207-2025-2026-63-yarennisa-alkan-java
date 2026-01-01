/**
 * @file HashTable.java
 * @brief Hash table data structure implementation.
 */
package com.TEAM.Pmanagement;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Hash Table implementation - Collision handling with Chaining.
 * Used for fast data search, insertion and deletion operations.
 * 
 * @param <K> Key type
 * @param <V> Value type
 */
public class HashTable<K, V> implements Serializable {
    /** Serialization version UID */
    private static final long serialVersionUID = 1L;

    /** Default initial capacity of the hash table */
    private static final int DEFAULT_CAPACITY = 16;
    /** Load factor threshold for resizing */
    private static final double LOAD_FACTOR_THRESHOLD = 0.75;

    /** Array of buckets containing key-value entries */
    private List<Entry<K, V>>[] buckets;
    /** Number of entries in the hash table */
    private int size;
    /** Current capacity of the hash table */
    private int capacity;

    /**
     * Inner class for Key-Value pair.
     * Stores a key-value mapping in the hash table.
     * 
     * @param <K> Key type
     * @param <V> Value type
     */
    private static class Entry<K, V> implements Serializable {
        /** Serialization version UID */
        private static final long serialVersionUID = 1L;
        /** Key of the entry */
        K key;
        /** Value of the entry */
        V value;

        /**
         * Key-Value pair constructor.
         * 
         * @param key   Key
         * @param value Value
         */
        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    /**
     * Creates HashTable with default capacity
     */
    public HashTable() {
        this(DEFAULT_CAPACITY);
    }

    /**
     * Creates HashTable with specified capacity
     * 
     * @param capacity Initial capacity
     */
    @SuppressWarnings("unchecked")
    public HashTable(int capacity) {
        this.capacity = capacity;
        this.buckets = new List[capacity];
        this.size = 0;

        for (int i = 0; i < capacity; i++) {
            buckets[i] = new ArrayList<>();
        }
    }

    /**
     * Hash function - Calculates bucket index for key
     * 
     * @param key Key
     * @return Bucket index
     */
    private int hash(K key) {
        if (key == null) {
            return 0;
        }
        return Math.abs(key.hashCode()) % capacity;
    }

    /**
     * Adds or updates Key-Value pair
     * 
     * @param key   Key
     * @param value Value
     */
    public void put(K key, V value) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null!");
        }

        // Load factor check - resize if threshold is exceeded to maintain O(1) average
        // time
        if ((double) size / capacity >= LOAD_FACTOR_THRESHOLD) {
            resize();
        }

        int index = hash(key);
        List<Entry<K, V>> bucket = buckets[index];

        // Collision handling: Chaining - traverse the bucket to update or add
        for (Entry<K, V> entry : bucket) {
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }

        // Add new entry if key not already present in the bucket
        bucket.add(new Entry<>(key, value));
        size++;
    }

    /**
     * Returns value corresponding to key
     * 
     * @param key Key
     * @return Value (null if not found)
     */
    public V get(K key) {
        if (key == null) {
            return null;
        }

        int index = hash(key);
        List<Entry<K, V>> bucket = buckets[index];

        for (Entry<K, V> entry : bucket) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }

        return null;
    }

    /**
     * Removes Key-Value pair
     * 
     * @param key Key to remove
     * @return Removed value (null if not found)
     */
    public V remove(K key) {
        if (key == null) {
            return null;
        }

        int index = hash(key);
        List<Entry<K, V>> bucket = buckets[index];

        for (int i = 0; i < bucket.size(); i++) {
            Entry<K, V> entry = bucket.get(i);
            if (entry.key.equals(key)) {
                bucket.remove(i);
                size--;
                return entry.value;
            }
        }

        return null;
    }

    /**
     * Checks if key exists in table
     * 
     * @param key Key
     * @return true if key exists
     */
    public boolean containsKey(K key) {
        return get(key) != null;
    }

    /**
     * Checks if value exists in table
     * 
     * @param value Value
     * @return true if value exists
     */
    public boolean containsValue(V value) {
        for (List<Entry<K, V>> bucket : buckets) {
            for (Entry<K, V> entry : bucket) {
                if (entry.value.equals(value)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Returns number of elements in table
     * 
     * @return Element count
     */
    public int size() {
        return size;
    }

    /**
     * Checks if table is empty
     * 
     * @return true if table is empty
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Clears table
     */
    @SuppressWarnings("unchecked")
    public void clear() {
        buckets = new List[capacity];
        for (int i = 0; i < capacity; i++) {
            buckets[i] = new ArrayList<>();
        }
        size = 0;
    }

    /**
     * Returns all keys
     * 
     * @return Key list
     */
    public List<K> keys() {
        List<K> keyList = new ArrayList<>();
        for (List<Entry<K, V>> bucket : buckets) {
            for (Entry<K, V> entry : bucket) {
                keyList.add(entry.key);
            }
        }
        return keyList;
    }

    /**
     * Returns all values
     * 
     * @return Value list
     */
    public List<V> values() {
        List<V> valueList = new ArrayList<>();
        for (List<Entry<K, V>> bucket : buckets) {
            for (Entry<K, V> entry : bucket) {
                valueList.add(entry.value);
            }
        }
        return valueList;
    }

    /**
     * Doubles table capacity (rehashing)
     */
    @SuppressWarnings("unchecked")
    private void resize() {
        int newCapacity = capacity * 2;
        List<Entry<K, V>>[] oldBuckets = buckets;

        // Create a larger bucket array
        buckets = new List[newCapacity];
        capacity = newCapacity;
        size = 0;

        for (int i = 0; i < newCapacity; i++) {
            buckets[i] = new ArrayList<>();
        }

        // Rehash all entries into the new, larger bucket array
        for (List<Entry<K, V>> bucket : oldBuckets) {
            for (Entry<K, V> entry : bucket) {
                put(entry.key, entry.value);
            }
        }
    }

    /**
     * Returns current capacity
     * 
     * @return Capacity
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * Returns load factor
     * 
     * @return Load factor
     */
    public double getLoadFactor() {
        return (double) size / capacity;
    }

    /**
     * Returns number of elements in specific bucket
     * 
     * @param index Bucket index
     * @return Element count
     */
    public int getBucketSize(int index) {
        if (index < 0 || index >= capacity) {
            return 0;
        }
        return buckets[index].size();
    }

    /**
     * Returns string representation.
     * 
     * @return String representation.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("HashTable{size=").append(size).append(", capacity=").append(capacity).append("}\n");
        for (int i = 0; i < capacity; i++) {
            if (!buckets[i].isEmpty()) {
                sb.append("  [").append(i).append("]: ");
                for (Entry<K, V> entry : buckets[i]) {
                    sb.append(entry.key).append("=").append(entry.value).append(", ");
                }
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    // ==================== LINEAR PROBING VERSION ====================

    /**
     * Open Addressing HashTable with Linear Probing
     */
    /**
     * Open Addressing HashTable with Linear Probing.
     * Uses linear probing for collision resolution.
     * 
     * @param <K> Key type
     * @param <V> Value type
     */
    public static class LinearProbingHashTable<K, V> implements Serializable {
        /** Serialization version UID */
        private static final long serialVersionUID = 1L;

        /** Array to store keys */
        private K[] keys;
        /** Array to store values */
        private V[] values;
        /** Array to track deleted slots */
        private boolean[] deleted;
        /** Number of elements in the table */
        private int size;
        /** Current capacity of the table */
        private int capacity;

        /**
         * Creates a new LinearProbingHashTable with default capacity of 16.
         */
        @SuppressWarnings("unchecked")
        public LinearProbingHashTable() {
            this.capacity = 16;
            this.keys = (K[]) new Object[capacity];
            this.values = (V[]) new Object[capacity];
            this.deleted = new boolean[capacity];
            this.size = 0;
        }

        /**
         * Computes hash index for the given key.
         * 
         * @param key Key to hash
         * @return Hash index
         */
        private int hash(K key) {
            return Math.abs(key.hashCode()) % capacity;
        }

        /**
         * Inserts a key-value pair using linear probing.
         * Resizes if load factor exceeds 0.5.
         * 
         * @param key   Key to insert
         * @param value Value to map
         */
        public void put(K key, V value) {
            if ((double) size / capacity >= 0.5) {
                resize();
            }

            int index = hash(key);
            int startIndex = index;

            while (keys[index] != null && !keys[index].equals(key)) {
                index = (index + 1) % capacity;
                if (index == startIndex) {
                    resize();
                    put(key, value);
                    return;
                }
            }

            if (keys[index] == null) {
                size++;
            }
            keys[index] = key;
            values[index] = value;
            deleted[index] = false;
        }

        /**
         * Retrieves a value by key using linear probing.
         * 
         * @param key Key to search
         * @return Value if found, null otherwise
         */
        public V get(K key) {
            int index = hash(key);
            int startIndex = index;

            while (keys[index] != null || deleted[index]) {
                if (keys[index] != null && keys[index].equals(key)) {
                    return values[index];
                }
                index = (index + 1) % capacity;
                if (index == startIndex)
                    break;
            }

            return null;
        }

        /**
         * Removes a key-value pair from the table.
         * Marks the slot as deleted for proper probing.
         * 
         * @param key Key to remove
         * @return Removed value, or null if not found
         */
        public V remove(K key) {
            int index = hash(key);
            int startIndex = index;

            while (keys[index] != null || deleted[index]) {
                if (keys[index] != null && keys[index].equals(key)) {
                    V value = values[index];
                    keys[index] = null;
                    values[index] = null;
                    deleted[index] = true;
                    size--;
                    return value;
                }
                index = (index + 1) % capacity;
                if (index == startIndex)
                    break;
            }

            return null;
        }

        /**
         * Resizes the hash table by doubling its capacity.
         * Rehashes all existing elements.
         */
        @SuppressWarnings("unchecked")
        private void resize() {
            K[] oldKeys = keys;
            V[] oldValues = values;

            capacity *= 2;
            keys = (K[]) new Object[capacity];
            values = (V[]) new Object[capacity];
            deleted = new boolean[capacity];
            size = 0;

            for (int i = 0; i < oldKeys.length; i++) {
                if (oldKeys[i] != null) {
                    put(oldKeys[i], oldValues[i]);
                }
            }
        }

        /**
         * Checks if the table contains the given key.
         * 
         * @param key Key to check
         * @return true if key exists
         */
        public boolean containsKey(K key) {
            return get(key) != null;
        }

        /**
         * Returns the number of elements in the table.
         * 
         * @return Element count
         */
        public int size() {
            return size;
        }

        /**
         * Checks if the table is empty.
         * 
         * @return true if table is empty
         */
        public boolean isEmpty() {
            return size == 0;
        }
    }

    // ==================== DOUBLE HASHING VERSION ====================

    /**
     * Open Addressing HashTable with Double Hashing.
     * Uses two hash functions for better distribution and fewer collisions.
     * 
     * @param <K> Key type
     * @param <V> Value type
     */
    public static class DoubleHashingTable<K, V> implements Serializable {
        /** Serialization version UID */
        private static final long serialVersionUID = 1L;

        /** Array to store keys */
        private K[] keys;
        /** Array to store values */
        private V[] values;
        /** Array to track deleted slots */
        private boolean[] deleted;
        /** Number of elements in the table */
        private int size;
        /** Current capacity of the table (always prime) */
        private int capacity;

        /**
         * Creates a new DoubleHashingTable with initial capacity of 17 (prime).
         */
        @SuppressWarnings("unchecked")
        public DoubleHashingTable() {
            this.capacity = 17; // Prime number
            this.keys = (K[]) new Object[capacity];
            this.values = (V[]) new Object[capacity];
            this.deleted = new boolean[capacity];
            this.size = 0;
        }

        /**
         * Primary hash function.
         * 
         * @param key Key
         * @return Primary index
         */
        private int hash1(K key) {
            return Math.abs(key.hashCode()) % capacity;
        }

        /**
         * Secondary hash function for double hashing.
         * Step size calculation.
         * 
         * @param key Key
         * @return Step size (non-zero)
         */
        private int hash2(K key) {
            // Second hash function - should never return 0
            return 7 - (Math.abs(key.hashCode()) % 7);
        }

        /**
         * Inserts a key-value pair using double hashing.
         * 
         * @param key   Key
         * @param value Value
         */
        public void put(K key, V value) {
            if ((double) size / capacity >= 0.5) {
                resize();
            }

            int index = hash1(key);
            int step = hash2(key);
            int startIndex = index;

            while (keys[index] != null && !keys[index].equals(key)) {
                index = (index + step) % capacity;
                if (index == startIndex) {
                    resize();
                    put(key, value);
                    return;
                }
            }

            if (keys[index] == null) {
                size++;
            }
            keys[index] = key;
            values[index] = value;
            deleted[index] = false;
        }

        /**
         * Retrieves a value using double hashing.
         * 
         * @param key Key
         * @return Value if found, null otherwise
         */
        public V get(K key) {
            int index = hash1(key);
            int step = hash2(key);
            int startIndex = index;

            while (keys[index] != null || deleted[index]) {
                if (keys[index] != null && keys[index].equals(key)) {
                    return values[index];
                }
                index = (index + step) % capacity;
                if (index == startIndex)
                    break;
            }

            return null;
        }

        /**
         * Removes a key-value pair from the table.
         * Uses double hashing for probing.
         * 
         * @param key Key to remove
         * @return Removed value, or null if not found
         */
        public V remove(K key) {
            int index = hash1(key);
            int step = hash2(key);
            int startIndex = index;

            while (keys[index] != null || deleted[index]) {
                if (keys[index] != null && keys[index].equals(key)) {
                    V value = values[index];
                    keys[index] = null;
                    values[index] = null;
                    deleted[index] = true;
                    size--;
                    return value;
                }
                index = (index + step) % capacity;
                if (index == startIndex)
                    break;
            }

            return null;
        }

        /**
         * Resizes the hash table to the next prime capacity.
         * Rehashes all existing elements.
         */
        @SuppressWarnings("unchecked")
        private void resize() {
            K[] oldKeys = keys;
            V[] oldValues = values;

            capacity = nextPrime(capacity * 2);
            keys = (K[]) new Object[capacity];
            values = (V[]) new Object[capacity];
            deleted = new boolean[capacity];
            size = 0;

            for (int i = 0; i < oldKeys.length; i++) {
                if (oldKeys[i] != null) {
                    put(oldKeys[i], oldValues[i]);
                }
            }
        }

        /**
         * Finds the next prime number greater than or equal to n.
         * 
         * @param n Starting number
         * @return Next prime number
         */
        private int nextPrime(int n) {
            while (!isPrime(n)) {
                n++;
            }
            return n;
        }

        /**
         * Checks if a number is prime.
         * 
         * @param n Number to check
         * @return true if n is prime
         */
        private boolean isPrime(int n) {
            if (n < 2)
                return false;
            if (n == 2)
                return true;
            if (n % 2 == 0)
                return false;
            for (int i = 3; i * i <= n; i += 2) {
                if (n % i == 0)
                    return false;
            }
            return true;
        }

        /**
         * Checks if the table contains the given key.
         * 
         * @param key Key to check
         * @return true if key exists
         */
        public boolean containsKey(K key) {
            return get(key) != null;
        }

        /**
         * Returns the number of elements in the table.
         * 
         * @return Element count
         */
        public int size() {
            return size;
        }

        /**
         * Checks if the table is empty.
         * 
         * @return true if table is empty
         */
        public boolean isEmpty() {
            return size == 0;
        }
    }
}
