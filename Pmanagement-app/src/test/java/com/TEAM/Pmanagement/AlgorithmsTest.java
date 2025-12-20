package com.TEAM.Pmanagement;

import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.Before;
import org.junit.After;
import java.util.*;
import java.io.File;

/**
 * Algoritmalar ve ileri veri yapilari icin test sinifi.
 * HashTable, KMP, Huffman, B+ Tree, SparseMatrix, FileOperations testleri.
 */
public class AlgorithmsTest {
    
    // ==================== HASH TABLE TESTS ====================
    
    @Test
    public void testHashTableBasicOperations() {
        HashTable<String, Integer> ht = new HashTable<>();
        
        assertTrue(ht.isEmpty());
        assertEquals(0, ht.size());
        
        ht.put("one", 1);
        ht.put("two", 2);
        ht.put("three", 3);
        
        assertEquals(3, ht.size());
        assertFalse(ht.isEmpty());
        
        assertEquals(Integer.valueOf(1), ht.get("one"));
        assertEquals(Integer.valueOf(2), ht.get("two"));
        assertNull(ht.get("notexist"));
        assertNull(ht.get(null));
        
        assertTrue(ht.containsKey("one"));
        assertFalse(ht.containsKey("notexist"));
        
        assertTrue(ht.containsValue(1));
        assertFalse(ht.containsValue(999));
        
        // Update existing key
        ht.put("one", 100);
        assertEquals(Integer.valueOf(100), ht.get("one"));
        
        // Remove
        assertEquals(Integer.valueOf(2), ht.remove("two"));
        assertNull(ht.remove("notexist"));
        assertNull(ht.remove(null));
        assertEquals(2, ht.size());
        
        // Keys and Values
        List<String> keys = ht.keys();
        List<Integer> values = ht.values();
        assertEquals(2, keys.size());
        assertEquals(2, values.size());
        
        // toString
        assertNotNull(ht.toString());
        
        // Clear
        ht.clear();
        assertTrue(ht.isEmpty());
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testHashTableNullKey() {
        HashTable<String, Integer> ht = new HashTable<>();
        ht.put(null, 1);
    }
    
    @Test
    public void testHashTableResizing() {
        HashTable<Integer, String> ht = new HashTable<>(4);
        
        // Cok fazla eleman ekleyerek resize tetikle
        for (int i = 0; i < 20; i++) {
            ht.put(i, "value" + i);
        }
        
        assertEquals(20, ht.size());
        assertTrue(ht.getCapacity() > 4);
        assertTrue(ht.getLoadFactor() < 0.75);
        
        // Hepsini kontrol et
        for (int i = 0; i < 20; i++) {
            assertEquals("value" + i, ht.get(i));
        }
    }
    
    @Test
    public void testHashTableBucketSize() {
        HashTable<String, Integer> ht = new HashTable<>();
        ht.put("test", 1);
        
        // getBucketSize testi
        int total = 0;
        for (int i = 0; i < ht.getCapacity(); i++) {
            total += ht.getBucketSize(i);
        }
        assertEquals(ht.size(), total);
        
        assertEquals(0, ht.getBucketSize(-1));
        assertEquals(0, ht.getBucketSize(1000));
    }
    
    @Test
    public void testLinearProbingHashTable() {
        HashTable.LinearProbingHashTable<String, Integer> lp = new HashTable.LinearProbingHashTable<>();
        
        assertTrue(lp.isEmpty());
        
        lp.put("one", 1);
        lp.put("two", 2);
        lp.put("three", 3);
        
        assertEquals(Integer.valueOf(1), lp.get("one"));
        assertTrue(lp.containsKey("two"));
        
        assertEquals(Integer.valueOf(2), lp.remove("two"));
        assertFalse(lp.containsKey("two"));
        
        // Ayni anahtari tekrar ekle
        lp.put("one", 100);
        assertEquals(Integer.valueOf(100), lp.get("one"));
    }
    
    @Test
    public void testDoubleHashingTable() {
        HashTable.DoubleHashingTable<String, Integer> dh = new HashTable.DoubleHashingTable<>();
        
        assertTrue(dh.isEmpty());
        
        dh.put("one", 1);
        dh.put("two", 2);
        dh.put("three", 3);
        
        assertEquals(Integer.valueOf(1), dh.get("one"));
        assertTrue(dh.containsKey("two"));
        
        assertEquals(Integer.valueOf(2), dh.remove("two"));
        assertFalse(dh.containsKey("two"));
    }
    
    // ==================== KMP ALGORITHM TESTS ====================
    
    @Test
    public void testKmpBasicSearch() {
        KmpAlgorithm kmp = new KmpAlgorithm();
        
        // computeLPSArray testi
        int[] lps = kmp.computeLPSArray("AABAACAABAA");
        assertNotNull(lps);
        assertEquals(0, lps[0]);
        
        // Bos pattern
        int[] emptyLps = kmp.computeLPSArray("");
        assertEquals(0, emptyLps.length);
        
        // search testi
        List<Integer> indices = kmp.search("ABABDABACDABABCABAB", "ABABCABAB");
        assertEquals(1, indices.size());
        assertEquals(Integer.valueOf(10), indices.get(0));
        
        // Birden fazla eslesme
        List<Integer> multiMatch = kmp.search("AAAAAA", "AA");
        assertEquals(5, multiMatch.size());
        
        // Eslesme yok
        assertTrue(kmp.search("ABCDEF", "XYZ").isEmpty());
        
        // Null ve bos kontrolleri
        assertTrue(kmp.search(null, "test").isEmpty());
        assertTrue(kmp.search("test", null).isEmpty());
        assertTrue(kmp.search("test", "").isEmpty());
        assertTrue(kmp.search("ab", "abcdef").isEmpty()); // Pattern daha uzun
    }
    
    @Test
    public void testKmpUtilityMethods() {
        KmpAlgorithm kmp = new KmpAlgorithm();
        
        // contains
        assertTrue(kmp.contains("Hello World", "World"));
        assertFalse(kmp.contains("Hello World", "xyz"));
        
        // indexOf
        assertEquals(6, kmp.indexOf("Hello World", "World"));
        assertEquals(-1, kmp.indexOf("Hello World", "xyz"));
        
        // lastIndexOf
        assertTrue(kmp.lastIndexOf("Hello Hello", "ello") >= 7);
        assertEquals(-1, kmp.lastIndexOf("Hello", "xyz"));
        
        // count
        assertTrue(kmp.count("abababab", "ab") >= 3);
        assertEquals(0, kmp.count("abc", "xyz"));
        
        // searchIgnoreCase
        List<Integer> caseInsensitive = kmp.searchIgnoreCase("Hello HELLO hello", "hello");
        assertTrue(caseInsensitive.size() >= 3);
        assertTrue(kmp.searchIgnoreCase(null, "test").isEmpty());
    }
    
    @Test
    public void testKmpReplace() {
        KmpAlgorithm kmp = new KmpAlgorithm();
        
        // replace
        assertEquals("Hello Universe", kmp.replace("Hello World", "World", "Universe"));
        assertEquals("axaxax", kmp.replace("ababab", "b", "x"));
        assertEquals("Hello World", kmp.replace("Hello World", "xyz", "abc")); // Bulunamadı
        
        // replaceFirst
        assertEquals("axabab", kmp.replaceFirst("ababab", "b", "x"));
        assertEquals("Hello World", kmp.replaceFirst("Hello World", "xyz", "abc"));
        
        // null kontrolu
        assertNull(kmp.replace(null, "a", "b"));
        assertEquals("test", kmp.replace("test", null, "b"));
        assertEquals("test", kmp.replace("test", "", "b"));
    }
    
    @Test
    public void testKmpSplit() {
        KmpAlgorithm kmp = new KmpAlgorithm();
        
        String[] parts = kmp.split("a,b,c,d", ",");
        assertEquals(4, parts.length);
        assertEquals("a", parts[0]);
        assertEquals("d", parts[3]);
        
        // Ayirici yok
        String[] noParts = kmp.split("abcd", ",");
        assertEquals(1, noParts.length);
        assertEquals("abcd", noParts[0]);
        
        // Null kontrolu
        String[] nullResult = kmp.split(null, ",");
        assertEquals(1, nullResult.length);
    }
    
    @Test
    public void testKmpMultiSearch() {
        KmpAlgorithm kmp = new KmpAlgorithm();
        
        String[] patterns = {"ab", "cd", "ef"};
        List<List<Integer>> results = kmp.multiSearch("abcdefabcdef", patterns);
        
        assertEquals(3, results.size());
        assertFalse(results.get(0).isEmpty()); // "ab" bulundu
        assertFalse(results.get(1).isEmpty()); // "cd" bulundu
        assertFalse(results.get(2).isEmpty()); // "ef" bulundu
    }
    
    @Test
    public void testKmpProjectSearch() {
        KmpAlgorithm kmp = new KmpAlgorithm();
        
        DoublyLinkedList<Project> projects = new DoublyLinkedList<>();
        projects.add(new Project(1, "Web Application", "Frontend development"));
        projects.add(new Project(2, "Mobile App", "Android development"));
        projects.add(new Project(3, "Database", "SQL optimization"));
        
        List<Project> webResults = kmp.searchProjects(projects, "web");
        assertEquals(1, webResults.size());
        
        List<Project> devResults = kmp.searchProjects(projects, "development");
        assertEquals(2, devResults.size());
        
        List<Project> emptyResults = kmp.searchProjects(projects, "");
        assertTrue(emptyResults.isEmpty());
    }
    
    @Test
    public void testKmpTaskSearch() {
        KmpAlgorithm kmp = new KmpAlgorithm();
        
        DoublyLinkedList<Task> tasks = new DoublyLinkedList<>();
        tasks.add(new Task(1, "Design UI"));
        tasks.add(new Task(2, "Implement Backend"));
        tasks.add(new Task(3, "Test UI"));
        
        List<Task> uiTasks = kmp.searchTasks(tasks, "UI");
        assertEquals(2, uiTasks.size());
        
        List<Task> emptySearch = kmp.searchTasks(tasks, "");
        assertTrue(emptySearch.isEmpty());
    }
    
    @Test
    public void testKmpLongestCommonSubstring() {
        KmpAlgorithm kmp = new KmpAlgorithm();
        
        String lcs = kmp.longestCommonSubstring("ABCDGH", "ACDGHR");
        assertEquals("CDGH", lcs);
        
        assertEquals("", kmp.longestCommonSubstring("", "test"));
        assertEquals("", kmp.longestCommonSubstring(null, "test"));
        
        assertNotNull(kmp.toString());
    }
    
    // ==================== HUFFMAN CODING TESTS ====================
    
    @Test
    public void testHuffmanBasicOperations() {
        HuffmanCoding huffman = new HuffmanCoding();
        
        String text = "AAABBC";
        
        // Frekans hesaplama
        Map<Character, Integer> freq = huffman.calculateFrequency(text);
        assertEquals(Integer.valueOf(3), freq.get('A'));
        assertEquals(Integer.valueOf(2), freq.get('B'));
        assertEquals(Integer.valueOf(1), freq.get('C'));
        
        assertTrue(huffman.calculateFrequency("").isEmpty());
        assertTrue(huffman.calculateFrequency(null).isEmpty());
        
        // Agac olusturma
        HuffmanCoding.HuffmanNode root = huffman.buildHuffmanTree(freq);
        assertNotNull(root);
        assertNull(huffman.buildHuffmanTree(null));
        assertNull(huffman.buildHuffmanTree(new HashMap<>()));
        
        // Kod uretimi
        huffman.generateCodes(root);
        Map<Character, String> codes = huffman.getHuffmanCodes();
        assertFalse(codes.isEmpty());
        assertTrue(codes.containsKey('A'));
        
        // Bos node icin generateCodes
        huffman.generateCodes(null);
    }
    
    @Test
    public void testHuffmanCompressDecompress() {
        HuffmanCoding huffman = new HuffmanCoding();
        
        String original = "HELLO WORLD";
        String compressed = huffman.compress(original);
        assertFalse(compressed.isEmpty());
        
        String decompressed = huffman.decompress(compressed);
        assertEquals(original, decompressed);
        
        // Bos string testleri
        assertEquals("", huffman.compress(""));
        assertEquals("", huffman.compress(null));
        assertEquals("", huffman.decompress(""));
        assertEquals("", huffman.decompress(null));
    }
    
    @Test
    public void testHuffmanSingleCharacter() {
        HuffmanCoding huffman = new HuffmanCoding();
        
        String single = "AAAA";
        String compressed = huffman.compress(single);
        String decompressed = huffman.decompress(compressed);
        assertEquals(single, decompressed);
    }
    
    @Test
    public void testHuffmanCompressionRatio() {
        HuffmanCoding huffman = new HuffmanCoding();
        
        String text = "AAAAAAAAABBBBBCCCDDE";
        String compressed = huffman.compress(text);
        
        double ratio = huffman.getCompressionRatio(text, compressed);
        assertTrue(ratio > 0); // Sikistirma olmali
        
        assertEquals(0.0, huffman.getCompressionRatio("", ""), 0.001);
        assertEquals(0.0, huffman.getCompressionRatio(null, compressed), 0.001);
    }
    
    @Test
    public void testHuffmanTreeMetrics() {
        HuffmanCoding huffman = new HuffmanCoding();
        huffman.compress("ABCDE");
        
        assertTrue(huffman.getTreeHeight() > 0);
        assertTrue(huffman.getAverageCodeLength() > 0);
        
        HuffmanCoding emptyHuffman = new HuffmanCoding();
        assertEquals(0, emptyHuffman.getAverageCodeLength(), 0.001);
    }
    
    @Test
    public void testHuffmanBinaryConversion() {
        HuffmanCoding huffman = new HuffmanCoding();
        
        byte[] bytes = huffman.binaryStringToBytes("0101010111110000");
        assertTrue(bytes.length > 0);
        
        String binary = huffman.bytesToBinaryString(bytes);
        assertFalse(binary.isEmpty());
        
        // Bos testler
        assertEquals(0, huffman.binaryStringToBytes("").length);
        assertEquals(0, huffman.binaryStringToBytes(null).length);
        assertEquals("", huffman.bytesToBinaryString(new byte[0]));
        assertEquals("", huffman.bytesToBinaryString(null));
    }
    
    @Test
    public void testHuffmanProjectCompression() {
        HuffmanCoding huffman = new HuffmanCoding();
        
        Project project = new Project(1, "Test Project", "Description");
        project.addTask(new Task(1, "Task 1"));
        project.addTask(new Task(2, "Task 2"));
        
        String compressed = huffman.compressProject(project);
        assertFalse(compressed.isEmpty());
        
        assertEquals("", huffman.compressProject(null));
    }
    
    @Test
    public void testHuffmanPrintMethods() {
        HuffmanCoding huffman = new HuffmanCoding();
        huffman.compress("ABCDE");
        
        String codeTable = huffman.getCodeTable();
        assertFalse(codeTable.isEmpty());
        assertTrue(codeTable.contains("Huffman"));
        
        String tree = huffman.printTree();
        assertFalse(tree.isEmpty());
        
        assertNotNull(huffman.getRoot());
        assertNotNull(huffman.toString());
    }
    
    @Test
    public void testHuffmanNode() {
        HuffmanCoding.HuffmanNode leaf = new HuffmanCoding.HuffmanNode('A', 5);
        assertTrue(leaf.isLeaf());
        assertEquals('A', leaf.getCharacter());
        assertEquals(5, leaf.getFrequency());
        assertNull(leaf.getLeft());
        assertNull(leaf.getRight());
        
        HuffmanCoding.HuffmanNode internal = new HuffmanCoding.HuffmanNode(10, leaf, leaf);
        assertFalse(internal.isLeaf());
        assertEquals(10, internal.getFrequency());
    }
    
    // ==================== B+ TREE TESTS ====================
    
    @Test
    public void testBTreeBasicOperations() {
        BTree<Integer, String> btree = new BTree<>();
        
        assertTrue(btree.isEmpty());
        assertEquals(0, btree.size());
        
        btree.insert(5, "five");
        btree.insert(3, "three");
        btree.insert(7, "seven");
        btree.insert(1, "one");
        btree.insert(9, "nine");
        
        assertEquals(5, btree.size());
        assertFalse(btree.isEmpty());
        
        assertEquals("five", btree.search(5));
        assertEquals("three", btree.search(3));
        assertNull(btree.search(100));
        assertNull(btree.search(null));
        
        assertTrue(btree.containsKey(5));
        assertFalse(btree.containsKey(100));
    }
    
    @Test
    public void testBTreeUpdateAndDelete() {
        BTree<Integer, String> btree = new BTree<>();
        
        btree.insert(1, "one");
        btree.insert(2, "two");
        btree.insert(3, "three");
        
        // Update
        btree.insert(1, "ONE");
        assertEquals("ONE", btree.search(1));
        assertEquals(3, btree.size()); // Size degismemeli
        
        // Delete
        assertEquals("two", btree.delete(2));
        assertNull(btree.search(2));
        assertEquals(2, btree.size());
        
        assertNull(btree.delete(100)); // Olmayan anahtar
        assertNull(btree.delete(null));
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testBTreeNullInsert() {
        BTree<Integer, String> btree = new BTree<>();
        btree.insert(null, "test");
    }
    
    @Test
    public void testBTreeRangeSearch() {
        BTree<Integer, String> btree = new BTree<>();
        
        for (int i = 1; i <= 10; i++) {
            btree.insert(i, "value" + i);
        }
        
        List<String> range = btree.rangeSearch(3, 7);
        assertEquals(5, range.size()); // 3, 4, 5, 6, 7
        
        assertTrue(btree.rangeSearch(null, 5).isEmpty());
        assertTrue(btree.rangeSearch(1, null).isEmpty());
    }
    
    @Test
    public void testBTreeGetAllKeysAndValues() {
        BTree<Integer, String> btree = new BTree<>();
        
        btree.insert(3, "three");
        btree.insert(1, "one");
        btree.insert(2, "two");
        
        List<Integer> keys = btree.getAllKeys();
        assertEquals(3, keys.size());
        
        List<String> values = btree.getAllValues();
        assertEquals(3, values.size());
    }
    
    @Test
    public void testBTreeMinMax() {
        BTree<Integer, String> btree = new BTree<>();
        
        assertNull(btree.getMinKey());
        assertNull(btree.getMaxKey());
        
        btree.insert(5, "five");
        btree.insert(3, "three");
        btree.insert(7, "seven");
        
        assertEquals(Integer.valueOf(3), btree.getMinKey());
        assertEquals(Integer.valueOf(7), btree.getMaxKey());
    }
    
    @Test
    public void testBTreeMetrics() {
        BTree<Integer, String> btree = new BTree<>(4);
        
        assertEquals(4, btree.getOrder());
        assertTrue(btree.getHeight() >= 1);
        
        for (int i = 1; i <= 20; i++) {
            btree.insert(i, "value" + i);
        }
        
        assertTrue(btree.getHeight() > 1); // Birden fazla seviye olmali
        
        assertNotNull(btree.getRoot());
        assertNotNull(btree.printTree());
        assertNotNull(btree.toString());
    }
    
    @Test
    public void testBTreeClear() {
        BTree<Integer, String> btree = new BTree<>();
        
        btree.insert(1, "one");
        btree.insert(2, "two");
        
        btree.clear();
        assertTrue(btree.isEmpty());
        assertEquals(0, btree.size());
    }
    
    @Test
    public void testBTreeSplitting() {
        // Kucuk dereceli agac - cok ekleme ile split tetikle
        BTree<Integer, String> btree = new BTree<>(3);
        
        for (int i = 1; i <= 50; i++) {
            btree.insert(i, "value" + i);
        }
        
        assertEquals(50, btree.size());
        
        // Tum degerler bulunmali
        for (int i = 1; i <= 50; i++) {
            assertEquals("value" + i, btree.search(i));
        }
    }
    
    @Test
    public void testBTreeNode() {
        BTree.BTreeNode<Integer, String> node = new BTree.BTreeNode<>(true);
        assertTrue(node.isLeaf());
        assertEquals(0, node.getKeyCount());
        assertNotNull(node.getKeys());
    }
    
    // ==================== SPARSE MATRIX TESTS ====================
    
    @Test
    public void testSparseMatrixBasicOperations() {
        SparseMatrix<Integer> matrix = new SparseMatrix<>(10, 10, 0);
        
        assertTrue(matrix.isEmpty());
        assertEquals(0, matrix.getNonZeroCount());
        assertEquals(10, matrix.getRows());
        assertEquals(10, matrix.getCols());
        
        matrix.set(0, 0, 1);
        matrix.set(5, 5, 5);
        matrix.set(9, 9, 9);
        
        assertEquals(3, matrix.getNonZeroCount());
        assertFalse(matrix.isEmpty());
        
        assertEquals(Integer.valueOf(1), matrix.get(0, 0));
        assertEquals(Integer.valueOf(5), matrix.get(5, 5));
        assertEquals(Integer.valueOf(0), matrix.get(1, 1)); // Varsayilan
        
        assertTrue(matrix.contains(5, 5));
        assertFalse(matrix.contains(1, 1));
    }
    
    @Test
    public void testSparseMatrixSetDefaultValue() {
        SparseMatrix<Integer> matrix = new SparseMatrix<>(5, 5, 0);
        
        matrix.set(0, 0, 1);
        assertEquals(1, matrix.getNonZeroCount());
        
        // Varsayilan degere ayarla (silmeli)
        matrix.set(0, 0, 0);
        assertEquals(0, matrix.getNonZeroCount());
        
        // null set (varsayilan gibi davranmali)
        matrix.set(1, 1, 1);
        matrix.set(1, 1, null);
        assertEquals(0, matrix.getNonZeroCount());
    }
    
    @Test
    public void testSparseMatrixRemove() {
        SparseMatrix<Integer> matrix = new SparseMatrix<>(5, 5);
        
        matrix.set(0, 0, 1);
        assertEquals(Integer.valueOf(1), matrix.remove(0, 0));
        assertNull(matrix.remove(0, 0)); // Zaten yok
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testSparseMatrixInvalidSize() {
        new SparseMatrix<Integer>(0, 5);
    }
    
    @Test(expected = IndexOutOfBoundsException.class)
    public void testSparseMatrixInvalidIndex() {
        SparseMatrix<Integer> matrix = new SparseMatrix<>(5, 5);
        matrix.get(10, 10);
    }
    
    @Test
    public void testSparseMatrixRowAndColumn() {
        SparseMatrix<Integer> matrix = new SparseMatrix<>(5, 5, 0);
        
        matrix.set(0, 0, 1);
        matrix.set(0, 2, 2);
        matrix.set(0, 4, 3);
        matrix.set(1, 0, 4);
        matrix.set(2, 0, 5);
        
        List<Map.Entry<Integer, Integer>> row0 = matrix.getRow(0);
        assertEquals(3, row0.size());
        
        List<Map.Entry<Integer, Integer>> col0 = matrix.getColumn(0);
        assertEquals(3, col0.size());
    }
    
    @Test(expected = IndexOutOfBoundsException.class)
    public void testSparseMatrixInvalidRow() {
        SparseMatrix<Integer> matrix = new SparseMatrix<>(5, 5);
        matrix.getRow(10);
    }
    
    @Test(expected = IndexOutOfBoundsException.class)
    public void testSparseMatrixInvalidColumn() {
        SparseMatrix<Integer> matrix = new SparseMatrix<>(5, 5);
        matrix.getColumn(10);
    }
    
    @Test
    public void testSparseMatrixTranspose() {
        SparseMatrix<Integer> matrix = new SparseMatrix<>(3, 4, 0);
        
        matrix.set(0, 1, 1);
        matrix.set(1, 2, 2);
        
        SparseMatrix<Integer> transposed = matrix.transpose();
        assertEquals(4, transposed.getRows());
        assertEquals(3, transposed.getCols());
        assertEquals(Integer.valueOf(1), transposed.get(1, 0));
        assertEquals(Integer.valueOf(2), transposed.get(2, 1));
    }
    
    @Test
    public void testSparseMatrixCopy() {
        SparseMatrix<Integer> matrix = new SparseMatrix<>(5, 5, 0);
        matrix.set(0, 0, 1);
        matrix.set(1, 1, 2);
        
        SparseMatrix<Integer> copy = matrix.copy();
        assertEquals(matrix.getNonZeroCount(), copy.getNonZeroCount());
        assertEquals(matrix.get(0, 0), copy.get(0, 0));
    }
    
    @Test
    public void testSparseMatrixAdd() {
        SparseMatrix<Integer> m1 = new SparseMatrix<>(3, 3, 0);
        SparseMatrix<Integer> m2 = new SparseMatrix<>(3, 3, 0);
        
        m1.set(0, 0, 1);
        m2.set(0, 0, 2);
        m2.set(1, 1, 3);
        
        SparseMatrix<Integer> sum = m1.add(m2);
        assertEquals(Integer.valueOf(3), sum.get(0, 0));
        assertEquals(Integer.valueOf(3), sum.get(1, 1));
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testSparseMatrixAddSizeMismatch() {
        SparseMatrix<Integer> m1 = new SparseMatrix<>(3, 3, 0);
        SparseMatrix<Integer> m2 = new SparseMatrix<>(4, 4, 0);
        m1.add(m2);
    }
    
    @Test
    public void testSparseMatrixMetrics() {
        SparseMatrix<Integer> matrix = new SparseMatrix<>(100, 100, 0);
        
        matrix.set(0, 0, 1);
        
        assertTrue(matrix.getSparsity() > 0.99); // Cok seyrek
        assertTrue(matrix.estimateMemoryUsage() > 0);
        assertTrue(matrix.denseMemoryUsage() > matrix.estimateMemoryUsage());
        
        List<int[]> nonZero = matrix.getNonZeroElements();
        assertEquals(1, nonZero.size());
    }
    
    @Test
    public void testSparseMatrixClear() {
        SparseMatrix<Integer> matrix = new SparseMatrix<>(5, 5);
        matrix.set(0, 0, 1);
        
        matrix.clear();
        assertTrue(matrix.isEmpty());
    }
    
    @Test
    public void testSparseMatrixToString() {
        SparseMatrix<Integer> matrix = new SparseMatrix<>(3, 3, 0);
        matrix.set(0, 0, 1);
        
        assertNotNull(matrix.toString());
        assertNotNull(matrix.toFullString());
        
        // Buyuk matris testi
        SparseMatrix<Integer> bigMatrix = new SparseMatrix<>(100, 100);
        assertNotNull(bigMatrix.toFullString());
    }
    
    // ==================== TASK-USER MATRIX TESTS ====================
    
    @Test
    public void testTaskUserMatrix() {
        SparseMatrix.TaskUserMatrix matrix = new SparseMatrix.TaskUserMatrix(10, 10);
        
        matrix.addTask(0, "Task 1");
        matrix.addTask(1, "Task 2");
        matrix.addUser(0, "User 1");
        matrix.addUser(1, "User 2");
        
        assertEquals(2, matrix.getTaskCount());
        assertEquals(2, matrix.getUserCount());
        
        matrix.assignTask(0, 0);
        matrix.assignTask(0, 1);
        matrix.assignTask(1, 0);
        
        assertTrue(matrix.isAssigned(0, 0));
        assertFalse(matrix.isAssigned(1, 1));
        
        assertEquals(2, matrix.getUserCountForTask(0));
        assertEquals(2, matrix.getTaskCountForUser(0));
        assertEquals(3, matrix.getTotalAssignments());
        
        matrix.unassignTask(0, 1);
        assertFalse(matrix.isAssigned(0, 1));
        
        assertNotNull(matrix.toString());
    }
    
    // ==================== FILE OPERATIONS TESTS ====================
    
    private static final String TEST_DIR = "test_output";
    private FileOperations fileOps;
    
    @Before
    public void setUp() {
        fileOps = new FileOperations(TEST_DIR);
        fileOps.createDirectory(TEST_DIR);
    }
    
    @After
    public void tearDown() {
        // Test dosyalarini temizle
        try {
            java.nio.file.Files.walk(java.nio.file.Paths.get(TEST_DIR))
                .map(java.nio.file.Path::toFile)
                .sorted((a, b) -> -a.compareTo(b))
                .forEach(File::delete);
        } catch (Exception e) {
            // Ignore
        }
    }
    
    @Test
    public void testFileOperationsBasic() {
        assertEquals(TEST_DIR, fileOps.getBaseDirectory());
        
        fileOps.setBaseDirectory("new_dir");
        assertEquals("new_dir", fileOps.getBaseDirectory());
        
        fileOps.setBaseDirectory(TEST_DIR);
        
        assertNotNull(fileOps.toString());
    }
    
    @Test
    public void testFileOperationsTextFile() {
        String content = "Hello World!";
        String filename = "test.txt";
        
        assertTrue(fileOps.writeText(content, filename));
        assertTrue(fileOps.fileExists(filename));
        assertEquals(content, fileOps.readText(filename));
        
        assertTrue(fileOps.getFileSize(filename) > 0);
        
        assertTrue(fileOps.deleteFile(filename));
        assertFalse(fileOps.fileExists(filename));
    }
    
    @Test
    public void testFileOperationsLines() {
        List<String> lines = Arrays.asList("Line 1", "Line 2", "Line 3");
        String filename = "lines.txt";
        
        assertTrue(fileOps.writeLines(lines, filename));
        List<String> readLines = fileOps.readLines(filename);
        assertEquals(3, readLines.size());
        
        fileOps.deleteFile(filename);
    }
    
    @Test
    public void testFileOperationsObjects() {
        String filename = "objects.dat";
        
        List<String> data = Arrays.asList("A", "B", "C");
        assertTrue(fileOps.writeObject(data, filename));
        
        @SuppressWarnings("unchecked")
        List<String> readData = (List<String>) fileOps.readObject(filename);
        assertEquals(data, readData);
        
        fileOps.deleteFile(filename);
    }
    
    @Test
    public void testFileOperationsProjectsAndUsers() {
        // Projects
        List<Project> projects = Arrays.asList(
            new Project(1, "P1", "Desc1"),
            new Project(2, "P2", "Desc2")
        );
        
        assertTrue(fileOps.writeProjects(projects, "projects.dat"));
        List<Project> readProjects = fileOps.readProjects("projects.dat");
        assertEquals(2, readProjects.size());
        
        // Users
        List<User> users = Arrays.asList(
            new User("user1", "pass1", "role1"),
            new User("user2", "pass2", "role2")
        );
        
        assertTrue(fileOps.writeUsers(users, "users.dat"));
        List<User> readUsers = fileOps.readUsers("users.dat");
        assertEquals(2, readUsers.size());
        
        // Olmayan dosya
        assertTrue(fileOps.readProjects("notexist.dat").isEmpty());
        assertTrue(fileOps.readUsers("notexist.dat").isEmpty());
    }
    
    @Test
    public void testFileOperationsCSVExport() {
        List<Project> projects = Arrays.asList(
            new Project(1, "Project \"One\"", "Description"),
            new Project(2, "Project Two", "Desc")
        );
        
        assertTrue(fileOps.exportProjectsToCSV(projects, "projects.csv"));
        
        DoublyLinkedList<Task> tasks = new DoublyLinkedList<>();
        tasks.add(new Task(1, "Task 1"));
        tasks.add(new Task(2, "Task 2"));
        
        assertTrue(fileOps.exportTasksToCSV(tasks, "tasks.csv"));
    }
    
    @Test
    public void testFileOperationsCopyMove() {
        fileOps.writeText("content", "source.txt");
        
        assertTrue(fileOps.copyFile("source.txt", "copy.txt"));
        assertTrue(fileOps.fileExists("copy.txt"));
        
        assertTrue(fileOps.moveFile("copy.txt", "moved.txt"));
        assertFalse(fileOps.fileExists("copy.txt"));
        assertTrue(fileOps.fileExists("moved.txt"));
    }
    
    @Test
    public void testFileOperationsDirectory() {
        String subDir = "subdir";
        assertTrue(fileOps.createDirectory(subDir));
        
        fileOps.writeText("test", subDir + "/file1.txt");
        fileOps.writeText("test", subDir + "/file2.txt");
        
        List<String> files = fileOps.listFiles(subDir);
        assertEquals(2, files.size());
    }
    
    @Test
    public void testFileOperationsErrorCases() {
        // Olmayan dosya okuma
        assertEquals("", fileOps.readText("notexist.txt"));
        assertTrue(fileOps.readLines("notexist.txt").isEmpty());
        assertNull(fileOps.readObject("notexist.dat"));
        assertEquals(-1, fileOps.getFileSize("notexist.txt"));
        assertTrue(fileOps.listFiles("notexist_dir").isEmpty());
    }
    
    // ==================== FILE INDEX TESTS ====================
    
    @Test
    public void testFileIndex() {
        FileOperations.FileIndex index = new FileOperations.FileIndex(10, 5);
        
        assertTrue(index.insert("key1"));
        assertTrue(index.insert("key2"));
        assertTrue(index.insert("key3"));
        
        assertTrue(index.search("key1") >= 0);
        assertTrue(index.search("key2") >= 0);
        assertEquals(-1, index.search("notexist"));
        
        assertTrue(index.delete("key1"));
        assertFalse(index.delete("notexist"));
        assertEquals(-1, index.search("key1"));
        
        assertTrue(index.getPrimaryLoadFactor() >= 0);
        assertTrue(index.getOverflowUsage() >= 0);
        assertTrue(index.getTotalRecords() > 0);
    }
    
    @Test
    public void testFileIndexOverflow() {
        FileOperations.FileIndex index = new FileOperations.FileIndex(3, 2);
        
        // Primary doldurana kadar ekle
        index.insert("a");
        index.insert("b");
        index.insert("c");
        index.insert("d"); // Overflow'a gitmeli
        index.insert("e");
        
        assertTrue(index.getOverflowUsage() > 0);
    }
    
    @Test
    public void testLinearQuotientIndex() {
        FileOperations.LinearQuotientIndex index = new FileOperations.LinearQuotientIndex(10);
        
        assertTrue(index.insert("key1"));
        assertTrue(index.insert("key2"));
        assertTrue(index.insert("key1")); // Duplicate
        
        assertTrue(index.search("key1") >= 0);
        
        assertTrue(index.delete("key1"));
        assertEquals(-1, index.search("key1"));
        
        assertTrue(index.getSize() > 0);
        assertTrue(index.getLoadFactor() < 1);
    }
    
    @Test
    public void testBrentHashIndex() {
        FileOperations.BrentHashIndex index = new FileOperations.BrentHashIndex(10);
        
        assertTrue(index.insert("key1"));
        assertTrue(index.insert("key2"));
        assertTrue(index.insert("key3"));
        
        assertTrue(index.search("key1") >= 0);
        
        assertTrue(index.delete("key1"));
        assertEquals(-1, index.search("key1"));
        
        assertTrue(index.getSize() > 0);
        assertEquals(2, index.getUsed());
    }
}

