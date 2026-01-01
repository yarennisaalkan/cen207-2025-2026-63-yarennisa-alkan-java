/**
 * @file SparseMatrix.java
 * @brief Sparse matrix implementation.
 */
package com.TEAM.Pmanagement;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Sparse Matrix implementation.
 * Provides memory savings for matrices containing many zero values.
 * Suitable for task-user assignment matrices or map/grid applications.
 * 
 * @param <T> Matrix element type
 */
public class SparseMatrix<T> implements Serializable {
    /** Serialization version UID */
    private static final long serialVersionUID = 1L;

    /** Number of rows in the matrix */
    private int rows;
    /** Number of columns in the matrix */
    private int cols;
    /** Map storing non-default elements: (row * cols + col) -> value */
    private Map<Long, T> elements;
    /** Default value for unset elements */
    private T defaultValue;
    /** Count of non-default elements */
    private int nonZeroCount;

    /**
     * Creates sparse matrix with specified size
     * 
     * @param rows Number of rows
     * @param cols Number of columns
     */
    public SparseMatrix(int rows, int cols) {
        this(rows, cols, null);
    }

    /**
     * Creates sparse matrix with specified size and default value
     * 
     * @param rows         Number of rows
     * @param cols         Number of columns
     * @param defaultValue Default value
     */
    public SparseMatrix(int rows, int cols, T defaultValue) {
        if (rows <= 0 || cols <= 0) {
            throw new IllegalArgumentException("Dimensions must be positive!");
        }
        this.rows = rows;
        this.cols = cols;
        this.defaultValue = defaultValue;
        this.elements = new HashMap<>();
        this.nonZeroCount = 0;
    }

    /**
     * Calculates single index from coordinates
     */
    /**
     * Calculates single index from coordinates.
     * Maps 2D coordinates to 1D index.
     * 
     * @param row Row index
     * @param col Column index
     * @return 1D index
     */
    private long getIndex(int row, int col) {
        // Map 2D (row, col) to 1D index using row-major ordering formula
        return (long) row * cols + col;
    }

    /**
     * Validates if index is valid
     */
    /**
     * Validates if index is within bounds.
     * 
     * @param row Row index
     * @param col Column index
     * @throws IndexOutOfBoundsException if index is invalid
     */
    private void validateIndex(int row, int col) {
        if (row < 0 || row >= rows || col < 0 || col >= cols) {
            throw new IndexOutOfBoundsException(
                    String.format("Invalid index: (%d, %d), Matrix size: %dx%d", row, col, rows, cols));
        }
    }

