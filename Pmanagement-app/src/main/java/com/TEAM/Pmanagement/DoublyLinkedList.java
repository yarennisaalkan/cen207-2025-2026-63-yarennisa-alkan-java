/**
 * @file DoublyLinkedList.java
 * @brief Doubly linked list data structure implementation.
 */
package com.TEAM.Pmanagement;

import java.io.Serializable;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Doubly linked list implementation.
 * Each node holds references to previous and next nodes.
 * 
 * @param <T> Generic type parameter
 */
public class DoublyLinkedList<T> implements Serializable, Iterable<T> {
    /** Serialization version UID */
    private static final long serialVersionUID = 1L;

    /** Head (first node) of the list */
    private Node<T> head;
    /** Tail (last node) of the list */
    private Node<T> tail;
    /** Number of elements in the list */
    private int size;

    /**
     * Constructs an empty doubly linked list.
     */
    public DoublyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    /**
     * Add element to list (Adds to end)
     * 
     * @param data Data to add
     */
    public void add(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            // First node in the list becomes both head and tail
            head = tail = newNode;
        } else {
            // Link new node after the current tail
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }

    /**
     * Adds element to the beginning of the list
     * 
     * @param data Data to add
     */
    public void addFirst(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            // Empty list case
            head = tail = newNode;
        } else {
            // Link new node before the current head
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }

