package com.TEAM.Pmanagement;

import java.io.Serializable;
import java.util.NoSuchElementException;

/**
 * Stack ve Queue veri yapilari.
 * Stack: LIFO (Son giren ilk cikar) - Undo/Redo islemleri icin
 * Queue: FIFO (Ilk giren ilk cikar) - Gorev sirasi icin
 * 
 * @param <T> Generic tip parametresi
 */
public class StackAndQueue<T> implements Serializable {
    private static final long serialVersionUID = 1L;

    // ==================== STACK ====================
    
    /**
     * LIFO (Last In First Out) yapisinda Stack implementasyonu.
     * Linked list tabanli dinamik boyutlu stack.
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
         * Stack'e eleman ekler (Push)
         * @param item Eklenecek eleman
         */
        public void push(E item) {
            StackNode<E> newNode = new StackNode<>(item);
            newNode.next = top;
            top = newNode;
            size++;
        }
        
        /**
         * Stack'ten eleman cikarir ve dondurur (Pop)
         * @return Cikarilan eleman
         * @throws NoSuchElementException Stack bos ise
         */
        public E pop() {
            if (isEmpty()) {
                throw new NoSuchElementException("Stack bos! Pop yapilamaz.");
            }
            E data = top.data;
            top = top.next;
            size--;
            return data;
        }
        
        /**
         * Stack'in en ustundeki elemani gosterir (cikarmadan)
         * @return En ustteki eleman
         * @throws NoSuchElementException Stack bos ise
         */
        public E peek() {
            if (isEmpty()) {
                throw new NoSuchElementException("Stack bos! Peek yapilamaz.");
            }
            return top.data;
        }
        
        /**
         * Stack'in bos olup olmadigini kontrol eder
         * @return true eger stack bos ise
         */
        public boolean isEmpty() {
            return top == null;
        }
        
        /**
         * Stack'teki eleman sayisini dondurur
         * @return Eleman sayisi
         */
        public int size() {
            return size;
        }
        
        /**
         * Stack'i tamamen temizler
         */
        public void clear() {
            top = null;
            size = 0;
        }
        
        /**
         * Belirli bir elemanin stack'te olup olmadigini kontrol eder
         * @param item Aranacak eleman
         * @return true eger eleman varsa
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
     * FIFO (First In First Out) yapisinda Queue implementasyonu.
     * Linked list tabanli dinamik boyutlu kuyruk.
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
         * Kuyruga eleman ekler (Enqueue)
         * @param item Eklenecek eleman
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
         * Kuyruktan eleman cikarir (Dequeue)
         * @return Cikarilan eleman
         * @throws NoSuchElementException Kuyruk bos ise
         */
        public E dequeue() {
            if (isEmpty()) {
                throw new NoSuchElementException("Kuyruk bos! Dequeue yapilamaz.");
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
         * Kuyrugun onundeki elemani gosterir (cikarmadan)
         * @return Ondeki eleman
         * @throws NoSuchElementException Kuyruk bos ise
         */
        public E peek() {
            if (isEmpty()) {
                throw new NoSuchElementException("Kuyruk bos! Peek yapilamaz.");
            }
            return front.data;
        }
        
        /**
         * Kuyrugun bos olup olmadigini kontrol eder
         * @return true eger kuyruk bos ise
         */
        public boolean isEmpty() {
            return front == null;
        }
        
        /**
         * Kuyruktaki eleman sayisini dondurur
         * @return Eleman sayisi
         */
        public int size() {
            return size;
        }
        
        /**
         * Kuyrugu tamamen temizler
         */
        public void clear() {
            front = null;
            rear = null;
            size = 0;
        }
        
        /**
         * Belirli bir elemanin kuyrukta olup olmadigini kontrol eder
         * @param item Aranacak eleman
         * @return true eger eleman varsa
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
     * Undo/Redo islemleri icin ozel yonetici sinif.
     * Proje yonetiminde yapilan islemleri geri almak icin kullanilir.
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
         * Yeni bir islem kaydeder
         * @param action Yapilan islem
         */
        public void recordAction(E action) {
            undoStack.push(action);
            redoStack.clear(); // Yeni islem yapildiginda redo gecersiz olur
        }
        
        /**
         * Son islemi geri alir
         * @return Geri alinan islem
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
         * Geri alinan islemi tekrar yapar
         * @return Tekrar yapilan islem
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
         * Geri alma yapilabilir mi?
         * @return true eger undo yapilabilirse
         */
        public boolean canUndo() {
            return !undoStack.isEmpty();
        }
        
        /**
         * Ileri alma yapilabilir mi?
         * @return true eger redo yapilabilirse
         */
        public boolean canRedo() {
            return !redoStack.isEmpty();
        }
        
        /**
         * Tum gecmisi temizler
         */
        public void clearHistory() {
            undoStack.clear();
            redoStack.clear();
        }
        
        /**
         * Undo stack boyutunu dondurur
         * @return Undo stack boyutu
         */
        public int undoSize() {
            return undoStack.size();
        }
        
        /**
         * Redo stack boyutunu dondurur
         * @return Redo stack boyutu
         */
        public int redoSize() {
            return redoStack.size();
        }
    }
    
    // ==================== TASK SCHEDULER ====================
    
    /**
     * Gorev zamanlayici - Kuyruk tabanli FIFO gorev yonetimi.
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
         * Kuyruga gorev ekler
         * @param task Eklenecek gorev
         */
        public void scheduleTask(Task task) {
            taskQueue.enqueue(task);
        }
        
        /**
         * Siradaki gorevi alir ve tamamlanmislara ekler
         * @return Islenen gorev
         */
        public Task processNextTask() {
            if (!taskQueue.isEmpty()) {
                Task task = taskQueue.dequeue();
                task.setStatus("Tamamlandi");
                completedTasks.enqueue(task);
                return task;
            }
            return null;
        }
        
        /**
         * Siradaki gorevi gosterir (cikarmadan)
         * @return Siradaki gorev
         */
        public Task peekNextTask() {
            if (!taskQueue.isEmpty()) {
                return taskQueue.peek();
            }
            return null;
        }
        
        /**
         * Bekleyen gorev sayisi
         * @return Bekleyen gorev sayisi
         */
        public int pendingCount() {
            return taskQueue.size();
        }
        
        /**
         * Tamamlanan gorev sayisi
         * @return Tamamlanan gorev sayisi
         */
        public int completedCount() {
            return completedTasks.size();
        }
        
        /**
         * Tum bekleyen gorevleri isler
         */
        public void processAllTasks() {
            while (!taskQueue.isEmpty()) {
                processNextTask();
            }
        }
        
        /**
         * Kuyrukta gorev var mi?
         * @return true eger gorev varsa
         */
        public boolean hasPendingTasks() {
            return !taskQueue.isEmpty();
        }
    }
}
