/**
 * @file FileOperations.java
 * @brief File operations implementation including indexing and compression.
 */
package com.TEAM.Pmanagement;

import java.io.*;
import java.nio.file.*;
import java.util.*;

/**
 * File operations class - Binary file read/write, data compression and
 * fast search techniques (Progressive Overflow, Linear Probing, Double
 * Hashing).
 */
public class FileOperations implements Serializable {
    /** Serial version UID for serialization. */
    private static final long serialVersionUID = 1L;

    /** Base directory for file storage. */
    private String baseDirectory;

    /**
     * Creates FileOperations with default directory
     */
    public FileOperations() {
        this(".");
    }

    /**
     * Creates FileOperations with specified directory
     * 
     * @param baseDirectory Base directory
     */
    public FileOperations(String baseDirectory) {
        this.baseDirectory = baseDirectory;
    }

    // ==================== BINARY FILE OPERATIONS ====================

    /**
     * Writes object to binary file
     * 
     * @param obj      Object to write
     * @param filename File name
     * @return true if successful
     */
    public boolean writeObject(Object obj, String filename) {
        // Use ObjectOutputStream for binary serialization
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(getFullPath(filename)))) {
            oos.writeObject(obj);
            return true;
        } catch (IOException e) {
            // Log error if write fails (e.g., permission denied, disk full)
            System.err.println("Write error: " + e.getMessage());
            return false;
        }
    }

    /**
     * Reads object from binary file
     * 
     * @param filename File name
     * @return Read object (null on error)
     */
    public Object readObject(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(getFullPath(filename)))) {
            return ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Read error: " + e.getMessage());
            return null;
        }
    }

    /**
     * Writes project list to file
     * 
     * @param projects Project list
     * @param filename File name
     * @return true if successful
     */
    public boolean writeProjects(List<Project> projects, String filename) {
        return writeObject(projects, filename);
    }

    /**
     * Reads project list from file
     * 
     * @param filename File name
     * @return Project list
     */
    @SuppressWarnings("unchecked")
    public List<Project> readProjects(String filename) {
        Object obj = readObject(filename);
        if (obj instanceof List) {
            return (List<Project>) obj;
        }
        return new ArrayList<>();
    }

    /**
     * Writes user list to file
     * 
     * @param users    User list
     * @param filename File name
     * @return true if successful
     */
    public boolean writeUsers(List<User> users, String filename) {
        return writeObject(users, filename);
    }

    /**
     * Reads user list from file
     * 
     * @param filename File name
     * @return User list
     */
    @SuppressWarnings("unchecked")
    public List<User> readUsers(String filename) {
        Object obj = readObject(filename);
        if (obj instanceof List) {
            return (List<User>) obj;
        }
        return new ArrayList<>();
    }

    // ==================== TEXT FILE OPERATIONS ====================

    /**
     * Writes text to file
     * 
     * @param content  Content
     * @param filename File name
     * @return true if successful
     */
    public boolean writeText(String content, String filename) {
        try {
            Files.write(Paths.get(getFullPath(filename)), content.getBytes());
            return true;
        } catch (IOException e) {
            System.err.println("Write error: " + e.getMessage());
            return false;
        }
    }

    /**
     * Reads text from file
     * 
     * @param filename File name
     * @return File content
     */
    public String readText(String filename) {
        try {
            return new String(Files.readAllBytes(Paths.get(getFullPath(filename))));
        } catch (IOException e) {
            System.err.println("Read error: " + e.getMessage());
            return "";
        }
    }

    /**
     * Writes lines to file
     * 
     * @param lines    Lines
     * @param filename File name
     * @return true if successful
     */
    public boolean writeLines(List<String> lines, String filename) {
        try {
            Files.write(Paths.get(getFullPath(filename)), lines);
            return true;
        } catch (IOException e) {
            System.err.println("Write error: " + e.getMessage());
            return false;
        }
    }

    /**
     * Reads lines from file
     * 
     * @param filename File name
     * @return Line list
     */
    public List<String> readLines(String filename) {
        try {
            return Files.readAllLines(Paths.get(getFullPath(filename)));
        } catch (IOException e) {
            System.err.println("Read error: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    // ==================== CSV OPERATIONS ====================

    /**
     * Exports projects to CSV format
     * 
     * @param projects Project list
     * @param filename File name
     * @return true if successful
     */
    public boolean exportProjectsToCSV(List<Project> projects, String filename) {
        List<String> lines = new ArrayList<>();
        lines.add("ID,Project Name,Description,Task Count");

        for (Project p : projects) {
            lines.add(String.format("%d,\"%s\",\"%s\",%d",
                    p.getId(),
                    p.getProjectName().replace("\"", "\"\""),
                    p.getDescription().replace("\"", "\"\""),
                    p.getTasks().size()));
        }

        return writeLines(lines, filename);
    }

    /**
     * Exports tasks to CSV format
     * 
     * @param tasks    Task list
     * @param filename File name
     * @return true if successful
     */
    public boolean exportTasksToCSV(DoublyLinkedList<Task> tasks, String filename) {
        List<String> lines = new ArrayList<>();
        lines.add("ID,Task Name,Status,Assigned User");

        for (Task t : tasks) {
            String userName = t.getAssignedUser() != null ? t.getAssignedUser().getUsername() : "";
            lines.add(String.format("%d,\"%s\",\"%s\",\"%s\"",
                    t.getId(),
                    t.getName().replace("\"", "\"\""),
                    t.getStatus().replace("\"", "\"\""),
                    userName));
        }

        return writeLines(lines, filename);
    }

    // ==================== FILE UTILITY METHODS ====================

    /**
     * Checks if file exists
     * 
     * @param filename File name
     * @return true if file exists
     */
    public boolean fileExists(String filename) {
        return Files.exists(Paths.get(getFullPath(filename)));
    }

    /**
     * Deletes file
     * 
     * @param filename File name
     * @return true if successful
     */
    public boolean deleteFile(String filename) {
        try {
            return Files.deleteIfExists(Paths.get(getFullPath(filename)));
        } catch (IOException e) {
            System.err.println("Delete error: " + e.getMessage());
            return false;
        }
    }

    /**
     * Returns file size
     * 
     * @param filename File name
     * @return File size (bytes)
     */
    public long getFileSize(String filename) {
        try {
            return Files.size(Paths.get(getFullPath(filename)));
        } catch (IOException e) {
            return -1;
        }
    }

    /**
     * Creates directory
     * 
     * @param dirName Directory name
     * @return true if successful
     */
    public boolean createDirectory(String dirName) {
        try {
            Files.createDirectories(Paths.get(getFullPath(dirName)));
            return true;
        } catch (IOException e) {
            System.err.println("Directory creation error: " + e.getMessage());
            return false;
        }
    }

    /**
     * Lists files in directory
     * 
     * @param dirName Directory name
     * @return List of file names
     */
    public List<String> listFiles(String dirName) {
        List<String> files = new ArrayList<>();
        try {
            Files.list(Paths.get(getFullPath(dirName)))
                    .forEach(path -> files.add(path.getFileName().toString()));
        } catch (IOException e) {
            System.err.println("Listing error: " + e.getMessage());
        }
        return files;
    }

    /**
     * Copies file
     * 
     * @param source      Source file
     * @param destination Destination file
     * @return true if successful
     */
    public boolean copyFile(String source, String destination) {
        try {
            Files.copy(Paths.get(getFullPath(source)),
                    Paths.get(getFullPath(destination)),
                    StandardCopyOption.REPLACE_EXISTING);
            return true;
        } catch (IOException e) {
            System.err.println("Copy error: " + e.getMessage());
            return false;
        }
    }

    /**
     * Moves file
     * 
     * @param source      Source file
     * @param destination Destination file
     * @return true if successful
     */
    public boolean moveFile(String source, String destination) {
        try {
            Files.move(Paths.get(getFullPath(source)),
                    Paths.get(getFullPath(destination)),
                    StandardCopyOption.REPLACE_EXISTING);
            return true;
        } catch (IOException e) {
            System.err.println("Move error: " + e.getMessage());
            return false;
        }
    }

    /**
     * Returns full file path.
     * 
     * @param filename File name or relative path
     * @return Full absolute path
     */
    private String getFullPath(String filename) {
        if (filename.startsWith("/") || filename.contains(":")) {
            return filename; // Already full path
        }
        return baseDirectory + File.separator + filename;
    }

    /**
     * Returns base directory
     * 
     * @return Base directory
     */
    public String getBaseDirectory() {
        return baseDirectory;
    }

    /**
     * Sets base directory
     * 
     * @param baseDirectory New base directory
     */
    public void setBaseDirectory(String baseDirectory) {
        this.baseDirectory = baseDirectory;
    }

    // ==================== FILE INDEX WITH PROGRESSIVE OVERFLOW
    // ====================

    /**
     * File indexing class with Progressive Overflow.
     * Uses a primary area with overflow for collision resolution.
     */
    public static class FileIndex implements Serializable {
        /** Serial version UID. */
        private static final long serialVersionUID = 1L;

        /** Primary storage area */
        private String[] primaryArea;
        /** Overflow storage area */
        private String[] overflowArea;
        /** Size of primary area */
        private int primarySize;
        /** Size of overflow area */
        private int overflowSize;
        /** Number of elements in primary area */
        private int primaryUsed;
        /** Number of elements in overflow area */
        private int overflowUsed;

        /**
         * Creates a FileIndex with specified primary and overflow sizes.
         * 
         * @param primarySize  Size of primary area
         * @param overflowSize Size of overflow area
         */
        public FileIndex(int primarySize, int overflowSize) {
            this.primarySize = primarySize;
            this.overflowSize = overflowSize;
            this.primaryArea = new String[primarySize];
            this.overflowArea = new String[overflowSize];
            this.primaryUsed = 0;
            this.overflowUsed = 0;
        }

        /**
         * Calculates hash index for a key.
         * 
         * @param key Key string
         * @return Hash index
         */
        private int hash(String key) {
            return Math.abs(key.hashCode()) % primarySize;
        }

        /**
         * Inserts key into index
         * 
         * @param key Key
         * @return true if successful
         */
        public boolean insert(String key) {
            int index = hash(key);

            // Search for empty space in primary area (perfect hash or first collision)
            if (primaryArea[index] == null) {
                primaryArea[index] = key;
                primaryUsed++;
                return true;
            }

            // Add to overflow area if primary slot is taken
            if (overflowUsed < overflowSize) {
                overflowArea[overflowUsed] = key;
                overflowUsed++;
                return true;
            }

            return false; // Both areas are full
        }

        /**
         * Searches for key
         * 
         * @param key Key
         * @return Index where found (-1 if not found)
         */
        public int search(String key) {
            int index = hash(key);

            // Search in primary area
            if (primaryArea[index] != null && primaryArea[index].equals(key)) {
                return index;
            }

            // Search in overflow area
            for (int i = 0; i < overflowUsed; i++) {
                if (overflowArea[i] != null && overflowArea[i].equals(key)) {
                    return primarySize + i;
                }
            }

            return -1;
        }

        /**
         * Deletes key
         * 
         * @param key Key
         * @return true if successful
         */
        public boolean delete(String key) {
            int index = hash(key);

            if (primaryArea[index] != null && primaryArea[index].equals(key)) {
                primaryArea[index] = null;
                primaryUsed--;
                return true;
            }

            for (int i = 0; i < overflowUsed; i++) {
                if (overflowArea[i] != null && overflowArea[i].equals(key)) {
                    overflowArea[i] = null;
                    return true;
                }
            }

            return false;
        }

        /**
         * Primary area load factor
         * 
         * @return Load factor
         */
        public double getPrimaryLoadFactor() {
            return (double) primaryUsed / primarySize;
        }

        /**
         * Overflow usage ratio
         * 
         * @return Usage ratio
         */
        public double getOverflowUsage() {
            return (double) overflowUsed / overflowSize;
        }

        /**
         * Total record count
         * 
         * @return Record count
         */
        public int getTotalRecords() {
            return primaryUsed + overflowUsed;
        }
    }

    // ==================== LINEAR QUOTIENT HASHING ====================

    /**
     * File indexing with Linear Quotient hashing.
     * Uses quotient of hash as step size for probing.
     */
    public static class LinearQuotientIndex implements Serializable {
        /** Serial version UID. */
        private static final long serialVersionUID = 1L;

        /** Hash table storage */
        private String[] table;
        /** Size of the table (always prime) */
        private int size;
        /** Number of elements in the table */
        private int used;

        /**
         * Creates a LinearQuotientIndex with specified size.
         * Size is rounded up to next prime.
         * 
         * @param size Initial size
         */
        public LinearQuotientIndex(int size) {
            this.size = nextPrime(size);
            this.table = new String[this.size];
            this.used = 0;
        }

        /**
         * Finds the next prime number.
         * 
         * @param n Starting number
         * @return Next prime number
         */
        private int nextPrime(int n) {
            while (!isPrime(n))
                n++;
            return n;
        }

        /**
         * Checks if a number is prime.
         * 
         * @param n Number to check
         * @return true if prime
         */
        private boolean isPrime(int n) {
            if (n < 2)
                return false;
            if (n == 2)
                return true;
            if (n % 2 == 0)
                return false;
            for (int i = 3; i * i <= n; i += 2) {
                if (n % i == 0)
                    return false;
            }
            return true;
        }

        /**
         * Computes hash index for a key.
         * 
         * @param key Key string
         * @return Hash index
         */
        private int hash(String key) {
            return Math.abs(key.hashCode()) % size;
        }

        /**
         * Calculates secondary hash (quotient) for linear quotient hashing.
         * 
         * @param key Key string
         * @return Step size (quotient)
         */
        private int quotient(String key) {
            int q = Math.abs(key.hashCode()) / size;
            return q == 0 ? 1 : q; // Cannot be 0
        }

        /**
         * Inserts a key into the index using Linear Quotient Hashing.
         * 
         * @param key Key to insert
         * @return true if successful, false if full
         */
        public boolean insert(String key) {
            if (used >= size * 0.8)
                return false; // 80% fullness limit

            int index = hash(key);
            int step = quotient(key);

            while (table[index] != null) {
                if (table[index].equals(key))
                    return true; // Already exists
                index = (index + step) % size;
            }

            table[index] = key;
            used++;
            return true;
        }

        /**
         * Searches for a key in the index.
         * 
         * @param key Key to search
         * @return Index if found, -1 otherwise
         */
        public int search(String key) {
            int index = hash(key);
            int step = quotient(key); // Step size is constant for a given key
            int startIndex = index;

            while (table[index] != null) {
                // Return index if key matches
                if (table[index].equals(key))
                    return index;
                // Move to next slot using the step size
                index = (index + step) % size;
                // Stop if we've wrapped around back to start
                if (index == startIndex)
                    break;
            }

            return -1;
        }

        /**
         * Deletes a key from the index.
         * 
         * @param key Key to delete
         * @return true if successful
         */
        public boolean delete(String key) {
            int index = search(key);
            if (index != -1) {
                table[index] = null;
                used--;
                return true;
            }
            return false;
        }

        /**
         * Returns the table size.
         * 
         * @return Table size
         */
        public int getSize() {
            return size;
        }

        /**
         * Returns the number of used slots.
         * 
         * @return Used count
         */
        public int getUsed() {
            return used;
        }

        /**
         * Returns the load factor.
         * 
         * @return Load factor
         */
        public double getLoadFactor() {
            return (double) used / size;
        }
    }

    // ==================== BRENT'S METHOD ====================

    /**
     * Hashing with Brent's Method.
     * Optimizes probe length by potentially moving existing elements.
     */
    public static class BrentHashIndex implements Serializable {
        /** Serial version UID. */
        private static final long serialVersionUID = 1L;

        /** Hash table storage */
        private String[] table;
        /** Size of the table */
        private int size;
        /** Number of elements in the table */
        private int used;

        /**
         * Creates a BrentHashIndex with specified size.
         * 
         * @param size Table size
         */
        public BrentHashIndex(int size) {
            this.size = size;
            this.table = new String[size];
            this.used = 0;
        }

        /**
         * Computes primary hash index for a key.
         * 
         * @param key Key string
         * @return Hash index
         */
        private int hash(String key) {
            return Math.abs(key.hashCode()) % size;
        }

        /**
         * Secondary hash function for Brent's method step calculation.
         * 
         * @param key Key string
         * @return Step size
         */
        private int hash2(String key) {
            return 1 + (Math.abs(key.hashCode()) % (size - 1));
        }

        /**
         * Inserts a key using Brent's Method optimization.
         * Moves existing elements if it reduces total probe length.
         * 
         * @param key Key to insert
         * @return true if successful
         */
        public boolean insert(String key) {
            if (used >= size * 0.8)
                return false;

            int index = hash(key);
            int step = hash2(key);

            if (table[index] == null) {
                table[index] = key;
                used++;
                return true;
            }

            // Brent's optimization: is it better to move existing element?
            String existingKey = table[index];
            int existingStep = hash2(existingKey);
            int newPos = (index + step) % size;
            int existingNewPos = (index + existingStep) % size;

            // If there's a better position for new element
            if (table[newPos] == null) {
                table[newPos] = key;
                used++;
                return true;
            }

            // If it's better to move existing element to reduce total probe length
            if (table[existingNewPos] == null) {
                table[existingNewPos] = existingKey;
                table[index] = key;
                used++;
                return true;
            }

            // Normal linear probing
            while (table[newPos] != null) {
                newPos = (newPos + step) % size;
                if (newPos == index)
                    return false;
            }

            table[newPos] = key;
            used++;
            return true;
        }

        /**
         * Searches for a key in the Brent's Hash Index.
         * 
         * @param key Key to search
         * @return Index if found, -1 otherwise
         */
        public int search(String key) {
            int index = hash(key);
            int step = hash2(key);
            int startIndex = index;

            while (table[index] != null) {
                if (table[index].equals(key))
                    return index;
                index = (index + step) % size;
                if (index == startIndex)
                    break;
            }

            return -1;
        }

        /**
         * Deletes a key from the Brent's Hash Index.
         * 
         * @param key Key to delete
         * @return true if successful
         */
        public boolean delete(String key) {
            int index = search(key);
            if (index != -1) {
                table[index] = null;
                used--;
                return true;
            }
            return false;
        }

        /**
         * Returns the table size.
         * 
         * @return Table size
         */
        public int getSize() {
            return size;
        }

        /**
         * Returns the number of used slots.
         * 
         * @return Used count
         */
        public int getUsed() {
            return used;
        }
    }

    /**
     * Returns string representation.
     * 
     * @return String representation.
     */
    @Override
    public String toString() {
        return "FileOperations{baseDirectory='" + baseDirectory + "'}";
    }
}