    /**
     * Adds element at a specific index
     * 
     * @param index Index
     * @param data  Data to add
     */
    public void addAt(int index, T data) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }

        if (index == 0) {
            addFirst(data);
        } else if (index == size) {
            add(data);
        } else {
            Node<T> current = getNodeAt(index);
            Node<T> newNode = new Node<>(data);
            newNode.prev = current.prev;
            newNode.next = current;
            current.prev.next = newNode;
            current.prev = newNode;
            size++;
        }
    }

    /**
     * Remove element from list
     * 
     * @param data Data to remove
     * @return true if successful
     */
    public boolean remove(T data) {
        Node<T> current = head;
        while (current != null) {
            if (current.data.equals(data)) {
                // Adjust pointers of adjacent nodes to bypass the current node
                if (current.prev != null)
                    current.prev.next = current.next;
                else
                    head = current.next; // If deleting from beginning

                if (current.next != null)
                    current.next.prev = current.prev;
                else
                    tail = current.prev; // If deleting from end

                size--;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    /**
     * Removes element from beginning
     * 
     * @return Removed element
     */
    public T removeFirst() {
        if (head == null) {
            throw new NoSuchElementException("List is empty!");
        }
        T data = head.data;
        head = head.next;
        if (head != null) {
            head.prev = null;
        } else {
            tail = null;
        }
        size--;
        return data;
    }

    /**
     * Removes element from end
     * 
     * @return Removed element
     */
    public T removeLast() {
        if (tail == null) {
            throw new NoSuchElementException("List is empty!");
        }
        T data = tail.data;
        tail = tail.prev;
        if (tail != null) {
            tail.next = null;
        } else {
            head = null;
        }
        size--;
        return data;
    }

    /**
     * Removes element at specific index
     * 
     * @param index Index
     * @return Removed element
     */
    public T removeAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }

        if (index == 0) {
            return removeFirst();
        } else if (index == size - 1) {
            return removeLast();
        } else {
            Node<T> current = getNodeAt(index);
            current.prev.next = current.next;
            current.next.prev = current.prev;
            size--;
            return current.data;
        }
    }

    /**
     * Returns element at specific index
     * 
     * @param index Index
     * @return Element
     */
    public T get(int index) {
        return getNodeAt(index).data;
    }

    /**
     * Returns first element
     * 
     * @return First element
     */
    public T getFirst() {
        if (head == null) {
            throw new NoSuchElementException("List is empty!");
        }
        return head.data;
    }

    /**
     * Returns last element
     * 
     * @return Last element
     */
    public T getLast() {
        if (tail == null) {
            throw new NoSuchElementException("List is empty!");
        }
        return tail.data;
    }

    /**
     * Updates element at specific index
     * 
     * @param index Index
     * @param data  New data
     */
    public void set(int index, T data) {
        getNodeAt(index).data = data;
    }

    /**
     * Checks if element exists in list
     * 
     * @param data Data to search for
     * @return true if exists
     */
    public boolean contains(T data) {
        Node<T> current = head;
        while (current != null) {
            if (current.data.equals(data)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    /**
     * Returns index of element
     * 
     * @param data Data to search for
     * @return Index (-1 if not found)
     */
    public int indexOf(T data) {
        Node<T> current = head;
        int index = 0;
        while (current != null) {
            if (current.data.equals(data)) {
                return index;
            }
            current = current.next;
            index++;
        }
        return -1;
    }

    /**
     * Clears the list
     */
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    /**
     * Reverses the list
     */
    public void reverse() {
        Node<T> current = head;
        Node<T> temp = null;

        while (current != null) {
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;
            current = current.prev;
        }

        // Swap head and tail
        temp = head;
        head = tail;
        tail = temp;
    }

    /**
     * Converts list to array
     * 
     * @return Array
     */
    @SuppressWarnings("unchecked")
    public Object[] toArray() {
        Object[] array = new Object[size];
        Node<T> current = head;
        int index = 0;
        while (current != null) {
            array[index++] = current.data;
            current = current.next;
        }
        return array;
    }

    /**
     * Helper method: Gets the node at a specific index.
     * Optimizes by iterating from head or tail depending on index position.
     * 
     * @param index The index of the node to retrieve
     * @return The node at the specified index
     * @throws IndexOutOfBoundsException if index is out of range
     */
    private Node<T> getNodeAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }

        Node<T> current;
        if (index < size / 2) {
            // Iterate from beginning
            current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
        } else {
            // Iterate from end (faster)
            current = tail;
            for (int i = size - 1; i > index; i--) {
                current = current.prev;
            }
        }
        return current;
    }

    /**
     * Returns the number of elements in this list.
     * 
     * @return The size of the list
     */
    public int size() {
        return size;
    }

    /**
     * Checks if the list is empty.
     * 
     * @return true if the list contains no elements
     */
    public boolean isEmpty() {
        return size == 0;
    }

    // Iterator to enable foreach loop
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            /** Current position in iteration */
            private Node<T> current = head;
            /** Last returned node, used for removal */
            private Node<T> lastReturned = null;
            /** Flag indicating if remove() can be called */
            private boolean canRemove = false;

            @Override
            /**
             * Checks if there is a next element.
             * 
             * @return true if next element exists
             */
            public boolean hasNext() {
                return current != null;
            }

            @Override
            /**
             * Returns the next element.
             * 
             * @return Next element
             * @throws NoSuchElementException if no such element
             */
            public T next() {
                if (!hasNext())
                    throw new NoSuchElementException();
                lastReturned = current;
                T data = current.data;
                current = current.next;
                canRemove = true;
                return data;
            }

            @Override
            /**
             * Removes the last returned element.
             * 
             * @throws IllegalStateException if next() was not called
             */
            public void remove() {
                if (!canRemove) {
                    throw new IllegalStateException();
                }
                if (lastReturned == null) {
                    throw new IllegalStateException();
                }

                Node<T> toRemove = lastReturned;
                canRemove = false;

                if (toRemove.prev != null) {
                    toRemove.prev.next = toRemove.next;
                } else {
                    head = toRemove.next;
                }

                if (toRemove.next != null) {
                    toRemove.next.prev = toRemove.prev;
                } else {
                    tail = toRemove.prev;
                }

                size--;
            }
        };
    }

    /**
     * Returns reverse iterator
     * 
     * @return Reverse iterator
     */
    public Iterator<T> reverseIterator() {
        return new Iterator<T>() {
            /** Current position in reverse iteration */
            private Node<T> current = tail;

            @Override
            /**
             * Checks if there is a next element in reverse order.
             * 
             * @return true if next element exists
             */
            public boolean hasNext() {
                return current != null;
            }

            @Override
            /**
             * Returns the next element in reverse order.
             * 
             * @return Next element
             * @throws NoSuchElementException if no such element
             */
            public T next() {
                if (!hasNext())
                    throw new NoSuchElementException();
                T data = current.data;
                current = current.prev;
                return data;
            }
        };
    }

    /**
     * Returns string representation.
     * 
     * @return String representation.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Node<T> current = head;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(" <-> ");
            }
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }

    // ==================== XOR LINKED LIST (SIMULATED) ====================

    /**
     * XOR Linked List simulation.
     * Since real XOR pointer arithmetic cannot be done in Java,
     * we use an index-based simulation here.
     * Designed for memory-efficient bidirectional traversal.
     * 
     * @param <E> Generic type
     */
    public static class XORLinkedList<E> implements Serializable, Iterable<E> {
        /** Serialization version UID */
        private static final long serialVersionUID = 1L;

        /** Storage for all nodes */
        private java.util.ArrayList<XORNode<E>> nodes;
        /** Index of head node */
        private int headIndex;
        /** Index of tail node */
        private int tailIndex;
        /** Number of elements */
        private int size;

        /**
         * Internal node class for XOR linked list.
         * 
         * @param <E> Element type
         */
        private static class XORNode<E> implements Serializable {
            /** Serialization version UID */
            private static final long serialVersionUID = 1L;
            /** Data stored in this node */
            E data;
            /** XOR of prev and next indices (simulated) */
            int xorPtr;
            /** Previous node index */
            int prev;
            /** Next node index */
            int next;

            /**
             * Creates a new XOR node with given data.
             * 
             * @param data Data to store
             */
            XORNode(E data) {
                this.data = data;
                this.xorPtr = 0;
                this.prev = -1;
                this.next = -1;
            }
        }

        /**
         * Creates an empty XOR linked list.
         */
        public XORLinkedList() {
            this.nodes = new java.util.ArrayList<>();
            this.headIndex = -1;
            this.tailIndex = -1;
            this.size = 0;
        }

        /**
         * Adds element to end
         * 
         * @param data Data to add
         */
        public void add(E data) {
            XORNode<E> newNode = new XORNode<>(data);
            int newIndex = nodes.size();
            nodes.add(newNode);

            if (headIndex == -1) {
                headIndex = tailIndex = newIndex;
            } else {
                XORNode<E> tailNode = nodes.get(tailIndex);
                tailNode.next = newIndex;
                tailNode.xorPtr = tailNode.prev ^ newIndex;

                newNode.prev = tailIndex;
                newNode.xorPtr = tailIndex ^ (-1);
                tailIndex = newIndex;
            }
            size++;
        }

        /**
         * Adds element to beginning
         * 
         * @param data Data to add
         */
        public void addFirst(E data) {
            XORNode<E> newNode = new XORNode<>(data);
            int newIndex = nodes.size();
            nodes.add(newNode);

            if (headIndex == -1) {
                headIndex = tailIndex = newIndex;
            } else {
                XORNode<E> headNode = nodes.get(headIndex);
                headNode.prev = newIndex;
                headNode.xorPtr = newIndex ^ headNode.next;

                newNode.next = headIndex;
                newNode.xorPtr = (-1) ^ headIndex;
                headIndex = newIndex;
            }
            size++;
        }

        /**
         * Returns element
         * 
         * @param index Index
         * @return Element
         */
        public E get(int index) {
            if (index < 0 || index >= size) {
                throw new IndexOutOfBoundsException("Invalid index: " + index);
            }

            int currentIndex = headIndex;
            for (int i = 0; i < index; i++) {
                currentIndex = nodes.get(currentIndex).next;
            }

            return nodes.get(currentIndex).data;
        }

        /**
         * Removes element from beginning
         * 
         * @return Removed element
         */
        public E removeFirst() {
            if (size == 0) {
                throw new NoSuchElementException("List is empty!");
            }

            XORNode<E> headNode = nodes.get(headIndex);
            E data = headNode.data;

            if (size == 1) {
                headIndex = tailIndex = -1;
            } else {
                int nextIndex = headNode.next;
                XORNode<E> nextNode = nodes.get(nextIndex);
                nextNode.prev = -1;
                nextNode.xorPtr = (-1) ^ nextNode.next;
                headIndex = nextIndex;
            }

            size--;
            return data;
        }

        /**
         * Removes element from end
         * 
         * @return Removed element
         */
        public E removeLast() {
            if (size == 0) {
                throw new NoSuchElementException("List is empty!");
            }

            XORNode<E> tailNode = nodes.get(tailIndex);
            E data = tailNode.data;

            if (size == 1) {
                headIndex = tailIndex = -1;
            } else {
                int prevIndex = tailNode.prev;
                XORNode<E> prevNode = nodes.get(prevIndex);
                prevNode.next = -1;
                prevNode.xorPtr = prevNode.prev ^ (-1);
                tailIndex = prevIndex;
            }

            size--;
            return data;
        }

        /**
         * Element count
         * 
         * @return Size
         */
        public int size() {
            return size;
        }

        /**
         * Is list empty
         * 
         * @return true if empty
         */
        public boolean isEmpty() {
            return size == 0;
        }

        /**
         * Forward iterator
         */
        @Override
        public Iterator<E> iterator() {
            return new Iterator<E>() {
                /** Current index for iteration */
                int currentIndex = headIndex;

                @Override
                /**
                 * Checks if there is a next element.
                 * 
                 * @return true if next element exists
                 */
                public boolean hasNext() {
                    return currentIndex != -1;
                }

                @Override
                /**
                 * Returns the next element.
                 * 
                 * @return Next element
                 * @throws NoSuchElementException if no such element
                 */
                public E next() {
                    if (!hasNext())
                        throw new NoSuchElementException();
                    XORNode<E> node = nodes.get(currentIndex);
                    E data = node.data;
                    currentIndex = node.next;
                    return data;
                }
            };
        }

        /**
         * Backward iterator (bidirectional traversal)
         * 
         * @return Reverse iterator
         */
        public Iterator<E> reverseIterator() {
            return new Iterator<E>() {
                /** Current index for reverse iteration */
                int currentIndex = tailIndex;

                @Override
                /**
                 * Checks if there is a next element in reverse order.
                 * 
                 * @return true if next element exists
                 */
                public boolean hasNext() {
                    return currentIndex != -1;
                }

                @Override
                /**
                 * Returns the next element in reverse order.
                 * 
                 * @return Next element
                 * @throws NoSuchElementException if no such element
                 */
                public E next() {
                    if (!hasNext())
                        throw new NoSuchElementException();
                    XORNode<E> node = nodes.get(currentIndex);
                    E data = node.data;
                    currentIndex = node.prev;
                    return data;
                }
            };
        }

        /**
         * Shows memory usage
         * 
         * @return Memory usage information
         */
        public String getMemoryInfo() {
            // In XOR linked list each node holds only one pointer (theoretical)
            // In simulated version there are extra prev/next
            return String.format("XORLinkedList{size=%d, nodes=%d, theoreticalPointers=%d}",
                    size, nodes.size(), size);
        }

        /**
         * Returns string representation.
         * 
         * @return String representation.
         */
        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("XOR[");
            int currentIndex = headIndex;
            while (currentIndex != -1) {
                XORNode<E> node = nodes.get(currentIndex);
                sb.append(node.data);
                if (node.next != -1) {
                    sb.append(" <-> ");
                }
                currentIndex = node.next;
            }
            sb.append("]");
            return sb.toString();
        }
    }
}
