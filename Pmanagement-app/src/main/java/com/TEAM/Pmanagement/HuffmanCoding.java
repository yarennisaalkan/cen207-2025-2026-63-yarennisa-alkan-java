package com.TEAM.Pmanagement;

import java.io.Serializable;
import java.util.*;

/**
 * Huffman Kodlama Algoritmasi - Kayipsiz veri sikistirma.
 * Proje verilerini sikistirmak ve acmak icin kullanilir.
 */
public class HuffmanCoding implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private HuffmanNode root;
    private Map<Character, String> huffmanCodes;
    private Map<String, Character> reverseHuffmanCodes;
    
    /**
     * Huffman agaci dugumu
     */
    public static class HuffmanNode implements Comparable<HuffmanNode>, Serializable {
        private static final long serialVersionUID = 1L;
        
        char character;
        int frequency;
        HuffmanNode left;
        HuffmanNode right;
        
        public HuffmanNode(char character, int frequency) {
            this.character = character;
            this.frequency = frequency;
            this.left = null;
            this.right = null;
        }
        
        public HuffmanNode(int frequency, HuffmanNode left, HuffmanNode right) {
            this.character = '\0';
            this.frequency = frequency;
            this.left = left;
            this.right = right;
        }
        
        public boolean isLeaf() {
            return left == null && right == null;
        }
        
        @Override
        public int compareTo(HuffmanNode other) {
            return Integer.compare(this.frequency, other.frequency);
        }
        
        // Getter metotlari
        public char getCharacter() { return character; }
        public int getFrequency() { return frequency; }
        public HuffmanNode getLeft() { return left; }
        public HuffmanNode getRight() { return right; }
    }
    
    public HuffmanCoding() {
        this.huffmanCodes = new HashMap<>();
        this.reverseHuffmanCodes = new HashMap<>();
    }
    
    /**
     * Metindeki karakter frekanslarini hesaplar.
     * 
     * @param text Analiz edilecek metin
     * @return Karakter-frekans haritasi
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
     * Huffman agacini olusturur.
     * 
     * @param frequency Karakter frekanslari
     * @return Agacin kok dugumu
     */
    public HuffmanNode buildHuffmanTree(Map<Character, Integer> frequency) {
        if (frequency == null || frequency.isEmpty()) {
            return null;
        }
        
        // Min-heap (Priority Queue) olustur
        PriorityQueue<HuffmanNode> pq = new PriorityQueue<>();
        
        // Her karakter icin yaprak dugum olustur
        for (Map.Entry<Character, Integer> entry : frequency.entrySet()) {
            pq.add(new HuffmanNode(entry.getKey(), entry.getValue()));
        }
        
        // Tek dugum kalana kadar birlestir
        while (pq.size() > 1) {
            HuffmanNode left = pq.poll();
            HuffmanNode right = pq.poll();
            
            // Yeni ic dugum olustur
            HuffmanNode parent = new HuffmanNode(left.frequency + right.frequency, left, right);
            pq.add(parent);
        }
        
        this.root = pq.poll();
        return this.root;
    }
    
    /**
     * Huffman kodlarini olusturur.
     * 
     * @param root Agacin kok dugumu
     */
    public void generateCodes(HuffmanNode root) {
        huffmanCodes.clear();
        reverseHuffmanCodes.clear();
        
        if (root != null) {
            generateCodesHelper(root, "");
        }
    }
    
    private void generateCodesHelper(HuffmanNode node, String code) {
        if (node == null) {
            return;
        }
        
        if (node.isLeaf()) {
            // Tek karakterli metin icin ozel durum
            String finalCode = code.isEmpty() ? "0" : code;
            huffmanCodes.put(node.character, finalCode);
            reverseHuffmanCodes.put(finalCode, node.character);
            return;
        }
        
        generateCodesHelper(node.left, code + "0");
        generateCodesHelper(node.right, code + "1");
    }
    
    /**
     * Metni Huffman kodlariyla sikistirir.
     * 
     * @param text Sikistirilacak metin
     * @return Sikistirilmis binary string
     */
    public String compress(String text) {
        if (text == null || text.isEmpty()) {
            return "";
        }
        
        // Agaci olustur
        Map<Character, Integer> frequency = calculateFrequency(text);
        buildHuffmanTree(frequency);
        generateCodes(root);
        
        // Metni kodla
        StringBuilder compressed = new StringBuilder();
        for (char c : text.toCharArray()) {
            compressed.append(huffmanCodes.get(c));
        }
        
        return compressed.toString();
    }
    
    /**
     * Sikistirilmis veriyi acar.
     * 
     * @param compressed Sikistirilmis binary string
     * @return Orijinal metin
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
            
            // Tek karakterli metin icin ozel durum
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
     * Sikistirma oranini hesaplar.
     * 
     * @param original Orijinal metin
     * @param compressed Sikistirilmis metin
     * @return Sikistirma orani (yuzde olarak)
     */
    public double getCompressionRatio(String original, String compressed) {
        if (original == null || original.isEmpty()) {
            return 0;
        }
        
        int originalBits = original.length() * 8; // Her karakter 8 bit
        int compressedBits = compressed.length();
        
        return (1 - (double) compressedBits / originalBits) * 100;
    }
    
    /**
     * Huffman kodlarini dondurur.
     * 
     * @return Karakter-kod haritasi
     */
    public Map<Character, String> getHuffmanCodes() {
        return new HashMap<>(huffmanCodes);
    }
    
    /**
     * Agacin kok dugumunu dondurur.
     * 
     * @return Kok dugum
     */
    public HuffmanNode getRoot() {
        return root;
    }
    
    /**
     * Agacin yuksekligini hesaplar.
     * 
     * @return Agac yuksekligi
     */
    public int getTreeHeight() {
        return calculateHeight(root);
    }
    
    private int calculateHeight(HuffmanNode node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(calculateHeight(node.left), calculateHeight(node.right));
    }
    
    /**
     * Ortalama kod uzunlugunu hesaplar.
     * 
     * @return Ortalama kod uzunlugu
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
     * Binary string'i byte dizisine donusturur (gercek sikistirma icin).
     * 
     * @param binaryString Binary string
     * @return Byte dizisi
     */
    public byte[] binaryStringToBytes(String binaryString) {
        if (binaryString == null || binaryString.isEmpty()) {
            return new byte[0];
        }
        
        // 8'in katina tamamla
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
     * Byte dizisini binary string'e donusturur.
     * 
     * @param bytes Byte dizisi
     * @return Binary string
     */
    public String bytesToBinaryString(byte[] bytes) {
        if (bytes == null || bytes.length == 0) {
            return "";
        }
        
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            String byteStr = Integer.toBinaryString(b & 0xFF);
            // 8 bit'e tamamla
            while (byteStr.length() < 8) {
                byteStr = "0" + byteStr;
            }
            sb.append(byteStr);
        }
        
        return sb.toString();
    }
    
    /**
     * Proje verisini sikistirir.
     * 
     * @param project Sikistirilacak proje
     * @return Sikistirilmis veri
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
     * Huffman kodlarini formatlı string olarak döndürür.
     * 
     * @return Formatli kod tablosu
     */
    public String getCodeTable() {
        StringBuilder sb = new StringBuilder();
        sb.append("Huffman Kod Tablosu:\n");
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
     * Huffman agacini metin olarak yazdirir.
     * 
     * @return Agac gosterimi
     */
    public String printTree() {
        StringBuilder sb = new StringBuilder();
        printTreeHelper(root, "", true, sb);
        return sb.toString();
    }
    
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
    
    @Override
    public String toString() {
        return "HuffmanCoding - Kayipsiz Veri Sikistirma";
    }
}
