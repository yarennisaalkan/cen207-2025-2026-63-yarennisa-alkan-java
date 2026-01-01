/**
 * @file HuffmanCoding.java
 * @brief Huffman coding algorithm for data compression source file.
 */
package com.TEAM.Pmanagement;

import java.io.Serializable;
import java.util.*;

/**
 * Huffman Coding Algorithm - Lossless data compression.
 * Used to compress and decompress project data.
 */
public class HuffmanCoding implements Serializable {
    /** Serialization version UID */
    private static final long serialVersionUID = 1L;
    
    /** Root node of the built Huffman tree. */
    private HuffmanNode root;
    
    /** Map containing the generated Huffman codes for each character (Character -> Binary String). */
    private Map<Character, String> huffmanCodes;
    
    /** Reverse map for fast decoding (Binary String -> Character). */
    private Map<String, Character> reverseHuffmanCodes;
    
    /**
     * Huffman tree node class.
     * Represents a single node in the Huffman encoding tree, containing either a character (leaf) 
     * or being a parent to two other nodes (internal).
     * Implements Comparable to allow sorting by frequency in the PriorityQueue.
     */
    public static class HuffmanNode implements Comparable<HuffmanNode>, Serializable {
        /** Serialization version UID */
        private static final long serialVersionUID = 1L;
        
        /** Character stored in this node. Only valid if node is a leaf (null char '\0' used for internal nodes). */
        char character;
        
        /** Frequency count of the character in the input text. Used for building the optimal tree. */
        int frequency;
        
        /** Reference to the left child node (represents bit '0'). */
        HuffmanNode left;
        
        /** Reference to the right child node (represents bit '1'). */
        HuffmanNode right;
        
        /**
         * Constructs a leaf Huffman Node.
         * @param character The character to store
         * @param frequency The frequency count of this character
         */
        public HuffmanNode(char character, int frequency) {
            this.character = character;
            this.frequency = frequency;
            this.left = null;
            this.right = null;
        }
        
        /**
         * Constructs an internal Huffman Node.
         * Used when merging two nodes during tree construction.
         * 
         * @param frequency The combined frequency of children
         * @param left The left child node
         * @param right The right child node
         */
        public HuffmanNode(int frequency, HuffmanNode left, HuffmanNode right) {
            this.character = '\0';
            this.frequency = frequency;
            this.left = left;
            this.right = right;
        }
        
        /**
         * Checks if this node is a leaf node (has no children).
         * @return true if both left and right children are null
         */
        public boolean isLeaf() {
            return left == null && right == null;
        }
        
        /**
         * Compares this node with another based on frequency.
         * Used by PriorityQueue to order nodes ascendingly (min-heap).
         * 
         * @param other The other HuffmanNode to compare with
         * @return Negative if this frequency is less, positive if greater, 0 if equal
         */
        @Override
        public int compareTo(HuffmanNode other) {
            return Integer.compare(this.frequency, other.frequency);
        }
        
        /**
         * Gets the character stored in this node.
         * @return The character
         */
        public char getCharacter() { return character; }
        
        /**
         * Gets the frequency of this node.
         * @return The frequency
         */
        public int getFrequency() { return frequency; }
        
        /**
         * Gets the left child node.
         * @return The left child
         */
        public HuffmanNode getLeft() { return left; }
        
        /**
         * Gets the right child node.
         * @return The right child
         */
        public HuffmanNode getRight() { return right; }
    }
    
    /**
     * Initializes Huffman Coding maps.
     */
    public HuffmanCoding() {
        this.huffmanCodes = new HashMap<>();
        this.reverseHuffmanCodes = new HashMap<>();
    }
    
    /**
     * Calculates the frequency of each character in the provided text.
     * Iterates through the text once (O(N)) to populate the frequency map.
     * 
     * @param text The input text to analyze
     * @return A Map where keys are characters and values are their occurrence counts
     */
    public Map<Character, Integer> calculateFrequency(String text) {
        Map<Character, Integer> frequency = new HashMap<>();
        
        if (text == null || text.isEmpty()) {
            return frequency;
        }
        
        for (char c : text.toCharArray()) {
            frequency.put(c, frequency.getOrDefault(c, 0) + 1);
        }
        
        return frequency;
    }
    
