package com.TEAM.Pmanagement;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Sparse Matrix (Seyrek Matris) implementasyonu.
 * Cok sayida sifir deger iceren matrislerde bellek tasarrufu saglar.
 * Gorev-Kullanici atama matrisi veya harita/grid uygulamalari icin uygundur.
 * 
 * @param <T> Matris eleman tipi
 */
public class SparseMatrix<T> implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int rows;
    private int cols;
    private Map<Long, T> elements; // (row * cols + col) -> value
    private T defaultValue;
    private int nonZeroCount;
    
    /**
     * Belirtilen boyutta seyrek matris olusturur
     * @param rows Satir sayisi
     * @param cols Sutun sayisi
     */
    public SparseMatrix(int rows, int cols) {
        this(rows, cols, null);
    }
    
    /**
     * Belirtilen boyutta ve varsayilan degerle seyrek matris olusturur
     * @param rows Satir sayisi
     * @param cols Sutun sayisi
     * @param defaultValue Varsayilan deger
     */
    public SparseMatrix(int rows, int cols, T defaultValue) {
        if (rows <= 0 || cols <= 0) {
            throw new IllegalArgumentException("Boyutlar pozitif olmali!");
        }
        this.rows = rows;
        this.cols = cols;
        this.defaultValue = defaultValue;
        this.elements = new HashMap<>();
        this.nonZeroCount = 0;
    }
    
    /**
     * Koordinattan tekil indeks hesaplar
     */
    private long getIndex(int row, int col) {
        return (long) row * cols + col;
    }
    
    /**
     * Indeks gecerli mi kontrol eder
     */
    private void validateIndex(int row, int col) {
        if (row < 0 || row >= rows || col < 0 || col >= cols) {
            throw new IndexOutOfBoundsException(
                String.format("Gecersiz indeks: (%d, %d), Matris boyutu: %dx%d", row, col, rows, cols)
            );
        }
    }
    
    /**
     * Matrise deger ekler/gunceller
     * @param row Satir indeksi
     * @param col Sutun indeksi
     * @param value Deger
     */
    public void set(int row, int col, T value) {
        validateIndex(row, col);
        long index = getIndex(row, col);
        
        if (value == null || value.equals(defaultValue)) {
            // Varsayilan deger ise kaldir
            if (elements.containsKey(index)) {
                elements.remove(index);
                nonZeroCount--;
            }
        } else {
            if (!elements.containsKey(index)) {
                nonZeroCount++;
            }
            elements.put(index, value);
        }
    }
    
    /**
     * Belirtilen pozisyondaki degeri alir
     * @param row Satir indeksi
     * @param col Sutun indeksi
     * @return Deger (yoksa varsayilan deger)
     */
    public T get(int row, int col) {
        validateIndex(row, col);
        long index = getIndex(row, col);
        return elements.getOrDefault(index, defaultValue);
    }
    
    /**
     * Belirtilen pozisyondaki degeri siler
     * @param row Satir indeksi
     * @param col Sutun indeksi
     * @return Silinen deger
     */
    public T remove(int row, int col) {
        validateIndex(row, col);
        long index = getIndex(row, col);
        T value = elements.remove(index);
        if (value != null) {
            nonZeroCount--;
        }
        return value;
    }
    
    /**
     * Pozisyonda deger var mi kontrol eder
     * @param row Satir indeksi
     * @param col Sutun indeksi
     * @return true eger varsayilan olmayan deger varsa
     */
    public boolean contains(int row, int col) {
        validateIndex(row, col);
        return elements.containsKey(getIndex(row, col));
    }
    
    /**
     * Sifir olmayan eleman sayisini dondurur
     * @return Non-zero eleman sayisi
     */
    public int getNonZeroCount() {
        return nonZeroCount;
    }
    
    /**
     * Matrisin seyreklik oranini hesaplar
     * @return Seyreklik orani (0-1 arasi)
     */
    public double getSparsity() {
        long totalElements = (long) rows * cols;
        return 1.0 - ((double) nonZeroCount / totalElements);
    }
    
    /**
     * Satir sayisini dondurur
     * @return Satir sayisi
     */
    public int getRows() {
        return rows;
    }
    
    /**
     * Sutun sayisini dondurur
     * @return Sutun sayisi
     */
    public int getCols() {
        return cols;
    }
    
    /**
     * Belirli bir satirdaki tum sifir olmayan degerleri alir
     * @param row Satir indeksi
     * @return (Sutun, Deger) cifti listesi
     */
    public List<Map.Entry<Integer, T>> getRow(int row) {
        if (row < 0 || row >= rows) {
            throw new IndexOutOfBoundsException("Gecersiz satir: " + row);
        }
        
        List<Map.Entry<Integer, T>> result = new ArrayList<>();
        
        for (int col = 0; col < cols; col++) {
            long index = getIndex(row, col);
            if (elements.containsKey(index)) {
                final int c = col;
                final T v = elements.get(index);
                result.add(new Map.Entry<Integer, T>() {
                    public Integer getKey() { return c; }
                    public T getValue() { return v; }
                    public T setValue(T value) { throw new UnsupportedOperationException(); }
                });
            }
        }
        
        return result;
    }
    
    /**
     * Belirli bir sutundaki tum sifir olmayan degerleri alir
     * @param col Sutun indeksi
     * @return (Satir, Deger) cifti listesi
     */
    public List<Map.Entry<Integer, T>> getColumn(int col) {
        if (col < 0 || col >= cols) {
            throw new IndexOutOfBoundsException("Gecersiz sutun: " + col);
        }
        
        List<Map.Entry<Integer, T>> result = new ArrayList<>();
        
        for (int row = 0; row < rows; row++) {
            long index = getIndex(row, col);
            if (elements.containsKey(index)) {
                final int r = row;
                final T v = elements.get(index);
                result.add(new Map.Entry<Integer, T>() {
                    public Integer getKey() { return r; }
                    public T getValue() { return v; }
                    public T setValue(T value) { throw new UnsupportedOperationException(); }
                });
            }
        }
        
        return result;
    }
    
    /**
     * Matrisin transpozesini alir
     * @return Transpoze matris
     */
    public SparseMatrix<T> transpose() {
        SparseMatrix<T> result = new SparseMatrix<>(cols, rows, defaultValue);
        
        for (Map.Entry<Long, T> entry : elements.entrySet()) {
            long index = entry.getKey();
            int row = (int) (index / cols);
            int col = (int) (index % cols);
            result.set(col, row, entry.getValue());
        }
        
        return result;
    }
    
    /**
     * Matrisi temizler
     */
    public void clear() {
        elements.clear();
        nonZeroCount = 0;
    }
    
    /**
     * Matris bos mu kontrol eder
     * @return true eger matris bos ise
     */
    public boolean isEmpty() {
        return nonZeroCount == 0;
    }
    
    /**
     * Tum sifir olmayan elemanlari liste olarak dondurur
     * @return (Satir, Sutun, Deger) uclusu listesi
     */
    public List<int[]> getNonZeroElements() {
        List<int[]> result = new ArrayList<>();
        
        for (Map.Entry<Long, T> entry : elements.entrySet()) {
            long index = entry.getKey();
            int row = (int) (index / cols);
            int col = (int) (index % cols);
            result.add(new int[]{row, col});
        }
        
        return result;
    }
    
    /**
     * Bellek kullanimini byte olarak tahmin eder
     * @return Tahmini bellek kullanimi
     */
    public long estimateMemoryUsage() {
        // HashMap overhead + her entry icin Long key (8 byte) + Object reference
        return 40 + (long) nonZeroCount * 40; // Yaklaşık deger
    }
    
    /**
     * Tam (dense) matris olarak bellek kullanimini hesaplar
     * @return Dense matris bellek kullanimi
     */
    public long denseMemoryUsage() {
        return (long) rows * cols * 8; // Object reference boyutu
    }
    
    /**
     * Matrisin kopyasini olusturur
     * @return Kopya matris
     */
    public SparseMatrix<T> copy() {
        SparseMatrix<T> result = new SparseMatrix<>(rows, cols, defaultValue);
        result.elements.putAll(this.elements);
        result.nonZeroCount = this.nonZeroCount;
        return result;
    }
    
    /**
     * Iki matrisin toplamini hesaplar (Integer tipi icin)
     * @param other Diger matris
     * @return Toplam matrisi
     */
    @SuppressWarnings("unchecked")
    public SparseMatrix<T> add(SparseMatrix<T> other) {
        if (this.rows != other.rows || this.cols != other.cols) {
            throw new IllegalArgumentException("Matris boyutlari eslesmiyor!");
        }
        
        SparseMatrix<T> result = this.copy();
        
        for (Map.Entry<Long, T> entry : other.elements.entrySet()) {
            long index = entry.getKey();
            int row = (int) (index / cols);
            int col = (int) (index % cols);
            
            T currentValue = result.elements.get(index);
            T otherValue = entry.getValue();
            
            // Integer toplama
            if (currentValue instanceof Integer && otherValue instanceof Integer) {
                Integer sum = (Integer) currentValue + (Integer) otherValue;
                result.set(row, col, (T) sum);
            } else if (currentValue == null) {
                result.set(row, col, otherValue);
            }
        }
        
        return result;
    }
    
    /**
     * Matrisin string temsilini dondurur (kucuk matrisler icin)
     * @return Matris gosterimi
     */
    public String toFullString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SparseMatrix ").append(rows).append("x").append(cols);
        sb.append(" (Non-zero: ").append(nonZeroCount).append(")\n");
        
        if (rows <= 20 && cols <= 20) {
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    T value = get(i, j);
                    sb.append(value == null ? "." : value);
                    sb.append("\t");
                }
                sb.append("\n");
            }
        } else {
            sb.append("(Matris cok buyuk, tam gosterim yapilmiyor)\n");
        }
        
        return sb.toString();
    }
    
    @Override
    public String toString() {
        return String.format("SparseMatrix{%dx%d, nonZero=%d, sparsity=%.2f%%}",
                rows, cols, nonZeroCount, getSparsity() * 100);
    }
    
    // ==================== TASK-USER ASSIGNMENT MATRIX ====================
    
    /**
     * Gorev-Kullanici atama matrisi icin ozel sinif.
     * Hangi kullanicinin hangi gorevlere atandigini verimli sekilde takip eder.
     */
    public static class TaskUserMatrix implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private SparseMatrix<Integer> matrix;
        private Map<Integer, String> taskIdToName;
        private Map<Integer, String> userIdToName;
        private int taskCount;
        private int userCount;
        
        public TaskUserMatrix(int maxTasks, int maxUsers) {
            this.matrix = new SparseMatrix<>(maxTasks, maxUsers, 0);
            this.taskIdToName = new HashMap<>();
            this.userIdToName = new HashMap<>();
            this.taskCount = 0;
            this.userCount = 0;
        }
        
        /**
         * Gorev ekler
         * @param taskId Gorev ID
         * @param taskName Gorev adi
         */
        public void addTask(int taskId, String taskName) {
            taskIdToName.put(taskId, taskName);
            taskCount++;
        }
        
        /**
         * Kullanici ekler
         * @param userId Kullanici ID
         * @param userName Kullanici adi
         */
        public void addUser(int userId, String userName) {
            userIdToName.put(userId, userName);
            userCount++;
        }
        
        /**
         * Kullaniciyi goreve atar
         * @param taskId Gorev ID
         * @param userId Kullanici ID
         */
        public void assignTask(int taskId, int userId) {
            matrix.set(taskId, userId, 1);
        }
        
        /**
         * Atama iptal eder
         * @param taskId Gorev ID
         * @param userId Kullanici ID
         */
        public void unassignTask(int taskId, int userId) {
            matrix.set(taskId, userId, 0);
        }
        
        /**
         * Kullanici goreve atanmis mi kontrol eder
         * @param taskId Gorev ID
         * @param userId Kullanici ID
         * @return true eger atanmissa
         */
        public boolean isAssigned(int taskId, int userId) {
            Integer value = matrix.get(taskId, userId);
            return value != null && value == 1;
        }
        
        /**
         * Kullanicinin atandigi gorev sayisini dondurur
         * @param userId Kullanici ID
         * @return Gorev sayisi
         */
        public int getTaskCountForUser(int userId) {
            int count = 0;
            for (Map.Entry<Integer, Integer> entry : matrix.getColumn(userId)) {
                if (entry.getValue() == 1) {
                    count++;
                }
            }
            return count;
        }
        
        /**
         * Goreve atanan kullanici sayisini dondurur
         * @param taskId Gorev ID
         * @return Kullanici sayisi
         */
        public int getUserCountForTask(int taskId) {
            int count = 0;
            for (Map.Entry<Integer, Integer> entry : matrix.getRow(taskId)) {
                if (entry.getValue() == 1) {
                    count++;
                }
            }
            return count;
        }
        
        /**
         * Toplam atama sayisini dondurur
         * @return Atama sayisi
         */
        public int getTotalAssignments() {
            return matrix.getNonZeroCount();
        }
        
        /**
         * Gorev sayisi
         * @return Gorev sayisi
         */
        public int getTaskCount() {
            return taskCount;
        }
        
        /**
         * Kullanici sayisi
         * @return Kullanici sayisi
         */
        public int getUserCount() {
            return userCount;
        }
        
        @Override
        public String toString() {
            return String.format("TaskUserMatrix{tasks=%d, users=%d, assignments=%d}",
                    taskCount, userCount, getTotalAssignments());
        }
    }
}

