package com.TEAM.Pmanagement;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * B+ Tree implementation - For file indexing and database operations.
 * Provides O(log n) search, insert and delete operations with a balanced tree
 * structure.
 * 
 * @param <K> Key type (must be Comparable)
 * @param <V> Value type
 */
public class BTree<K extends Comparable<K>, V> implements Serializable {
    /** Serialization version UID for binary file compatibility */
    private static final long serialVersionUID = 1L;

    /** Default degree (order) for the B+ Tree */
    private static final int DEFAULT_ORDER = 4;

    /** Root node of the B+ Tree */
    private BTreeNode<K, V> root;

    /** Maximum number of children per node (tree order/degree) */
    private int order;

    /** Total number of key-value pairs stored in the tree */
    private int size;

    /**
     * B+ Tree node class.
     * Represents a single node in the B+ Tree structure.
     * Leaf nodes store actual values, internal nodes store only keys for
     * navigation.
     * 
     * @param <K> Key type (must be Comparable)
     * @param <V> Value type
     */
    public static class BTreeNode<K extends Comparable<K>, V> implements Serializable {
        /** Serialization version UID for binary file compatibility */
        private static final long serialVersionUID = 1L;

        /** List of keys stored in this node */
        List<K> keys;

        /** List of values stored in this node (only populated for leaf nodes) */
        List<V> values;

        /** List of child node references (empty for leaf nodes) */
        List<BTreeNode<K, V>> children;

        /** Reference to next leaf node for sequential access (only for leaf nodes) */
        BTreeNode<K, V> next;

        /** Flag indicating whether this node is a leaf node */
        boolean isLeaf;

        /**
         * Constructs a new B+ Tree node.
         * Initializes empty lists for keys, values, and children.
         * 
         * @param isLeaf true if this is a leaf node, false for internal node
         */
        public BTreeNode(boolean isLeaf) {
            this.keys = new ArrayList<>();
            this.values = new ArrayList<>();
            this.children = new ArrayList<>();
            this.next = null;
            this.isLeaf = isLeaf;
        }

        /**
         * Checks if this node is a leaf node.
         * 
         * @return true if this is a leaf node
         */
        public boolean isLeaf() {
            return isLeaf;
        }

        /**
         * Gets all keys stored in this node.
         * 
         * @return List of keys
         */
        public List<K> getKeys() {
            return keys;
        }

        /**
         * Gets the number of keys in this node.
         * 
         * @return Key count
         */
        public int getKeyCount() {
            return keys.size();
        }
    }

    /**
     * Creates B+ Tree with default degree
     */
    public BTree() {
        this(DEFAULT_ORDER);
    }

