/**
 * @file Heap.java
 * @brief Heap data structure implementation (Min-Heap and Max-Heap).
 */
package com.TEAM.Pmanagement;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Min-Heap and Max-Heap implementation.
 * Used for priority task management and Heap Sort.
 * 
 * @param <T> Generic type that must be Comparable
 */
public class Heap<T extends Comparable<T>> implements Serializable {
    /** Serial version UID. */
    private static final long serialVersionUID = 1L;

    /** Internal array list storing heap elements */
    private List<T> heap;
    /** Flag indicating if this is a min-heap (true) or max-heap (false) */
    private boolean isMinHeap;

    /**
     * Creates Min-Heap by default
     */
    public Heap() {
        this(true);
    }

    /**
     * Creates heap with specified type
     * 
     * @param isMinHeap true for Min-Heap, false for Max-Heap
     */
    public Heap(boolean isMinHeap) {
        this.heap = new ArrayList<>();
        this.isMinHeap = isMinHeap;
    }

    /**
     * Adds element to heap
     * 
     * @param item Element to add
     */
    public void insert(T item) {
        heap.add(item);
        heapifyUp(heap.size() - 1);
    }

    /**
     * Extracts and returns root element
     * 
     * @return Root element (smallest in Min-Heap, largest in Max-Heap)
     * @throws NoSuchElementException If heap is empty
     */
    public T extractRoot() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap is empty! Cannot extract.");
        }

        T root = heap.get(0);
        T lastItem = heap.remove(heap.size() - 1);

        if (!isEmpty()) {
            heap.set(0, lastItem);
            heapifyDown(0);
        }

        return root;
    }

    /**
     * Shows root element (without removing)
     * 
     * @return Root element
     * @throws NoSuchElementException If heap is empty
     */
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap is empty! Cannot peek.");
        }
        return heap.get(0);
    }

    /**
     * Checks if heap is empty
     * 
     * @return true if heap is empty
     */
    public boolean isEmpty() {
        return heap.isEmpty();
    }

    /**
     * Returns number of elements in heap
     * 
     * @return Element count
     */
    public int size() {
        return heap.size();
    }

    /**
     * Completely clears the heap
     */
    public void clear() {
        heap.clear();
    }

    /**
     * Checks if specific element exists in heap
     * 
     * @param item Element to search for
     * @return true if element exists
     */
    public boolean contains(T item) {
        return heap.contains(item);
    }

    /**
     * Returns heap as sorted list (Heap Sort)
     * 
     * @return Sorted list
     */
    public List<T> heapSort() {
        List<T> sorted = new ArrayList<>();
        List<T> backup = new ArrayList<>(heap);

        while (!isEmpty()) {
            sorted.add(extractRoot());
        }

        // Restore heap
        heap = backup;

        return sorted;
    }

    /**
     * Converts array to heap (Heapify)
     * 
     * @param items List to convert
     */
    public void buildHeap(List<T> items) {
        heap = new ArrayList<>(items);
        // Start from last internal node and heapify down
        for (int i = (heap.size() / 2) - 1; i >= 0; i--) {
            heapifyDown(i);
        }
    }

    /**
     * Moves element up to maintain heap property.
     * Called after inserting a new element.
     * 
     * @param index Index of element to move up
     */
    private void heapifyUp(int index) {
        while (index > 0) {
            int parentIndex = (index - 1) / 2;
            // Compare current node with parent; swap if property is violated
            if (compare(heap.get(index), heap.get(parentIndex))) {
                swap(index, parentIndex);
                index = parentIndex; // Continue up from the new position
            } else {
                break;
            }
        }
    }

    /**
     * Moves element down to maintain heap property.
     * Called after extracting root element.
     * 
     * @param index Index of element to move down
     */
    private void heapifyDown(int index) {
        int size = heap.size();

        while (true) {
            int leftChild = 2 * index + 1;
            int rightChild = 2 * index + 2;
            int target = index;

            // Compare with left child
            if (leftChild < size && compare(heap.get(leftChild), heap.get(target))) {
                target = leftChild;
            }

            // Compare with right child
            if (rightChild < size && compare(heap.get(rightChild), heap.get(target))) {
                target = rightChild;
            }

            // If the target has changed, swap and continue down
            if (target != index) {
                swap(index, target);
                index = target;
            } else {
                break; // Heap property satisfied at this level
            }
        }
    }

    /**
     * Compares two elements based on heap type.
     * 
     * @param a First element
     * @param b Second element
     * @return true if a should be higher in heap than b
     */
    private boolean compare(T a, T b) {
        if (isMinHeap) {
            return a.compareTo(b) < 0;
        } else {
            return a.compareTo(b) > 0;
        }
    }

    /**
     * Swaps two elements in the heap.
     * 
     * @param i Index of first element
     * @param j Index of second element
     */
    private void swap(int i, int j) {
        T temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    /**
     * Checks if it's Min-Heap
     * 
     * @return true if Min-Heap
     */
    public boolean isMinHeap() {
        return isMinHeap;
    }

    @Override
    public String toString() {
        return (isMinHeap ? "MinHeap" : "MaxHeap") + heap.toString();
    }

    // ==================== PRIORITY TASK MANAGER ====================

    /**
     * Priority-based task manager class.
     * Sorts tasks by priority and processes highest priority ones first.
     * Uses a min-heap internally where lower priority value = higher priority.
     */
    public static class PriorityTaskManager implements Serializable {
        /** Serial version UID. */
        private static final long serialVersionUID = 1L;

        /** Internal heap storage for priority tasks */
        private List<PriorityTask> heap;

        /**
         * Creates a new empty PriorityTaskManager.
         */
        public PriorityTaskManager() {
            this.heap = new ArrayList<>();
        }

        /**
         * Priority task wrapper class.
         * Associates a task with a priority level.
         */
        public static class PriorityTask implements Comparable<PriorityTask>, Serializable {
            /** Serial version UID. */
            private static final long serialVersionUID = 1L;

            /** The wrapped task */
            private Task task;
            /** Priority level (lower = higher priority) */
            private int priority;

            /**
             * Creates a new PriorityTask.
             * 
             * @param task     The task to wrap
             * @param priority Priority level (1 = highest)
             */
            public PriorityTask(Task task, int priority) {
                this.task = task;
                this.priority = priority;
            }

            /**
             * Returns the wrapped task.
             * 
             * @return The task
             */
            public Task getTask() {
                return task;
            }

            /**
             * Returns the priority level.
             * 
             * @return Priority (lower = higher priority)
             */
            public int getPriority() {
                return priority;
            }

            /**
             * Compares by priority for heap ordering.
             * 
             * @param other Other PriorityTask to compare
             * @return Comparison result
             */
            @Override
            public int compareTo(PriorityTask other) {
                return Integer.compare(this.priority, other.priority);
            }

            /**
             * Returns string representation of the priority task.
             * 
             * @return String representation.
             */
            @Override
            public String toString() {
                return "[P:" + priority + "] " + task.getName();
            }
        }

        /**
         * Adds task
         * 
         * @param task     Task
         * @param priority Priority (1=Highest)
         */
        public void addTask(Task task, int priority) {
            PriorityTask pt = new PriorityTask(task, priority);
            heap.add(pt);
            heapifyUp(heap.size() - 1);
        }

        /**
         * Gets highest priority task
         * 
         * @return Highest priority task
         */
        public Task getHighestPriorityTask() {
            if (isEmpty()) {
                return null;
            }

            PriorityTask root = heap.get(0);
            PriorityTask last = heap.remove(heap.size() - 1);

            if (!isEmpty()) {
                heap.set(0, last);
                heapifyDown(0);
            }

            return root.getTask();
        }

        /**
         * Shows highest priority task
         * 
         * @return Highest priority task
         */
        public Task peekHighestPriority() {
            if (isEmpty()) {
                return null;
            }
            return heap.get(0).getTask();
        }

        /**
         * Checks if empty
         * 
         * @return true if empty
         */
        public boolean isEmpty() {
            return heap.isEmpty();
        }

        /**
         * Task count
         * 
         * @return Task count
         */
        public int size() {
            return heap.size();
        }

        /**
         * Moves element up to maintain heap property.
         * 
         * @param index Index of element to move up
         */
        private void heapifyUp(int index) {
            while (index > 0) {
                int parent = (index - 1) / 2;
                if (heap.get(index).compareTo(heap.get(parent)) < 0) {
                    swap(index, parent);
                    index = parent;
                } else {
                    break;
                }
            }
        }

        /**
         * Moves element down to maintain heap property.
         * 
         * @param index Index of element to move down
         */
        private void heapifyDown(int index) {
            int size = heap.size();
            while (true) {
                int left = 2 * index + 1;
                int right = 2 * index + 2;
                int smallest = index;

                if (left < size && heap.get(left).compareTo(heap.get(smallest)) < 0) {
                    smallest = left;
                }
                if (right < size && heap.get(right).compareTo(heap.get(smallest)) < 0) {
                    smallest = right;
                }

                if (smallest != index) {
                    swap(index, smallest);
                    index = smallest;
                } else {
                    break;
                }
            }
        }

        /**
         * Swaps two elements in the heap.
         * 
         * @param i Index of first element
         * @param j Index of second element
         */
        private void swap(int i, int j) {
            PriorityTask temp = heap.get(i);
            heap.set(i, heap.get(j));
            heap.set(j, temp);
        }

        /**
         * Lists all tasks sorted by priority
         * 
         * @return Sorted task list
         */
        public List<Task> getAllTasksSorted() {
            List<Task> result = new ArrayList<>();
            List<PriorityTask> backup = new ArrayList<>(heap);

            while (!isEmpty()) {
                result.add(getHighestPriorityTask());
            }

            heap = backup;
            return result;
        }
    }
}