    /**
     * Builds the Huffman Tree based on character frequencies.
     * Uses a Priority PriorityQueue (Min-Heap) to repeatedly merge the two nodes with the lowest frequencies.
     * 
     * @param frequency The map of character frequencies
     * @return The root node of the constructed Huffman Tree
     */
    public HuffmanNode buildHuffmanTree(Map<Character, Integer> frequency) {
        if (frequency == null || frequency.isEmpty()) {
            return null;
        }
        
        // Create min-heap (Priority Queue)
        PriorityQueue<HuffmanNode> pq = new PriorityQueue<>();
        
        // Create leaf node for each character
        for (Map.Entry<Character, Integer> entry : frequency.entrySet()) {
            pq.add(new HuffmanNode(entry.getKey(), entry.getValue()));
        }
        
        // Merge until one node remains
        while (pq.size() > 1) {
            HuffmanNode left = pq.poll();
            HuffmanNode right = pq.poll();
            
            // Create new internal node
            HuffmanNode parent = new HuffmanNode(left.frequency + right.frequency, left, right);
            pq.add(parent);
        }
        
        this.root = pq.poll();
        return this.root;
    }
    
    /**
     * Generates Huffman codes by traversing the tree.
     * Populates the internal 'huffmanCodes' and 'reverseHuffmanCodes' maps.
     * Left traversal appends '0', right traversal appends '1'.
     * 
     * @param root The root node of the Huffman Tree
     */
    public void generateCodes(HuffmanNode root) {
        huffmanCodes.clear();
        reverseHuffmanCodes.clear();
        
        if (root != null) {
            generateCodesHelper(root, "");
        }
    }
    
    /**
     * Helper method to generate codes recursively (Pre-order traversal).
     * @param node Current traversal node
     * @param code The binary code string accumulated so far
     */
    private void generateCodesHelper(HuffmanNode node, String code) {
        if (node == null) {
            return;
        }
        
        if (node.isLeaf()) {
            // Special case for single character text
            String finalCode = code.isEmpty() ? "0" : code;
            huffmanCodes.put(node.character, finalCode);
            reverseHuffmanCodes.put(finalCode, node.character);
            return;
        }
        
        generateCodesHelper(node.left, code + "0");
        generateCodesHelper(node.right, code + "1");
    }
    
    /**
     * Compresses the input text using the generated Huffman codes.
     * First calculates frequencies and builds the tree, then encodes the text.
     * 
     * @param text The text string to compress
     * @return The compressed string composed of 0s and 1s
     */
    public String compress(String text) {
        if (text == null || text.isEmpty()) {
            return "";
        }
        
        // Build tree
        Map<Character, Integer> frequency = calculateFrequency(text);
        buildHuffmanTree(frequency);
        generateCodes(root);
        
        // Encode text
        StringBuilder compressed = new StringBuilder();
        for (char c : text.toCharArray()) {
            compressed.append(huffmanCodes.get(c));
        }
        
        return compressed.toString();
    }
    
    /**
     * Decompresses a binary string back to original text using the Huffman tree.
     * Traverses the tree from the root according to the bits (0=left, 1=right).
     * 
     * @param compressed The compressed binary string
     * @return The original original text
     */
    public String decompress(String compressed) {
        if (compressed == null || compressed.isEmpty() || root == null) {
            return "";
        }
        
        StringBuilder decompressed = new StringBuilder();
        HuffmanNode current = root;
        
        for (char bit : compressed.toCharArray()) {
            if (bit == '0') {
                current = current.left;
            } else {
                current = current.right;
            }
            
            // Special case for single character text
            if (current == null) {
                current = root;
            }
            
            if (current.isLeaf()) {
                decompressed.append(current.character);
                current = root;
            }
        }
        
        return decompressed.toString();
    }
    
    /**
     * Calculates compression ratio.
     * 
     * @param original Original text
     * @param compressed Compressed text
     * @return Compression ratio (as percentage)
     */
    public double getCompressionRatio(String original, String compressed) {
        if (original == null || original.isEmpty()) {
            return 0;
        }
        
        int originalBits = original.length() * 8; // Each character is 8 bits
        int compressedBits = compressed.length();
        
        return (1 - (double) compressedBits / originalBits) * 100;
    }
    
    /**
     * Returns Huffman codes.
     * 
     * @return Character-code map
     */
    public Map<Character, String> getHuffmanCodes() {
        return new HashMap<>(huffmanCodes);
    }
    
    /**
     * Returns root node of the tree.
     * 
     * @return Root node
     */
    public HuffmanNode getRoot() {
        return root;
    }
    
    /**
     * Calculates tree height.
     * 
     * @return Tree height
     */
    public int getTreeHeight() {
        return calculateHeight(root);
    }
    
    /**
     * Helper method to calculate tree height recursively.
     * @param node Current node
     * @return Height of subtree
     */
    private int calculateHeight(HuffmanNode node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(calculateHeight(node.left), calculateHeight(node.right));
    }
    
