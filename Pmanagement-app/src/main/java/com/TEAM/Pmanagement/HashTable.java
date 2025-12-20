package com.TEAM.Pmanagement;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Hash Table implementasyonu - Chaining (Zincirleme) ile collision handling.
 * Hizli veri arama, ekleme ve silme islemleri icin kullanilir.
 * 
 * @param <K> Anahtar tipi
 * @param <V> Deger tipi
 */
public class HashTable<K, V> implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private static final int DEFAULT_CAPACITY = 16;
    private static final double LOAD_FACTOR_THRESHOLD = 0.75;
    
    private List<Entry<K, V>>[] buckets;
    private int size;
    private int capacity;
    
    /**
     * Anahtar-Deger cifti icin iç sınıf
     */
    private static class Entry<K, V> implements Serializable {
        private static final long serialVersionUID = 1L;
        K key;
        V value;
        
        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }
    
    /**
     * Varsayilan kapasiteyle HashTable olusturur
     */
    public HashTable() {
        this(DEFAULT_CAPACITY);
    }
    
    /**
     * Belirtilen kapasiteyle HashTable olusturur
     * @param capacity Baslangic kapasitesi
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
     * Hash fonksiyonu - Anahtar icin bucket indeksi hesaplar
     * @param key Anahtar
     * @return Bucket indeksi
     */
    private int hash(K key) {
        if (key == null) {
            return 0;
        }
        return Math.abs(key.hashCode()) % capacity;
    }
    
    /**
     * Anahtar-Deger cifti ekler veya gunceller
     * @param key Anahtar
     * @param value Deger
     */
    public void put(K key, V value) {
        if (key == null) {
            throw new IllegalArgumentException("Anahtar null olamaz!");
        }
        
        // Load factor kontrolu
        if ((double) size / capacity >= LOAD_FACTOR_THRESHOLD) {
            resize();
        }
        
        int index = hash(key);
        List<Entry<K, V>> bucket = buckets[index];
        
        // Ayni anahtar varsa guncelle
        for (Entry<K, V> entry : bucket) {
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }
        
        // Yeni entry ekle
        bucket.add(new Entry<>(key, value));
        size++;
    }
    
    /**
     * Anahtara karsilik gelen degeri dondurur
     * @param key Anahtar
     * @return Deger (bulunamazsa null)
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
     * Anahtar-Deger ciftini siler
     * @param key Silinecek anahtar
     * @return Silinen deger (bulunamazsa null)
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
     * Anahtarin tabloda olup olmadigini kontrol eder
     * @param key Anahtar
     * @return true eger anahtar varsa
     */
    public boolean containsKey(K key) {
        return get(key) != null;
    }
    
    /**
     * Degerin tabloda olup olmadigini kontrol eder
     * @param value Deger
     * @return true eger deger varsa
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
     * Tablodaki eleman sayisini dondurur
     * @return Eleman sayisi
     */
    public int size() {
        return size;
    }
    
    /**
     * Tablonun bos olup olmadigini kontrol eder
     * @return true eger tablo bos ise
     */
    public boolean isEmpty() {
        return size == 0;
    }
    
    /**
     * Tabloyu temizler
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
     * Tum anahtarlari dondurur
     * @return Anahtar listesi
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
     * Tum degerleri dondurur
     * @return Deger listesi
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
     * Tablo kapasitesini iki katina cikarir (rehashing)
     */
    @SuppressWarnings("unchecked")
    private void resize() {
        int newCapacity = capacity * 2;
        List<Entry<K, V>>[] oldBuckets = buckets;
        
        buckets = new List[newCapacity];
        capacity = newCapacity;
        size = 0;
        
        for (int i = 0; i < newCapacity; i++) {
            buckets[i] = new ArrayList<>();
        }
        
        // Eski verileri yeni tabloya aktar
        for (List<Entry<K, V>> bucket : oldBuckets) {
            for (Entry<K, V> entry : bucket) {
                put(entry.key, entry.value);
            }
        }
    }
    
    /**
     * Mevcut kapasiteyi dondurur
     * @return Kapasite
     */
    public int getCapacity() {
        return capacity;
    }
    
    /**
     * Load factor'u dondurur
     * @return Load factor
     */
    public double getLoadFactor() {
        return (double) size / capacity;
    }
    
    /**
     * Belirli bir bucket'taki eleman sayisini dondurur
     * @param index Bucket indeksi
     * @return Eleman sayisi
     */
    public int getBucketSize(int index) {
        if (index < 0 || index >= capacity) {
            return 0;
        }
        return buckets[index].size();
    }
    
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
     * Linear Probing ile Open Addressing HashTable
     */
    public static class LinearProbingHashTable<K, V> implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private K[] keys;
        private V[] values;
        private boolean[] deleted;
        private int size;
        private int capacity;
        
        @SuppressWarnings("unchecked")
        public LinearProbingHashTable() {
            this.capacity = 16;
            this.keys = (K[]) new Object[capacity];
            this.values = (V[]) new Object[capacity];
            this.deleted = new boolean[capacity];
            this.size = 0;
        }
        
        private int hash(K key) {
            return Math.abs(key.hashCode()) % capacity;
        }
        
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
        
        public V get(K key) {
            int index = hash(key);
            int startIndex = index;
            
            while (keys[index] != null || deleted[index]) {
                if (keys[index] != null && keys[index].equals(key)) {
                    return values[index];
                }
                index = (index + 1) % capacity;
                if (index == startIndex) break;
            }
            
            return null;
        }
        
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
                if (index == startIndex) break;
            }
            
            return null;
        }
        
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
        
        public boolean containsKey(K key) {
            return get(key) != null;
        }
        
        public int size() {
            return size;
        }
        
        public boolean isEmpty() {
            return size == 0;
        }
    }
    
    // ==================== DOUBLE HASHING VERSION ====================
    
    /**
     * Double Hashing ile Open Addressing HashTable
     */
    public static class DoubleHashingTable<K, V> implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private K[] keys;
        private V[] values;
        private boolean[] deleted;
        private int size;
        private int capacity;
        
        @SuppressWarnings("unchecked")
        public DoubleHashingTable() {
            this.capacity = 17; // Asal sayi
            this.keys = (K[]) new Object[capacity];
            this.values = (V[]) new Object[capacity];
            this.deleted = new boolean[capacity];
            this.size = 0;
        }
        
        private int hash1(K key) {
            return Math.abs(key.hashCode()) % capacity;
        }
        
        private int hash2(K key) {
            // Ikinci hash fonksiyonu - asla 0 donmemeli
            return 7 - (Math.abs(key.hashCode()) % 7);
        }
        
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
        
        public V get(K key) {
            int index = hash1(key);
            int step = hash2(key);
            int startIndex = index;
            
            while (keys[index] != null || deleted[index]) {
                if (keys[index] != null && keys[index].equals(key)) {
                    return values[index];
                }
                index = (index + step) % capacity;
                if (index == startIndex) break;
            }
            
            return null;
        }
        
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
                if (index == startIndex) break;
            }
            
            return null;
        }
        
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
        
        private int nextPrime(int n) {
            while (!isPrime(n)) {
                n++;
            }
            return n;
        }
        
        private boolean isPrime(int n) {
            if (n < 2) return false;
            if (n == 2) return true;
            if (n % 2 == 0) return false;
            for (int i = 3; i * i <= n; i += 2) {
                if (n % i == 0) return false;
            }
            return true;
        }
        
        public boolean containsKey(K key) {
            return get(key) != null;
        }
        
        public int size() {
            return size;
        }
        
        public boolean isEmpty() {
            return size == 0;
        }
    }
}

