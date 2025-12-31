package com.TEAM.Pmanagement;

import java.io.Serializable;
import java.util.*;

/**
 * Huffman Coding Algorithm - Lossless data compression.
 * Used to compress and decompress project data.
 */
public class HuffmanCoding implements Serializable {
    /** Serialization version UID for binary file compatibility */
    private static final long serialVersionUID = 1L;

    /** Root node of the Huffman tree */
    private HuffmanNode root;

    /** Maps characters to their Huffman codes (binary strings) */
    private Map<Character, String> huffmanCodes;

    /** Maps Huffman codes back to characters (for decoding) */
    private Map<String, Character> reverseHuffmanCodes;

    /**
     * Huffman tree node.
     * Each node contains a character (for leaf nodes), frequency count,
     * and references to left and right children.
     */
    public static class HuffmanNode implements Comparable<HuffmanNode>, Serializable {
        /** Serialization version UID for binary file compatibility */
        private static final long serialVersionUID = 1L;

        /** Character stored in this node (only meaningful for leaf nodes) */
        char character;

        /** Frequency count of the character or combined frequency for internal nodes */
        int frequency;

        /** Left child (represents '0' in the code) */
        HuffmanNode left;

        /** Right child (represents '1' in the code) */
        HuffmanNode right;

        /**
         * Constructs a Huffman Node with character and frequency.
         * Used for creating leaf nodes.
         * 
         * @param character Character
         * @param frequency Frequency count
         */
        public HuffmanNode(char character, int frequency) {
            this.character = character;
            this.frequency = frequency;
            this.left = null;
            this.right = null;
        }

        /**
         * Constructs an Internal Huffman Node (for merging).
         * Used when combining two nodes during tree construction.
         * 
         * @param frequency Combined frequency
         * @param left      Left child
         * @param right     Right child
         */
        public HuffmanNode(int frequency, HuffmanNode left, HuffmanNode right) {
            this.character = '\0';
            this.frequency = frequency;
            this.left = left;
            this.right = right;
        }

        /**
         * Checks if this node is a leaf (has no children).
         * 
         * @return true if this is a leaf node
         */
        public boolean isLeaf() {
            return left == null && right == null;
        }

        @Override
        public int compareTo(HuffmanNode other) {
            return Integer.compare(this.frequency, other.frequency);
        }

        /**
         * Gets the character stored in this node.
         * 
         * @return The character (null char for internal nodes)
         */
        public char getCharacter() {
            return character;
        }

        /**
         * Gets the frequency of this node.
         * 
         * @return The frequency count
         */
        public int getFrequency() {
            return frequency;
        }

        /**
         * Gets the left child node.
         * 
         * @return Left child (null if none)
         */
        public HuffmanNode getLeft() {
            return left;
        }

        /**
         * Gets the right child node.
         * 
         * @return Right child (null if none)
         */
        public HuffmanNode getRight() {
            return right;
        }
    }

    /**
     * Initializes Huffman Coding maps.
     */
    public HuffmanCoding() {
        this.huffmanCodes = new HashMap<>();
        this.reverseHuffmanCodes = new HashMap<>();
    }

    /**
     * Calculates character frequencies in text.
     * 
     * @param text Text to analyze
     * @return Character-frequency map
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
     * Builds Huffman tree.
     * 
     * @param frequency Character frequencies
     * @return Root node of the tree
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
     * Generates Huffman codes.
     * 
     * @param root Root node of the tree
     */
    public void generateCodes(HuffmanNode root) {
        huffmanCodes.clear();
        reverseHuffmanCodes.clear();

        if (root != null) {
            generateCodesHelper(root, "");
        }
    }

    /**
     * Helper method to generate codes recursively.
     * 
     * @param node Current node
     * @param code Current code string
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
     * Compresses text using Huffman codes.
     * 
     * @param text Text to compress
     * @return Compressed binary string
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
     * Decompresses compressed data.
     * 
     * @param compressed Compressed binary string
     * @return Original text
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
     * @param original   Original text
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
     * 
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
            String charDisplay = (c == '\n') ? "\\n" : (c == '\t') ? "\\t" : (c == ' ') ? "SPACE" : String.valueOf(c);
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

    private void printTreeHelper(HuffmanNode node, String prefix, boolean isTail, StringBuilder sb) {
        if (node == null)
            return;

        sb.append(prefix).append(isTail ? "└── " : "├── ");

        if (node.isLeaf()) {
            char c = node.character;
            String charDisplay = (c == '\n') ? "\\n" : (c == '\t') ? "\\t" : (c == ' ') ? "SPACE" : String.valueOf(c);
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

    @Override
    public String toString() {
        return "HuffmanCoding - Lossless Data Compression";
    }
}