    /**
     * Adds/updates value in matrix
     * 
     * @param row   Row index
     * @param col   Column index
     * @param value Value
     */
    public void set(int row, int col, T value) {
        validateIndex(row, col);
        long index = getIndex(row, col);

        if (value == null || value.equals(defaultValue)) {
            // Remove if default value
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
     * Gets value at specified position
     * 
     * @param row Row index
     * @param col Column index
     * @return Value (default value if not exists)
     */
    public T get(int row, int col) {
        validateIndex(row, col);
        long index = getIndex(row, col);
        return elements.getOrDefault(index, defaultValue);
    }

    /**
     * Removes value at specified position
     * 
     * @param row Row index
     * @param col Column index
     * @return Removed value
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
     * Checks if value exists at position
     * 
     * @param row Row index
     * @param col Column index
     * @return true if non-default value exists
     */
    public boolean contains(int row, int col) {
        validateIndex(row, col);
        return elements.containsKey(getIndex(row, col));
    }

    /**
     * Returns number of non-zero elements
     * 
     * @return Non-zero element count
     */
    public int getNonZeroCount() {
        return nonZeroCount;
    }

    /**
     * Calculates matrix sparsity ratio
     * 
     * @return Sparsity ratio (0-1 range)
     */
    public double getSparsity() {
        long totalElements = (long) rows * cols;
        // Ratio of zero (default) elements to total elements
        return 1.0 - ((double) nonZeroCount / totalElements);
    }

    /**
     * Returns number of rows
     * 
     * @return Number of rows
     */
    public int getRows() {
        return rows;
    }

    /**
     * Returns number of columns
     * 
     * @return Number of columns
     */
    public int getCols() {
        return cols;
    }

    /**
     * Gets all non-zero values in a specific row
     * 
     * @param row Row index
     * @return List of (Column, Value) pairs
     */
    public List<Map.Entry<Integer, T>> getRow(int row) {
        if (row < 0 || row >= rows) {
            throw new IndexOutOfBoundsException("Invalid row: " + row);
        }

        List<Map.Entry<Integer, T>> result = new ArrayList<>();

        for (int col = 0; col < cols; col++) {
            long index = getIndex(row, col);
            if (elements.containsKey(index)) {
                final int c = col;
                final T v = elements.get(index);
                result.add(new Map.Entry<Integer, T>() {
                    /** {@inheritDoc} */
                    public Integer getKey() {
                        return c;
                    }

                    /** {@inheritDoc} */
                    public T getValue() {
                        return v;
                    }

                    /** {@inheritDoc} */
                    public T setValue(T value) {
                        throw new UnsupportedOperationException();
                    }
                });
            }
        }

        return result;
    }

    /**
     * Gets all non-zero values in a specific column
     * 
     * @param col Column index
     * @return List of (Row, Value) pairs
     */
    public List<Map.Entry<Integer, T>> getColumn(int col) {
        if (col < 0 || col >= cols) {
            throw new IndexOutOfBoundsException("Invalid column: " + col);
        }

        List<Map.Entry<Integer, T>> result = new ArrayList<>();

        for (int row = 0; row < rows; row++) {
            long index = getIndex(row, col);
            if (elements.containsKey(index)) {
                final int r = row;
                final T v = elements.get(index);
                result.add(new Map.Entry<Integer, T>() {
                    /** {@inheritDoc} */
                    public Integer getKey() {
                        return r;
                    }

                    /** {@inheritDoc} */
                    public T getValue() {
                        return v;
                    }

                    /** {@inheritDoc} */
                    public T setValue(T value) {
                        throw new UnsupportedOperationException();
                    }
                });
            }
        }

        return result;
    }

    /**
     * Gets matrix transpose
     * 
     * @return Transpose matrix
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
     * Clears the matrix
     */
    public void clear() {
        elements.clear();
        nonZeroCount = 0;
    }

    /**
     * Checks if matrix is empty
     * 
     * @return true if matrix is empty
     */
    public boolean isEmpty() {
        return nonZeroCount == 0;
    }

    /**
     * Returns all non-zero elements as list
     * 
     * @return List of (Row, Column, Value) triplets
     */
    public List<int[]> getNonZeroElements() {
        List<int[]> result = new ArrayList<>();

        for (Map.Entry<Long, T> entry : elements.entrySet()) {
            long index = entry.getKey();
            int row = (int) (index / cols);
            int col = (int) (index % cols);
            result.add(new int[] { row, col });
        }

        return result;
    }

    /**
     * Estimates memory usage in bytes
     * 
     * @return Estimated memory usage
     */
    public long estimateMemoryUsage() {
        // HashMap overhead + Long key (8 bytes) + Object reference for each entry
        return 40 + (long) nonZeroCount * 40; // Approximate value
    }

    /**
     * Calculates memory usage as full (dense) matrix
     * 
     * @return Dense matrix memory usage
     */
    public long denseMemoryUsage() {
        return (long) rows * cols * 8; // Object reference size
    }

    /**
     * Creates copy of matrix
     * 
     * @return Copy matrix
     */
    public SparseMatrix<T> copy() {
        SparseMatrix<T> result = new SparseMatrix<>(rows, cols, defaultValue);
        result.elements.putAll(this.elements);
        result.nonZeroCount = this.nonZeroCount;
        return result;
    }

    /**
     * Calculates sum of two matrices (for Integer type)
     * 
     * @param other Other matrix
     * @return Sum matrix
     */
    @SuppressWarnings("unchecked")
    public SparseMatrix<T> add(SparseMatrix<T> other) {
        if (other == null) {
            throw new IllegalArgumentException("Matrix cannot be null");
        }
        if (this.rows != other.rows || this.cols != other.cols) {
            throw new IllegalArgumentException("Matrices must have same dimensions");
        }

        SparseMatrix<T> result = this.copy();

        for (Map.Entry<Long, T> entry : other.elements.entrySet()) {
            long index = entry.getKey();
            int row = (int) (index / cols);
            int col = (int) (index % cols);

            T currentValue = result.elements.get(index);
            T otherValue = entry.getValue();

            // Integer addition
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
     * Returns string representation of matrix (for small matrices)
     * 
     * @return Matrix representation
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
            sb.append("(Matrix too large, full display not performed)\n");
        }

        return sb.toString();
    }

    /**
     * Returns string representation.
     * 
     * @return String representation.
     */
    @Override
    public String toString() {
        return String.format("SparseMatrix{%dx%d, nonZero=%d, sparsity=%.2f%%}",
                rows, cols, nonZeroCount, getSparsity() * 100);
    }

    // ==================== TASK-USER ASSIGNMENT MATRIX ====================

    /**
     * Special class for Task-User assignment matrix.
     * Efficiently tracks which user is assigned to which tasks.
     */
    public static class TaskUserMatrix implements Serializable {
        /** Serialization version UID */
        private static final long serialVersionUID = 1L;

        /** Internal sparse matrix for assignments */
        private SparseMatrix<Integer> matrix;
        /** Map of task IDs to names */
        private Map<Integer, String> taskIdToName;
        /** Map of user IDs to names */
        private Map<Integer, String> userIdToName;
        /** Number of tasks added */
        private int taskCount;
        /** Number of users added */
        private int userCount;

        /**
         * Creates a TaskUserMatrix with specified capacity.
         * 
         * @param maxTasks Maximum number of tasks
         * @param maxUsers Maximum number of users
         */
        public TaskUserMatrix(int maxTasks, int maxUsers) {
            this.matrix = new SparseMatrix<>(maxTasks, maxUsers, 0);
            this.taskIdToName = new HashMap<>();
            this.userIdToName = new HashMap<>();
            this.taskCount = 0;
            this.userCount = 0;
        }

        /**
         * Adds task
         * 
         * @param taskId   Task ID
         * @param taskName Task name
         */
        public void addTask(int taskId, String taskName) {
            taskIdToName.put(taskId, taskName);
            taskCount++;
        }

        /**
         * Adds user
         * 
         * @param userId   User ID
         * @param userName User name
         */
        public void addUser(int userId, String userName) {
            userIdToName.put(userId, userName);
            userCount++;
        }

        /**
         * Assigns user to task
         * 
         * @param taskId Task ID
         * @param userId User ID
         */
        public void assignTask(int taskId, int userId) {
            matrix.set(taskId, userId, 1);
        }

        /**
         * Cancels assignment
         * 
         * @param taskId Task ID
         * @param userId User ID
         */
        public void unassignTask(int taskId, int userId) {
            matrix.set(taskId, userId, 0);
        }

        /**
         * Checks if user is assigned to task
         * 
         * @param taskId Task ID
         * @param userId User ID
         * @return true if assigned
         */
        public boolean isAssigned(int taskId, int userId) {
            Integer value = matrix.get(taskId, userId);
            return value != null && value == 1;
        }

        /**
         * Returns the number of tasks assigned to the user
         * 
         * @param userId User ID
         * @return Task count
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
         * Returns the number of users assigned to the task
         * 
         * @param taskId Task ID
         * @return User count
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
         * Returns total assignment count
         * 
         * @return Assignment count
         */
        public int getTotalAssignments() {
            return matrix.getNonZeroCount();
        }

        /**
         * Task count
         * 
         * @return Task count
         */
        public int getTaskCount() {
            return taskCount;
        }

        /**
         * User count
         * 
         * @return User count
         */
        public int getUserCount() {
            return userCount;
        }

        /**
         * Returns string representation.
         * 
         * @return String representation.
         */
        @Override
        public String toString() {
            return String.format("TaskUserMatrix{tasks=%d, users=%d, assignments=%d}",
                    taskCount, userCount, getTotalAssignments());
        }
    }
}
