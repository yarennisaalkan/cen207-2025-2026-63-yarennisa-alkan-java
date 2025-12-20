package com.TEAM.Pmanagement;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Min-Heap ve Max-Heap implementasyonu.
 * Oncelikli gorev yonetimi ve Heap Sort icin kullanilir.
 * 
 * @param <T> Comparable olmasi gereken generic tip
 */
public class Heap<T extends Comparable<T>> implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private List<T> heap;
    private boolean isMinHeap;
    
    /**
     * Varsayilan olarak Min-Heap olusturur
     */
    public Heap() {
        this(true);
    }
    
    /**
     * Heap tipini belirleyerek olusturur
     * @param isMinHeap true ise Min-Heap, false ise Max-Heap
     */
    public Heap(boolean isMinHeap) {
        this.heap = new ArrayList<>();
        this.isMinHeap = isMinHeap;
    }
    
    /**
     * Heap'e eleman ekler
     * @param item Eklenecek eleman
     */
    public void insert(T item) {
        heap.add(item);
        heapifyUp(heap.size() - 1);
    }
    
    /**
     * Kok elemani cikarir ve dondurur
     * @return Kok eleman (Min-Heap'te en kucuk, Max-Heap'te en buyuk)
     * @throws NoSuchElementException Heap bos ise
     */
    public T extractRoot() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap bos! Extract yapilamaz.");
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
     * Kok elemani gosterir (cikarmadan)
     * @return Kok eleman
     * @throws NoSuchElementException Heap bos ise
     */
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap bos! Peek yapilamaz.");
        }
        return heap.get(0);
    }
    
    /**
     * Heap'in bos olup olmadigini kontrol eder
     * @return true eger heap bos ise
     */
    public boolean isEmpty() {
        return heap.isEmpty();
    }
    
    /**
     * Heap'teki eleman sayisini dondurur
     * @return Eleman sayisi
     */
    public int size() {
        return heap.size();
    }
    
    /**
     * Heap'i tamamen temizler
     */
    public void clear() {
        heap.clear();
    }
    
    /**
     * Belirli bir elemanin heap'te olup olmadigini kontrol eder
     * @param item Aranacak eleman
     * @return true eger eleman varsa
     */
    public boolean contains(T item) {
        return heap.contains(item);
    }
    
    /**
     * Heap'i sirali liste olarak dondurur (Heap Sort)
     * @return Sirali liste
     */
    public List<T> heapSort() {
        List<T> sorted = new ArrayList<>();
        List<T> backup = new ArrayList<>(heap);
        
        while (!isEmpty()) {
            sorted.add(extractRoot());
        }
        
        // Heap'i geri yukle
        heap = backup;
        
        return sorted;
    }
    
    /**
     * Array'i heap'e donusturur (Heapify)
     * @param items Donusturulecek liste
     */
    public void buildHeap(List<T> items) {
        heap = new ArrayList<>(items);
        // Son ic dugumden baslayarak asagi heapify
        for (int i = (heap.size() / 2) - 1; i >= 0; i--) {
            heapifyDown(i);
        }
    }
    
    // Yukari dogru heap duzenleme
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
    
    // Asagi dogru heap duzenleme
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
    
    // Karsilastirma (Min-Heap veya Max-Heap'e gore)
    private boolean compare(T a, T b) {
        if (isMinHeap) {
            return a.compareTo(b) < 0;
        } else {
            return a.compareTo(b) > 0;
        }
    }
    
    // Iki elemani yer degistirir
    private void swap(int i, int j) {
        T temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }
    
    /**
     * Min-Heap mi kontrol eder
     * @return true eger Min-Heap ise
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
     * Oncelik bazli gorev yonetici sinifi.
     * Gorevleri onceliklerine gore siralar ve en yuksek onceligekileri ilk isler.
     */
    public static class PriorityTaskManager implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private List<PriorityTask> heap;
        
        public PriorityTaskManager() {
            this.heap = new ArrayList<>();
        }
        
        /**
         * Oncelikli gorev sinifi
         */
        public static class PriorityTask implements Comparable<PriorityTask>, Serializable {
            private static final long serialVersionUID = 1L;
            
            private Task task;
            private int priority; // Dusuk sayi = Yuksek oncelik
            
            public PriorityTask(Task task, int priority) {
                this.task = task;
                this.priority = priority;
            }
            
            public Task getTask() { return task; }
            public int getPriority() { return priority; }
            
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
         * Gorev ekler
         * @param task Gorev
         * @param priority Oncelik (1=En yuksek)
         */
        public void addTask(Task task, int priority) {
            PriorityTask pt = new PriorityTask(task, priority);
            heap.add(pt);
            heapifyUp(heap.size() - 1);
        }
        
        /**
         * En yuksek oncelikli gorevi alir
         * @return En oncelikli gorev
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
         * En yuksek oncelikli gorevi gosterir
         * @return En oncelikli gorev
         */
        public Task peekHighestPriority() {
            if (isEmpty()) {
                return null;
            }
            return heap.get(0).getTask();
        }
        
        /**
         * Bos mu kontrol eder
         * @return true eger bos ise
         */
        public boolean isEmpty() {
            return heap.isEmpty();
        }
        
        /**
         * Gorev sayisi
         * @return Gorev sayisi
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
         * Tum gorevleri oncelik sirasina gore listeler
         * @return Sirali gorev listesi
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
