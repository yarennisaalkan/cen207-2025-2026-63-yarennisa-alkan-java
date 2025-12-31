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
    /** Serialization version UID for binary file compatibility */
    private static final long serialVersionUID = 1L;

    /** Internal list storing heap elements */
    private List<T> heap;

    /** Flag indicating heap type: true for Min-Heap, false for Max-Heap */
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

    // Heapify up
    private void heapifyUp(int index) {
        while (index > 0) {
            int parentIndex = (index - 1) / 2;
            if (compare(heap.get(index), heap.get(parentIndex))) {
                swap(index, parentIndex);
                index = parentIndex;
            } else {
                break;
            }
        }
    }

    // Heapify down
    private void heapifyDown(int index) {
        int size = heap.size();

        while (true) {
            int leftChild = 2 * index + 1;
            int rightChild = 2 * index + 2;
            int target = index;

            if (leftChild < size && compare(heap.get(leftChild), heap.get(target))) {
                target = leftChild;
            }

            if (rightChild < size && compare(heap.get(rightChild), heap.get(target))) {
                target = rightChild;
            }

            if (target != index) {
                swap(index, target);
                index = target;
            } else {
                break;
            }
        }
    }

    // Comparison (according to Min-Heap or Max-Heap)
    private boolean compare(T a, T b) {
        if (isMinHeap) {
            return a.compareTo(b) < 0;
        } else {
            return a.compareTo(b) > 0;
        }
    }

    // Swaps two elements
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
     * Uses a Min-Heap structure where lower priority number = higher priority.
     */
    public static class PriorityTaskManager implements Serializable {
        /** Serialization version UID for binary file compatibility */
        private static final long serialVersionUID = 1L;

        /** Internal heap storing priority tasks */
        private List<PriorityTask> heap;

        /**
         * Constructs an empty PriorityTaskManager.
         */
        public PriorityTaskManager() {
            this.heap = new ArrayList<>();
        }

        /**
         * Priority task class.
         * Wraps a Task with a priority value for heap ordering.
         */
        public static class PriorityTask implements Comparable<PriorityTask>, Serializable {
            /** Serialization version UID for binary file compatibility */
            private static final long serialVersionUID = 1L;

            /** The wrapped task */
            private Task task;

            /** Priority value (lower number = higher priority) */
            private int priority;

            /**
             * Constructs a PriorityTask with task and priority.
             * 
             * @param task     The task to wrap
             * @param priority Priority value (1 = highest priority)
             */
            public PriorityTask(Task task, int priority) {
                this.task = task;
                this.priority = priority;
            }

            /**
             * Gets the wrapped task.
             * 
             * @return The task
             */
            public Task getTask() {
                return task;
            }

            /**
             * Gets the priority value.
             * 
             * @return Priority (lower = higher priority)
             */
            public int getPriority() {
                return priority;
            }

            @Override
            public int compareTo(PriorityTask other) {
                return Integer.compare(this.priority, other.priority);
            }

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