    /**
     * Calculates average code length.
     * 
     * @return Average code length
     */
    public double getAverageCodeLength() {
        if (huffmanCodes.isEmpty()) {
            return 0;
        }
        
        int totalLength = 0;
        for (String code : huffmanCodes.values()) {
            totalLength += code.length();
        }
        
        return (double) totalLength / huffmanCodes.size();
    }
    
    /**
     * Converts binary string to byte array (for real compression).
     * 
     * @param binaryString Binary string
     * @return Byte array
     */
    public byte[] binaryStringToBytes(String binaryString) {
        if (binaryString == null || binaryString.isEmpty()) {
            return new byte[0];
        }
        
        // Pad to multiple of 8
        int padding = 8 - (binaryString.length() % 8);
        if (padding < 8) {
            StringBuilder sb = new StringBuilder(binaryString);
            for (int i = 0; i < padding; i++) {
                sb.append('0');
            }
            binaryString = sb.toString();
        }
        
        byte[] bytes = new byte[binaryString.length() / 8];
        for (int i = 0; i < bytes.length; i++) {
            String byteStr = binaryString.substring(i * 8, (i + 1) * 8);
            bytes[i] = (byte) Integer.parseInt(byteStr, 2);
        }
        
        return bytes;
    }
    
    /**
     * Converts byte array to binary string.
     * 
     * @param bytes Byte array
     * @return Binary string
     */
    public String bytesToBinaryString(byte[] bytes) {
        if (bytes == null || bytes.length == 0) {
            return "";
        }
        
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            String byteStr = Integer.toBinaryString(b & 0xFF);
            // Pad to 8 bits
            while (byteStr.length() < 8) {
                byteStr = "0" + byteStr;
            }
            sb.append(byteStr);
        }
        
        return sb.toString();
    }
    
    /**
     * Compresses project data.
     * 
     * @param project Project to compress
     * @return Compressed data
     */
    public String compressProject(Project project) {
        if (project == null) {
            return "";
        }
        
        StringBuilder data = new StringBuilder();
        data.append(project.getProjectName()).append("|");
        data.append(project.getDescription()).append("|");
        
        for (Task task : project.getTasks()) {
            data.append(task.getName()).append(",");
            data.append(task.getStatus()).append(";");
        }
        
        return compress(data.toString());
    }
    
    /**
     * Returns Huffman codes as formatted string.
     * 
     * @return Formatted code table
     */
    public String getCodeTable() {
        StringBuilder sb = new StringBuilder();
        sb.append("Huffman Code Table:\n");
        sb.append("-------------------\n");
        
        for (Map.Entry<Character, String> entry : huffmanCodes.entrySet()) {
            char c = entry.getKey();
            String charDisplay = (c == '\n') ? "\\n" : 
                                (c == '\t') ? "\\t" : 
                                (c == ' ') ? "SPACE" : String.valueOf(c);
            sb.append(String.format("'%s' -> %s\n", charDisplay, entry.getValue()));
        }
        
        return sb.toString();
    }
    
    /**
     * Prints Huffman tree as text.
     * 
     * @return Tree representation
     */
    public String printTree() {
        StringBuilder sb = new StringBuilder();
        printTreeHelper(root, "", true, sb);
        return sb.toString();
    }
    
    /**
     * Helper to print tree recursively.
     * @param node Current node
     * @param prefix Print prefix
     * @param isTail Is tail
     * @param sb StringBuilder
     */
    private void printTreeHelper(HuffmanNode node, String prefix, boolean isTail, StringBuilder sb) {
        if (node == null) return;
        
        sb.append(prefix).append(isTail ? "└── " : "├── ");
        
        if (node.isLeaf()) {
            char c = node.character;
            String charDisplay = (c == '\n') ? "\\n" : 
                                (c == '\t') ? "\\t" : 
                                (c == ' ') ? "SPACE" : String.valueOf(c);
            sb.append("'").append(charDisplay).append("' (").append(node.frequency).append(")\n");
        } else {
            sb.append("[").append(node.frequency).append("]\n");
        }
        
        if (node.left != null || node.right != null) {
            if (node.left != null) {
                printTreeHelper(node.left, prefix + (isTail ? "    " : "│   "), node.right == null, sb);
            }
            if (node.right != null) {
                printTreeHelper(node.right, prefix + (isTail ? "    " : "│   "), true, sb);
            }
        }
    }
    
    /**
     * Returns string representation.
     * @return String representation.
     */
    @Override
    public String toString() {
        return "HuffmanCoding - Lossless Data Compression";
    }
}