    /**
     * Creates B+ Tree with specified degree
     * 
     * @param order Tree degree (minimum 3)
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
     * Inserts key-value pair
     * 
     * @param key   Key
     * @param value Value
     */
    public void insert(K key, V value) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null!");
        }

        BTreeNode<K, V> leafNode = findLeafNode(key);

        // Find appropriate position and insert
        int insertIndex = findInsertIndex(leafNode.keys, key);

        // Update if same key exists
        if (insertIndex < leafNode.keys.size() && leafNode.keys.get(insertIndex).compareTo(key) == 0) {
            leafNode.values.set(insertIndex, value);
            return;
        }

        leafNode.keys.add(insertIndex, key);
        leafNode.values.add(insertIndex, value);
        size++;

        // Overflow check
        if (leafNode.keys.size() >= order) {
            splitLeaf(leafNode);
        }
    }

    /**
     * Finds value corresponding to key
     * 
     * @param key Key
     * @return Value (null if not found)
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
     * Deletes key
     * 
     * @param key Key to delete
     * @return Deleted value (null if not found)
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
     * Checks if key exists in tree
     * 
     * @param key Key
     * @return true if key exists
     */
    public boolean containsKey(K key) {
        return search(key) != null;
    }

    /**
     * Performs range search (range query)
     * 
     * @param startKey Start key
     * @param endKey   End key
     * @return Values found in range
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
     * Returns all values in sorted order
     * 
     * @return Sorted value list
     */
    public List<V> getAllValues() {
        List<V> values = new ArrayList<>();

        // Find leftmost leaf
        BTreeNode<K, V> node = root;
        while (!node.isLeaf) {
            node = node.children.get(0);
        }

        // Traverse all leaves
        while (node != null) {
            values.addAll(node.values);
            node = node.next;
        }

        return values;
    }

    /**
     * Returns all keys in sorted order
     * 
     * @return Sorted key list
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

    /**
     * Finds the appropriate leaf node for a key.
     * Starts from root and traverses down.
     * 
     * @param key Search key
     * @return Leaf node that should contain key
     */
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

    /**
     * Finds appropriate insertion index in a sorted key list using binary search.
     * 
     * @param keys List of sorted keys
     * @param key  Key to insert
     * @return Insertion index
     */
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

    /**
     * Splits a full leaf node into two nodes.
     * Promotes middle key to parent.
     * 
     * @param leaf Leaf node to split
     */
    private void splitLeaf(BTreeNode<K, V> leaf) {
        int mid = leaf.keys.size() / 2;

        BTreeNode<K, V> newLeaf = new BTreeNode<>(true);

        // Move right half to new leaf
        newLeaf.keys.addAll(leaf.keys.subList(mid, leaf.keys.size()));
        newLeaf.values.addAll(leaf.values.subList(mid, leaf.values.size()));

        // Update leaf link
        newLeaf.next = leaf.next;
        leaf.next = newLeaf;

        // Clear left leaf
        leaf.keys.subList(mid, leaf.keys.size()).clear();
        leaf.values.subList(mid, leaf.values.size()).clear();

        // Promote to parent node
        K promoteKey = newLeaf.keys.get(0);

        if (leaf == root) {
            // Create new root
            BTreeNode<K, V> newRoot = new BTreeNode<>(false);
            newRoot.keys.add(promoteKey);
            newRoot.children.add(leaf);
            newRoot.children.add(newLeaf);
            root = newRoot;
        } else {
            insertIntoParent(leaf, promoteKey, newLeaf);
        }
    }

    /**
     * Inserts a key and child into a parent (internal) node.
     * Handles splitting if parent becomes full.
     * 
     * @param leftChild  Left child node
     * @param key        Key to promote
     * @param rightChild Right child node (newly created)
     */
    private void insertIntoParent(BTreeNode<K, V> leftChild, K key, BTreeNode<K, V> rightChild) {
        BTreeNode<K, V> parent = findParent(root, leftChild);

        if (parent == null) {
            // Create new root
            BTreeNode<K, V> newRoot = new BTreeNode<>(false);
            newRoot.keys.add(key);
            newRoot.children.add(leftChild);
            newRoot.children.add(rightChild);
            root = newRoot;
            return;
        }

        // Insert at appropriate position
        int insertIndex = findInsertIndex(parent.keys, key);
        parent.keys.add(insertIndex, key);
        parent.children.add(insertIndex + 1, rightChild);

        // Overflow check
        if (parent.keys.size() >= order) {
            splitInternal(parent);
        }
    }

    /**
     * Splits a full internal node into two nodes.
     * Promotes middle key to parent.
     * 
     * @param node Internal node to split
     */
    private void splitInternal(BTreeNode<K, V> node) {
        int mid = node.keys.size() / 2;
        K promoteKey = node.keys.get(mid);

        BTreeNode<K, V> newNode = new BTreeNode<>(false);

        // Move right half to new node
        newNode.keys.addAll(node.keys.subList(mid + 1, node.keys.size()));
        newNode.children.addAll(node.children.subList(mid + 1, node.children.size()));

        // Clear left node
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

    /**
     * Finds the parent node of a given child node.
     * 
     * @param current Current node in recursion
     * @param child   Child node to find parent for
     * @return Parent node (null if not found)
     */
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
     * Returns number of elements in tree
     * 
     * @return Element count
     */
    public int size() {
        return size;
    }

    /**
     * Checks if tree is empty
     * 
     * @return true if tree is empty
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Clears the tree
     */
    public void clear() {
        root = new BTreeNode<>(true);
        size = 0;
    }

    /**
     * Returns tree height
     * 
     * @return Tree height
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
     * Returns tree degree
     * 
     * @return Degree
     */
    public int getOrder() {
        return order;
    }

    /**
     * Returns root node
     * 
     * @return Root node
     */
    public BTreeNode<K, V> getRoot() {
        return root;
    }

    /**
     * Returns minimum key
     * 
     * @return Minimum key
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
     * Returns maximum key
     * 
     * @return Maximum key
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
     * Prints tree as text
     * 
     * @return Tree representation
     */
    public String printTree() {
        StringBuilder sb = new StringBuilder();
        sb.append("B+ Tree (Order: ").append(order).append(", Size: ").append(size).append(")\n");
        printTreeHelper(root, "", sb);
        return sb.toString();
    }

    private void printTreeHelper(BTreeNode<K, V> node, String prefix, StringBuilder sb) {
        if (node == null)
            return;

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
