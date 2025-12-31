package com.TEAM.Pmanagement;

import java.io.Serializable;
import java.util.NoSuchElementException;

/**
 * Stack and Queue data structures.
 * Stack: LIFO (Last In First Out) - For Undo/Redo operations
 * Queue: FIFO (First In First Out) - For task ordering
 * 
 * @param <T> Generic type parameter
 */
public class StackAndQueue<T> implements Serializable {
    private static final long serialVersionUID = 1L;

    // ==================== STACK ====================
    
    /**
     * Stack implementation in LIFO (Last In First Out) structure.
     * Dynamic sized stack based on linked list.
     */
    public static class Stack<E> implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private StackNode<E> top;
        private int size;
        
        private static class StackNode<E> implements Serializable {
            private static final long serialVersionUID = 1L;
            E data;
            StackNode<E> next;
            
            StackNode(E data) {
                this.data = data;
                this.next = null;
            }
        }
        
        public Stack() {
            this.top = null;
            this.size = 0;
        }
        
        /**
         * Adds element to stack (Push)
         * @param item Element to add
         */
        public void push(E item) {
            StackNode<E> newNode = new StackNode<>(item);
            newNode.next = top;
            top = newNode;
            size++;
        }
        
        /**
         * Removes and returns element from stack (Pop)
         * @return Removed element
         * @throws NoSuchElementException If stack is empty
         */
        public E pop() {
            if (isEmpty()) {
                throw new NoSuchElementException("Stack is empty! Cannot pop.");
            }
            E data = top.data;
            top = top.next;
            size--;
            return data;
        }
        
        /**
         * Shows top element of stack (without removing)
         * @return Top element
         * @throws NoSuchElementException If stack is empty
         */
        public E peek() {
            if (isEmpty()) {
                throw new NoSuchElementException("Stack is empty! Cannot peek.");
            }
            return top.data;
        }
        
        /**
         * Checks if stack is empty
         * @return true if stack is empty
         */
        public boolean isEmpty() {
            return top == null;
        }
        
        /**
         * Returns number of elements in stack
         * @return Element count
         */
        public int size() {
            return size;
        }
        
        /**
         * Completely clears the stack
         */
        public void clear() {
            top = null;
            size = 0;
        }
        
