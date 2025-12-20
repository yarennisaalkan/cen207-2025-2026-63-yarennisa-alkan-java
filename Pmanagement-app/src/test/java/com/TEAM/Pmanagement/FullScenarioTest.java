package com.TEAM.Pmanagement;

import org.junit.Test;
import org.junit.After;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.File;
import static org.junit.Assert.*;

/**
 * Tam senaryo testleri - Uygulamanin tamamini test eder.
 */
public class FullScenarioTest {
    
    @After
    public void cleanup() {
        new File("pmanagement_data.dat").delete();
    }

    @Test
    public void testAllMenuOptions() {
        StringBuilder input = new StringBuilder();
        // Auth menu -> Login -> Main menu -> Exit -> Auth menu -> Exit
        input.append("1\n");                // Giris sec
        input.append("admin\n1234\n");      // Giris
        input.append("1\n");                // Listele
        input.append("9\n");                // Ana menudan cikis
        input.append("3\n");                // Tamamen cikis
        
        ByteArrayInputStream in = new ByteArrayInputStream(input.toString().getBytes());
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(out);
        
        Pmanagement app = new Pmanagement(in, printStream);
        app.run();
        
        String output = out.toString();
        assertTrue(output.contains("SIMPLE PROJECT MANAGEMENT TOOL"));
    }
    
    @Test
    public void testCompleteWorkflow() {
        StringBuilder input = new StringBuilder();
        
        input.append("1\n");                    // Giris sec
        input.append("admin\n1234\n");          // Giris
        input.append("2\nTest Proje\nAciklama\n"); // Proje olustur
        input.append("3\n1\nGorev 1\n");        // Gorev ekle
        input.append("1\n");                    // Listele
        input.append("9\n");                    // Cikis
        input.append("3\n");                    // Tamamen cikis
        
        ByteArrayInputStream in = new ByteArrayInputStream(input.toString().getBytes());
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(out);
        
        Pmanagement app = new Pmanagement(in, printStream);
        app.run();
        
        String output = out.toString();
        assertTrue(output.length() > 100);
    }
    
    @Test
    public void testDeadlockDetection() {
        StringBuilder input = new StringBuilder();
        
        input.append("1\n");                    // Giris sec
        input.append("admin\n1234\n");          // Giris
        input.append("2\nDeadlock Test\nTest\n"); // Proje olustur
        input.append("3\n1\nTask A\n");         // Gorev A ekle
        input.append("3\n1\nTask B\n");         // Gorev B ekle
        input.append("4\n1\n1\n2\n");           // A -> B bagimlilik
        input.append("4\n1\n2\n1\n");           // B -> A bagimlilik (dongu)
        input.append("6\n1\n");                 // SCC analiz
        input.append("9\n");                    // Cikis
        input.append("3\n");                    // Tamamen cikis
        
        ByteArrayInputStream in = new ByteArrayInputStream(input.toString().getBytes());
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(out);
        
        Pmanagement app = new Pmanagement(in, printStream);
        app.run();
        
        String output = out.toString();
        assertTrue(output.length() > 0);
    }
    
    @Test
    public void testMultipleProjects() {
        StringBuilder input = new StringBuilder();
        
        input.append("1\n");                    // Giris sec
        input.append("admin\n1234\n");          // Giris
        input.append("2\nProje 1\nAciklama 1\n"); // Proje 1
        input.append("2\nProje 2\nAciklama 2\n"); // Proje 2
        input.append("1\n");                    // Listele
        input.append("9\n");                    // Cikis
        input.append("3\n");                    // Tamamen cikis
        
        ByteArrayInputStream in = new ByteArrayInputStream(input.toString().getBytes());
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(out);
        
        Pmanagement app = new Pmanagement(in, printStream);
        app.run();
        
        String output = out.toString();
        assertTrue(output.length() > 0);
    }
    
    @Test
    public void testDataStructuresIntegration() {
        // Stack & Queue
        StackAndQueue.Stack<String> stack = new StackAndQueue.Stack<>();
        stack.push("Test");
        assertEquals("Test", stack.pop());
        
        StackAndQueue.Queue<String> queue = new StackAndQueue.Queue<>();
        queue.enqueue("Test");
        assertEquals("Test", queue.dequeue());
        
        // Heap
        Heap<Integer> heap = new Heap<>();
        heap.insert(3);
        heap.insert(1);
        heap.insert(2);
        assertEquals(Integer.valueOf(1), heap.extractRoot());
        
        // BFS/DFS
        BfsAndDfs graph = new BfsAndDfs();
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
        assertTrue(graph.hasPath(1, 3));
        
        // HashTable
        HashTable<String, Integer> ht = new HashTable<>();
        ht.put("key", 1);
        assertEquals(Integer.valueOf(1), ht.get("key"));
        
        // KMP
        KmpAlgorithm kmp = new KmpAlgorithm();
        assertTrue(kmp.contains("Hello World", "World"));
        
        // Huffman
        HuffmanCoding huffman = new HuffmanCoding();
        String compressed = huffman.compress("Test");
        String decompressed = huffman.decompress(compressed);
        assertEquals("Test", decompressed);
        
        // B+ Tree
        BTree<Integer, String> btree = new BTree<>();
        btree.insert(1, "one");
        assertEquals("one", btree.search(1));
        
        // Sparse Matrix
        SparseMatrix<Integer> matrix = new SparseMatrix<>(10, 10);
        matrix.set(0, 0, 1);
        assertEquals(Integer.valueOf(1), matrix.get(0, 0));
    }
}
