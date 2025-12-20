package com.TEAM.Pmanagement;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * B+ Tree implementasyonu - Dosya indeksleme ve veritabani islemleri icin.
 * Dengeli bir agac yapisi ile O(log n) arama, ekleme ve silme islemleri saglar.
 * 
 * @param <K> Anahtar tipi (Comparable olmali)
 * @param <V> Deger tipi
 */
public class BTree<K extends Comparable<K>, V> implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private static final int DEFAULT_ORDER = 4; // Varsayilan derece
    
    private BTreeNode<K, V> root;
    private int order; // Maksimum cocuk sayisi
    private int size;
    
    /**
     * B+ Tree dugum sinifi
     */
    public static class BTreeNode<K extends Comparable<K>, V> implements Serializable {
        private static final long serialVersionUID = 1L;
        
        List<K> keys;
        List<V> values; // Sadece yaprak dugumler icin
        List<BTreeNode<K, V>> children;
        BTreeNode<K, V> next; // Yaprak dugumlerin baglantisi
        boolean isLeaf;
        
        public BTreeNode(boolean isLeaf) {
            this.keys = new ArrayList<>();
            this.values = new ArrayList<>();
            this.children = new ArrayList<>();
            this.next = null;
            this.isLeaf = isLeaf;
        }
        
        public boolean isLeaf() { return isLeaf; }
        public List<K> getKeys() { return keys; }
        public int getKeyCount() { return keys.size(); }
    }
    
    /**
     * Varsayilan dereceli B+ Tree olusturur
     */
    public BTree() {
        this(DEFAULT_ORDER);
    }
    
    /**
     * Belirtilen dereceli B+ Tree olusturur
     * @param order Agac derecesi (minimum 3)
     */
    public BTree(int order) {
        if (order < 3) {
            order = 3;
        }
        this.order = order;
        this.root = new BTreeNode<>(true);
        this.size = 0;
    }
    
    /**
     * Anahtar-Deger cifti ekler
     * @param key Anahtar
     * @param value Deger
     */
    public void insert(K key, V value) {
        if (key == null) {
            throw new IllegalArgumentException("Anahtar null olamaz!");
        }
        
        BTreeNode<K, V> leafNode = findLeafNode(key);
        
        // Uygun pozisyonu bul ve ekle
        int insertIndex = findInsertIndex(leafNode.keys, key);
        
        // Ayni anahtar varsa guncelle
        if (insertIndex < leafNode.keys.size() && leafNode.keys.get(insertIndex).compareTo(key) == 0) {
            leafNode.values.set(insertIndex, value);
            return;
        }
        
        leafNode.keys.add(insertIndex, key);
        leafNode.values.add(insertIndex, value);
        size++;
        
        // Taşma kontrolu
        if (leafNode.keys.size() >= order) {
            splitLeaf(leafNode);
        }
    }
    
    /**
     * Anahtara karsilik gelen degeri bulur
     * @param key Anahtar
     * @return Deger (bulunamazsa null)
     */
    public V search(K key) {
        if (key == null || root == null) {
            return null;
        }
        
        BTreeNode<K, V> leafNode = findLeafNode(key);
        
        for (int i = 0; i < leafNode.keys.size(); i++) {
            if (leafNode.keys.get(i).compareTo(key) == 0) {
                return leafNode.values.get(i);
            }
        }
        
        return null;
    }
    
    /**
     * Anahtari siler
     * @param key Silinecek anahtar
     * @return Silinen deger (bulunamazsa null)
     */
    public V delete(K key) {
        if (key == null || root == null) {
            return null;
        }
        
        BTreeNode<K, V> leafNode = findLeafNode(key);
        
        for (int i = 0; i < leafNode.keys.size(); i++) {
            if (leafNode.keys.get(i).compareTo(key) == 0) {
                V value = leafNode.values.get(i);
                leafNode.keys.remove(i);
                leafNode.values.remove(i);
                size--;
                return value;
            }
        }
        
        return null;
    }
    
    /**
     * Anahtarin agacta olup olmadigini kontrol eder
     * @param key Anahtar
     * @return true eger anahtar varsa
     */
    public boolean containsKey(K key) {
        return search(key) != null;
    }
    
    /**
     * Belirli bir aralikta arama yapar (range query)
     * @param startKey Baslangic anahtari
     * @param endKey Bitis anahtari
     * @return Aralikta bulunan degerler
     */
    public List<V> rangeSearch(K startKey, K endKey) {
        List<V> result = new ArrayList<>();
        
        if (startKey == null || endKey == null) {
            return result;
        }
        
        BTreeNode<K, V> leafNode = findLeafNode(startKey);
        
        while (leafNode != null) {
            for (int i = 0; i < leafNode.keys.size(); i++) {
                K currentKey = leafNode.keys.get(i);
                if (currentKey.compareTo(startKey) >= 0 && currentKey.compareTo(endKey) <= 0) {
                    result.add(leafNode.values.get(i));
                }
                if (currentKey.compareTo(endKey) > 0) {
                    return result;
                }
            }
            leafNode = leafNode.next;
        }
        
        return result;
    }
    
    /**
     * Tum degerlerini sirali olarak dondurur
     * @return Sirali deger listesi
     */
    public List<V> getAllValues() {
        List<V> values = new ArrayList<>();
        
        // En soldaki yapragi bul
        BTreeNode<K, V> node = root;
        while (!node.isLeaf) {
            node = node.children.get(0);
        }
        
        // Tum yapraklari gez
        while (node != null) {
            values.addAll(node.values);
            node = node.next;
        }
        
        return values;
    }
    
    /**
     * Tum anahtarlari sirali olarak dondurur
     * @return Sirali anahtar listesi
     */
    public List<K> getAllKeys() {
        List<K> keys = new ArrayList<>();
        
        BTreeNode<K, V> node = root;
        while (!node.isLeaf) {
            node = node.children.get(0);
        }
        
        while (node != null) {
            keys.addAll(node.keys);
            node = node.next;
        }
        
        return keys;
    }
    
    // Anahtar icin uygun yaprak dugumu bulur
    private BTreeNode<K, V> findLeafNode(K key) {
        BTreeNode<K, V> current = root;
        
        while (!current.isLeaf) {
            int i = 0;
            while (i < current.keys.size() && key.compareTo(current.keys.get(i)) >= 0) {
                i++;
            }
            current = current.children.get(i);
        }
        
        return current;
    }
    
    // Ekleme pozisyonunu bulur (binary search)
    private int findInsertIndex(List<K> keys, K key) {
        int left = 0;
        int right = keys.size();
        
        while (left < right) {
            int mid = (left + right) / 2;
            if (keys.get(mid).compareTo(key) < 0) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        
        return left;
    }
    
    // Yaprak dugumu boler
    private void splitLeaf(BTreeNode<K, V> leaf) {
        int mid = leaf.keys.size() / 2;
        
        BTreeNode<K, V> newLeaf = new BTreeNode<>(true);
        
        // Sag yarisi yeni yapraga tasi
        newLeaf.keys.addAll(leaf.keys.subList(mid, leaf.keys.size()));
        newLeaf.values.addAll(leaf.values.subList(mid, leaf.values.size()));
        
        // Yaprak baglantisini guncelle
        newLeaf.next = leaf.next;
        leaf.next = newLeaf;
        
        // Sol yapragi temizle
        leaf.keys.subList(mid, leaf.keys.size()).clear();
        leaf.values.subList(mid, leaf.values.size()).clear();
        
        // Ust dugume yukselt
        K promoteKey = newLeaf.keys.get(0);
        
        if (leaf == root) {
            // Yeni kok olustur
            BTreeNode<K, V> newRoot = new BTreeNode<>(false);
            newRoot.keys.add(promoteKey);
            newRoot.children.add(leaf);
            newRoot.children.add(newLeaf);
            root = newRoot;
        } else {
            insertIntoParent(leaf, promoteKey, newLeaf);
        }
    }
    
    // Ust dugume anahtar ekler
    private void insertIntoParent(BTreeNode<K, V> leftChild, K key, BTreeNode<K, V> rightChild) {
        BTreeNode<K, V> parent = findParent(root, leftChild);
        
        if (parent == null) {
            // Yeni kok olustur
            BTreeNode<K, V> newRoot = new BTreeNode<>(false);
            newRoot.keys.add(key);
            newRoot.children.add(leftChild);
            newRoot.children.add(rightChild);
            root = newRoot;
            return;
        }
        
        // Uygun pozisyona ekle
        int insertIndex = findInsertIndex(parent.keys, key);
        parent.keys.add(insertIndex, key);
        parent.children.add(insertIndex + 1, rightChild);
        
        // Taşma kontrolu
        if (parent.keys.size() >= order) {
            splitInternal(parent);
        }
    }
    
    // Ic dugumu boler
    private void splitInternal(BTreeNode<K, V> node) {
        int mid = node.keys.size() / 2;
        K promoteKey = node.keys.get(mid);
        
        BTreeNode<K, V> newNode = new BTreeNode<>(false);
        
        // Sag yarisi yeni dugume tasi
        newNode.keys.addAll(node.keys.subList(mid + 1, node.keys.size()));
        newNode.children.addAll(node.children.subList(mid + 1, node.children.size()));
        
        // Sol dugumu temizle
        node.keys.subList(mid, node.keys.size()).clear();
        node.children.subList(mid + 1, node.children.size()).clear();
        
        if (node == root) {
            BTreeNode<K, V> newRoot = new BTreeNode<>(false);
            newRoot.keys.add(promoteKey);
            newRoot.children.add(node);
            newRoot.children.add(newNode);
            root = newRoot;
        } else {
            insertIntoParent(node, promoteKey, newNode);
        }
    }
    
    // Dugumun ebeveynini bulur
    private BTreeNode<K, V> findParent(BTreeNode<K, V> current, BTreeNode<K, V> child) {
        if (current.isLeaf || current == child) {
            return null;
        }
        
        for (BTreeNode<K, V> c : current.children) {
            if (c == child) {
                return current;
            }
            BTreeNode<K, V> parent = findParent(c, child);
            if (parent != null) {
                return parent;
            }
        }
        
        return null;
    }
    
    /**
     * Agactaki eleman sayisini dondurur
     * @return Eleman sayisi
     */
    public int size() {
        return size;
    }
    
    /**
     * Agacin bos olup olmadigini kontrol eder
     * @return true eger agac bos ise
     */
    public boolean isEmpty() {
        return size == 0;
    }
    
    /**
     * Agaci temizler
     */
    public void clear() {
        root = new BTreeNode<>(true);
        size = 0;
    }
    
    /**
     * Agac yuksekligini dondurur
     * @return Agac yuksekligi
     */
    public int getHeight() {
        int height = 0;
        BTreeNode<K, V> node = root;
        while (node != null) {
            height++;
            if (node.isLeaf || node.children.isEmpty()) {
                break;
            }
            node = node.children.get(0);
        }
        return height;
    }
    
    /**
     * Agacin derecesini dondurur
     * @return Derece
     */
    public int getOrder() {
        return order;
    }
    
    /**
     * Kok dugumu dondurur
     * @return Kok dugum
     */
    public BTreeNode<K, V> getRoot() {
        return root;
    }
    
    /**
     * En kucuk anahtari dondurur
     * @return En kucuk anahtar
     */
    public K getMinKey() {
        if (isEmpty()) {
            return null;
        }
        
        BTreeNode<K, V> node = root;
        while (!node.isLeaf) {
            node = node.children.get(0);
        }
        
        return node.keys.isEmpty() ? null : node.keys.get(0);
    }
    
    /**
     * En buyuk anahtari dondurur
     * @return En buyuk anahtar
     */
    public K getMaxKey() {
        if (isEmpty()) {
            return null;
        }
        
        BTreeNode<K, V> node = root;
        while (!node.isLeaf) {
            node = node.children.get(node.children.size() - 1);
        }
        
        return node.keys.isEmpty() ? null : node.keys.get(node.keys.size() - 1);
    }
    
    /**
     * Agaci metin olarak yazdirir
     * @return Agac gosterimi
     */
    public String printTree() {
        StringBuilder sb = new StringBuilder();
        sb.append("B+ Tree (Order: ").append(order).append(", Size: ").append(size).append(")\n");
        printTreeHelper(root, "", sb);
        return sb.toString();
    }
    
    private void printTreeHelper(BTreeNode<K, V> node, String prefix, StringBuilder sb) {
        if (node == null) return;
        
        sb.append(prefix);
        sb.append(node.isLeaf ? "L: " : "I: ");
        sb.append(node.keys).append("\n");
        
        if (!node.isLeaf) {
            for (int i = 0; i < node.children.size(); i++) {
                printTreeHelper(node.children.get(i), prefix + "  ", sb);
            }
        }
    }
    
    @Override
    public String toString() {
        return "BTree{order=" + order + ", size=" + size + ", height=" + getHeight() + "}";
    }
}