        /**
         * Checks if specific element exists in stack
         * @param item Element to search for
         * @return true if element exists
         */
        public boolean contains(E item) {
            StackNode<E> current = top;
            while (current != null) {
                if (current.data.equals(item)) {
                    return true;
                }
                current = current.next;
            }
            return false;
        }
        
        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("Stack[");
            StackNode<E> current = top;
            while (current != null) {
                sb.append(current.data);
                if (current.next != null) {
                    sb.append(" -> ");
                }
                current = current.next;
            }
            sb.append("]");
            return sb.toString();
        }
    }
    
    // ==================== QUEUE ====================
    
    /**
     * FIFO (First In First Out) Queue implementation.
     * Dynamic sized queue based on linked list.
     */
    public static class Queue<E> implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private QueueNode<E> front;
        private QueueNode<E> rear;
        private int size;
        
        private static class QueueNode<E> implements Serializable {
            private static final long serialVersionUID = 1L;
            E data;
            QueueNode<E> next;
            
            QueueNode(E data) {
                this.data = data;
                this.next = null;
            }
        }
        
        public Queue() {
            this.front = null;
            this.rear = null;
            this.size = 0;
        }
        
        /**
         * Adds element to queue (Enqueue)
         * @param item Element to add
         */
        public void enqueue(E item) {
            QueueNode<E> newNode = new QueueNode<>(item);
            if (isEmpty()) {
                front = rear = newNode;
            } else {
                rear.next = newNode;
                rear = newNode;
            }
            size++;
        }
        
        /**
         * Removes element from queue (Dequeue)
         * @return Removed element
         * @throws NoSuchElementException If queue is empty
         */
        public E dequeue() {
            if (isEmpty()) {
                throw new NoSuchElementException("Queue is empty! Cannot dequeue.");
            }
            E data = front.data;
            front = front.next;
            if (front == null) {
                rear = null;
            }
            size--;
            return data;
        }
        
        /**
         * Shows front element of queue (without removing)
         * @return Front element
         * @throws NoSuchElementException If queue is empty
         */
        public E peek() {
            if (isEmpty()) {
                throw new NoSuchElementException("Queue is empty! Cannot peek.");
            }
            return front.data;
        }
        
        /**
         * Checks if queue is empty
         * @return true if queue is empty
         */
        public boolean isEmpty() {
            return front == null;
        }
        
        /**
         * Returns number of elements in queue
         * @return Element count
         */
        public int size() {
            return size;
        }
        
        /**
         * Completely clears the queue
         */
        public void clear() {
            front = null;
            rear = null;
            size = 0;
        }
        
        /**
         * Checks if specific element exists in queue
         * @param item Element to search for
         * @return true if element exists
         */
        public boolean contains(E item) {
            QueueNode<E> current = front;
            while (current != null) {
                if (current.data.equals(item)) {
                    return true;
                }
                current = current.next;
            }
            return false;
        }
        
        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("Queue[");
            QueueNode<E> current = front;
            while (current != null) {
                sb.append(current.data);
                if (current.next != null) {
                    sb.append(" <- ");
                }
                current = current.next;
            }
            sb.append("]");
            return sb.toString();
        }
    }
    
    // ==================== UNDO/REDO MANAGER ====================
    
    /**
     * Special manager class for Undo/Redo operations.
     * Used to undo operations in project management.
     */
    public static class UndoRedoManager<E> implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private Stack<E> undoStack;
        private Stack<E> redoStack;
        
        public UndoRedoManager() {
            this.undoStack = new Stack<>();
            this.redoStack = new Stack<>();
        }
        
        /**
         * Records a new action
         * @param action Action performed
         */
        public void recordAction(E action) {
            undoStack.push(action);
            redoStack.clear(); // Redo becomes invalid when new action is performed
        }
        
        /**
         * Undoes last action
         * @return Undone action
         */
        public E undo() {
            if (canUndo()) {
                E action = undoStack.pop();
                redoStack.push(action);
                return action;
            }
            return null;
        }
        
        /**
         * Redoes undone action
         * @return Redone action
         */
        public E redo() {
            if (canRedo()) {
                E action = redoStack.pop();
                undoStack.push(action);
                return action;
            }
            return null;
        }
        
        /**
         * Can undo be performed?
         * @return true if undo can be performed
         */
        public boolean canUndo() {
            return !undoStack.isEmpty();
        }
        
        /**
         * Can redo be performed?
         * @return true if redo can be performed
         */
        public boolean canRedo() {
            return !redoStack.isEmpty();
        }
        
        /**
         * Clears all history
         */
        public void clearHistory() {
            undoStack.clear();
            redoStack.clear();
        }
        
        /**
         * Returns undo stack size
         * @return Undo stack size
         */
        public int undoSize() {
            return undoStack.size();
        }
        
        /**
         * Returns redo stack size
         * @return Redo stack size
         */
        public int redoSize() {
            return redoStack.size();
        }
    }
    
    // ==================== TASK SCHEDULER ====================
    
    /**
     * Task scheduler - Queue-based FIFO task management.
     */
    public static class TaskScheduler implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private Queue<Task> taskQueue;
        private Queue<Task> completedTasks;
        
        public TaskScheduler() {
            this.taskQueue = new Queue<>();
            this.completedTasks = new Queue<>();
        }
        
        /**
         * Adds task to queue
         * @param task Task to add
         */
        public void scheduleTask(Task task) {
            taskQueue.enqueue(task);
        }
        
        /**
         * Gets next task and adds to completed tasks
         * @return Processed task
         */
        public Task processNextTask() {
            if (!taskQueue.isEmpty()) {
                Task task = taskQueue.dequeue();
                task.setStatus("Completed");
                completedTasks.enqueue(task);
                return task;
            }
            return null;
        }
        
        /**
         * Shows next task (without removing)
         * @return Next task
         */
        public Task peekNextTask() {
            if (!taskQueue.isEmpty()) {
                return taskQueue.peek();
            }
            return null;
        }
        
        /**
         * Number of pending tasks
         * @return Number of pending tasks
         */
        public int pendingCount() {
            return taskQueue.size();
        }
        
        /**
         * Number of completed tasks
         * @return Number of completed tasks
         */
        public int completedCount() {
            return completedTasks.size();
        }
        
        /**
         * Processes all pending tasks
         */
        public void processAllTasks() {
            while (!taskQueue.isEmpty()) {
                processNextTask();
            }
        }
        
        /**
         * Are there tasks in queue?
         * @return true if tasks exist
         */
        public boolean hasPendingTasks() {
            return !taskQueue.isEmpty();
        }
    }
}
