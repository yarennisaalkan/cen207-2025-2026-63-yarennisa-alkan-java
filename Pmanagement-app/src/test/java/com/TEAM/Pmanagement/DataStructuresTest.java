package com.TEAM.Pmanagement;

import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.Before;
import java.util.*;

/**
 * Tum veri yapilari icin kapsamli test sinifi.
 * %100 coverage hedeflenmektedir.
 */
public class DataStructuresTest {
    
    // ==================== DOUBLY LINKED LIST TESTS ====================
    
    @Test
    public void testDoublyLinkedListBasicOperations() {
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
        
        list.add("A");
        list.add("B");
        list.add("C");
        assertEquals(3, list.size());
        assertFalse(list.isEmpty());
        
        // Iterator Testi
        int count = 0;
        for(String s : list) { count++; }
        assertEquals(3, count);
        
        // Remove Testleri
        assertTrue(list.remove("B")); // Ortadan
        assertTrue(list.remove("A")); // Bastan
        assertTrue(list.remove("C")); // Sondan
        assertFalse(list.remove("X")); // Olmayan
        
        assertEquals(0, list.size());
        assertTrue(list.isEmpty());
    }
    
    @Test
    public void testDoublyLinkedListAdvancedOperations() {
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        
        // addFirst testi
        list.addFirst(3);
        list.addFirst(2);
        list.addFirst(1);
        assertEquals(Integer.valueOf(1), list.getFirst());
        assertEquals(Integer.valueOf(3), list.getLast());
        
        // addAt testi
        list.addAt(1, 10);
        assertEquals(Integer.valueOf(10), list.get(1));
        list.addAt(0, 0); // Basa ekle
        list.addAt(list.size(), 100); // Sona ekle
        
        // contains ve indexOf testi
        assertTrue(list.contains(10));
        assertFalse(list.contains(999));
        assertEquals(2, list.indexOf(10));
        assertEquals(-1, list.indexOf(999));
        
        // set testi
        list.set(0, -1);
        assertEquals(Integer.valueOf(-1), list.get(0));
        
        // removeFirst ve removeLast testi
        list.removeFirst();
        list.removeLast();
        
        // removeAt testi
        int midValue = list.get(1);
        assertEquals(Integer.valueOf(midValue), list.removeAt(1));
        
        // toArray testi
        Object[] array = list.toArray();
        assertEquals(list.size(), array.length);
        
        // reverse testi
        list.clear();
        list.add(1);
        list.add(2);
        list.add(3);
        list.reverse();
        assertEquals(Integer.valueOf(3), list.getFirst());
        assertEquals(Integer.valueOf(1), list.getLast());
        
        // reverseIterator testi
        Iterator<Integer> revIter = list.reverseIterator();
        assertTrue(revIter.hasNext());
        assertEquals(Integer.valueOf(1), revIter.next());
        
        // toString testi
        assertNotNull(list.toString());
    }
    
    @Test(expected = IndexOutOfBoundsException.class)
    public void testDoublyLinkedListInvalidGet() {
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.get(0);
    }
    
    @Test(expected = NoSuchElementException.class)
    public void testDoublyLinkedListEmptyRemoveFirst() {
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.removeFirst();
    }
    
    @Test(expected = NoSuchElementException.class)
    public void testDoublyLinkedListEmptyRemoveLast() {
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.removeLast();
    }
    
    @Test(expected = NoSuchElementException.class)
    public void testDoublyLinkedListEmptyGetFirst() {
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.getFirst();
    }
    
    @Test(expected = NoSuchElementException.class)
    public void testDoublyLinkedListEmptyGetLast() {
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.getLast();
    }
    
    @Test(expected = NoSuchElementException.class)
    public void testDoublyLinkedListIteratorException() {
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        Iterator<String> iter = list.iterator();
        iter.next(); // Bos listede next
    }
    
    @Test
    public void testDoublyLinkedListIteratorFullCoverage() {
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        
        // Iterator hasNext ve next
        Iterator<Integer> iter = list.iterator();
        assertTrue(iter.hasNext());
        assertEquals(Integer.valueOf(1), iter.next());
        assertTrue(iter.hasNext());
        assertEquals(Integer.valueOf(2), iter.next());
        assertTrue(iter.hasNext());
        assertEquals(Integer.valueOf(3), iter.next());
        assertFalse(iter.hasNext()); // Artik eleman yok
        
        // Reverse iterator
        Iterator<Integer> revIter = list.reverseIterator();
        assertTrue(revIter.hasNext());
        assertEquals(Integer.valueOf(3), revIter.next());
        assertEquals(Integer.valueOf(2), revIter.next());
        assertEquals(Integer.valueOf(1), revIter.next());
        assertFalse(revIter.hasNext());
    }
    
    @Test(expected = NoSuchElementException.class)
    public void testDoublyLinkedListReverseIteratorException() {
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        Iterator<String> revIter = list.reverseIterator();
        revIter.next(); // Bos listede next
    }
    
    @Test
    public void testDoublyLinkedListIteratorSingleElement() {
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.add("only");
        
        Iterator<String> iter = list.iterator();
        assertTrue(iter.hasNext());
        assertEquals("only", iter.next());
        assertFalse(iter.hasNext());
        
        Iterator<String> revIter = list.reverseIterator();
        assertTrue(revIter.hasNext());
        assertEquals("only", revIter.next());
        assertFalse(revIter.hasNext());
    }
    
    // ==================== XOR LINKED LIST TESTS ====================
    
    @Test
    public void testXORLinkedList() {
        DoublyLinkedList.XORLinkedList<String> xor = new DoublyLinkedList.XORLinkedList<>();
        assertTrue(xor.isEmpty());
        
        xor.add("A");
        xor.add("B");
        xor.addFirst("Z");
        
        assertEquals(3, xor.size());
        assertEquals("Z", xor.get(0));
        assertEquals("A", xor.get(1));
        assertEquals("B", xor.get(2));
        
        // Iterator testi
        int count = 0;
        for (String s : xor) {
            count++;
        }
        assertEquals(3, count);
        
        // Reverse iterator testi
        Iterator<String> revIter = xor.reverseIterator();
        assertEquals("B", revIter.next());
        assertEquals("A", revIter.next());
        assertEquals("Z", revIter.next());
        
        // Remove testleri
        assertEquals("Z", xor.removeFirst());
        assertEquals("B", xor.removeLast());
        
        assertNotNull(xor.getMemoryInfo());
        assertNotNull(xor.toString());
    }
    
    @Test(expected = NoSuchElementException.class)
    public void testXORLinkedListEmptyRemove() {
        DoublyLinkedList.XORLinkedList<String> xor = new DoublyLinkedList.XORLinkedList<>();
        xor.removeFirst();
    }
    
    @Test(expected = IndexOutOfBoundsException.class)
    public void testXORLinkedListInvalidIndex() {
        DoublyLinkedList.XORLinkedList<String> xor = new DoublyLinkedList.XORLinkedList<>();
        xor.get(0);
    }
    
    @Test
    public void testXORLinkedListIteratorFullCoverage() {
        DoublyLinkedList.XORLinkedList<Integer> xor = new DoublyLinkedList.XORLinkedList<>();
        xor.add(1);
        xor.add(2);
        xor.add(3);
        
        // Forward iterator
        Iterator<Integer> iter = xor.iterator();
        assertTrue(iter.hasNext());
        assertEquals(Integer.valueOf(1), iter.next());
        assertTrue(iter.hasNext());
        assertEquals(Integer.valueOf(2), iter.next());
        assertTrue(iter.hasNext());
        assertEquals(Integer.valueOf(3), iter.next());
        assertFalse(iter.hasNext());
        
        // Reverse iterator
        Iterator<Integer> revIter = xor.reverseIterator();
        assertTrue(revIter.hasNext());
        assertEquals(Integer.valueOf(3), revIter.next());
        assertEquals(Integer.valueOf(2), revIter.next());
        assertEquals(Integer.valueOf(1), revIter.next());
        assertFalse(revIter.hasNext());
    }
    
    @Test(expected = NoSuchElementException.class)
    public void testXORLinkedListIteratorException() {
        DoublyLinkedList.XORLinkedList<String> xor = new DoublyLinkedList.XORLinkedList<>();
        Iterator<String> iter = xor.iterator();
        iter.next(); // Bos listede
    }
    
    @Test(expected = NoSuchElementException.class)
    public void testXORLinkedListReverseIteratorException() {
        DoublyLinkedList.XORLinkedList<String> xor = new DoublyLinkedList.XORLinkedList<>();
        Iterator<String> revIter = xor.reverseIterator();
        revIter.next(); // Bos listede
    }
    
    @Test(expected = NoSuchElementException.class)
    public void testXORLinkedListRemoveLastEmpty() {
        DoublyLinkedList.XORLinkedList<String> xor = new DoublyLinkedList.XORLinkedList<>();
        xor.removeLast();
    }
    
    @Test
    public void testXORLinkedListSingleElement() {
        DoublyLinkedList.XORLinkedList<String> xor = new DoublyLinkedList.XORLinkedList<>();
        xor.add("single");
        
        assertEquals(1, xor.size());
        assertEquals("single", xor.get(0));
        
        // Iterator
        Iterator<String> iter = xor.iterator();
        assertTrue(iter.hasNext());
        assertEquals("single", iter.next());
        assertFalse(iter.hasNext());
        
        // Reverse iterator
        Iterator<String> revIter = xor.reverseIterator();
        assertTrue(revIter.hasNext());
        assertEquals("single", revIter.next());
        assertFalse(revIter.hasNext());
        
        // Remove
        assertEquals("single", xor.removeFirst());
        assertTrue(xor.isEmpty());
    }
    
    // ==================== STACK AND QUEUE TESTS ====================
    
    @Test
    public void testStack() {
        StackAndQueue.Stack<Integer> stack = new StackAndQueue.Stack<>();
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
        
        stack.push(1);
        stack.push(2);
        stack.push(3);
        
        assertEquals(3, stack.size());
        assertFalse(stack.isEmpty());
        assertEquals(Integer.valueOf(3), stack.peek());
        
        assertTrue(stack.contains(2));
        assertFalse(stack.contains(999));
        
        assertEquals(Integer.valueOf(3), stack.pop());
        assertEquals(Integer.valueOf(2), stack.pop());
        
        stack.clear();
        assertTrue(stack.isEmpty());
        
        assertNotNull(stack.toString());
    }
    
    @Test(expected = NoSuchElementException.class)
    public void testStackEmptyPop() {
        StackAndQueue.Stack<Integer> stack = new StackAndQueue.Stack<>();
        stack.pop();
    }
    
    @Test(expected = NoSuchElementException.class)
    public void testStackEmptyPeek() {
        StackAndQueue.Stack<Integer> stack = new StackAndQueue.Stack<>();
        stack.peek();
    }
    
    @Test
    public void testQueue() {
        StackAndQueue.Queue<String> queue = new StackAndQueue.Queue<>();
        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
        
        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");
        
        assertEquals(3, queue.size());
        assertEquals("A", queue.peek());
        
        assertTrue(queue.contains("B"));
        assertFalse(queue.contains("Z"));
        
        assertEquals("A", queue.dequeue());
        assertEquals("B", queue.dequeue());
        
        queue.clear();
        assertTrue(queue.isEmpty());
        
        assertNotNull(queue.toString());
    }
    
    @Test(expected = NoSuchElementException.class)
    public void testQueueEmptyDequeue() {
        StackAndQueue.Queue<String> queue = new StackAndQueue.Queue<>();
        queue.dequeue();
    }
    
    @Test(expected = NoSuchElementException.class)
    public void testQueueEmptyPeek() {
        StackAndQueue.Queue<String> queue = new StackAndQueue.Queue<>();
        queue.peek();
    }
    
    @Test
    public void testUndoRedoManager() {
        StackAndQueue.UndoRedoManager<String> manager = new StackAndQueue.UndoRedoManager<>();
        
        assertFalse(manager.canUndo());
        assertFalse(manager.canRedo());
        assertNull(manager.undo());
        assertNull(manager.redo());
        
        manager.recordAction("Action1");
        manager.recordAction("Action2");
        
        assertTrue(manager.canUndo());
        assertEquals(2, manager.undoSize());
        
        assertEquals("Action2", manager.undo());
        assertTrue(manager.canRedo());
        assertEquals(1, manager.redoSize());
        
        assertEquals("Action2", manager.redo());
        
        manager.recordAction("Action3"); // Redo'yu temizler
        assertFalse(manager.canRedo());
        
        manager.clearHistory();
        assertFalse(manager.canUndo());
    }
    
    @Test
    public void testTaskScheduler() {
        StackAndQueue.TaskScheduler scheduler = new StackAndQueue.TaskScheduler();
        
        assertFalse(scheduler.hasPendingTasks());
        assertNull(scheduler.peekNextTask());
        assertNull(scheduler.processNextTask());
        
        Task t1 = new Task(1, "Task1");
        Task t2 = new Task(2, "Task2");
        
        scheduler.scheduleTask(t1);
        scheduler.scheduleTask(t2);
        
        assertTrue(scheduler.hasPendingTasks());
        assertEquals(2, scheduler.pendingCount());
        assertEquals(0, scheduler.completedCount());
        
        assertEquals(t1, scheduler.peekNextTask());
        assertEquals(t1, scheduler.processNextTask());
        assertEquals("Tamamlandi", t1.getStatus());
        
        assertEquals(1, scheduler.completedCount());
        
        scheduler.processAllTasks();
        assertFalse(scheduler.hasPendingTasks());
    }
    
    // ==================== HEAP TESTS ====================
    
    @Test
    public void testMinHeap() {
        Heap<Integer> minHeap = new Heap<>(true);
        assertTrue(minHeap.isMinHeap());
        assertTrue(minHeap.isEmpty());
        
        minHeap.insert(5);
        minHeap.insert(3);
        minHeap.insert(8);
        minHeap.insert(1);
        
        assertEquals(4, minHeap.size());
        assertEquals(Integer.valueOf(1), minHeap.peek());
        
        assertTrue(minHeap.contains(3));
        assertFalse(minHeap.contains(999));
        
        assertEquals(Integer.valueOf(1), minHeap.extractRoot());
        assertEquals(Integer.valueOf(3), minHeap.peek());
        
        minHeap.clear();
        assertTrue(minHeap.isEmpty());
        
        assertNotNull(minHeap.toString());
    }
    
    @Test
    public void testMaxHeap() {
        Heap<Integer> maxHeap = new Heap<>(false);
        assertFalse(maxHeap.isMinHeap());
        
        maxHeap.insert(5);
        maxHeap.insert(3);
        maxHeap.insert(8);
        maxHeap.insert(1);
        
        assertEquals(Integer.valueOf(8), maxHeap.peek());
        assertEquals(Integer.valueOf(8), maxHeap.extractRoot());
    }
    
    @Test
    public void testHeapSort() {
        Heap<Integer> heap = new Heap<>(true);
        heap.insert(5);
        heap.insert(3);
        heap.insert(8);
        heap.insert(1);
        
        List<Integer> sorted = heap.heapSort();
        assertEquals(Arrays.asList(1, 3, 5, 8), sorted);
    }
    
    @Test
    public void testBuildHeap() {
        Heap<Integer> heap = new Heap<>(true);
        heap.buildHeap(Arrays.asList(5, 3, 8, 1, 9, 2));
        
        assertEquals(Integer.valueOf(1), heap.peek());
    }
    
    @Test(expected = NoSuchElementException.class)
    public void testHeapEmptyExtract() {
        Heap<Integer> heap = new Heap<>();
        heap.extractRoot();
    }
    
    @Test(expected = NoSuchElementException.class)
    public void testHeapEmptyPeek() {
        Heap<Integer> heap = new Heap<>();
        heap.peek();
    }
    
    @Test
    public void testPriorityTaskManager() {
        Heap.PriorityTaskManager manager = new Heap.PriorityTaskManager();
        
        assertTrue(manager.isEmpty());
        assertNull(manager.getHighestPriorityTask());
        assertNull(manager.peekHighestPriority());
        
        Task t1 = new Task(1, "Low");
        Task t2 = new Task(2, "High");
        Task t3 = new Task(3, "Medium");
        
        manager.addTask(t1, 3);  // Dusuk oncelik
        manager.addTask(t2, 1);  // Yuksek oncelik
        manager.addTask(t3, 2);  // Orta oncelik
        
        assertEquals(3, manager.size());
        
        assertEquals(t2, manager.peekHighestPriority());
        assertEquals(t2, manager.getHighestPriorityTask());
        
        List<Task> sorted = manager.getAllTasksSorted();
        assertEquals(2, sorted.size()); // 1 tane cikarildi
    }
    
    @Test
    public void testPriorityTaskClass() {
        // PriorityTask sinifini dogrudan test et
        Task task = new Task(1, "Test Task");
        Heap.PriorityTaskManager.PriorityTask pt = 
            new Heap.PriorityTaskManager.PriorityTask(task, 5);
        
        // getPriority() testi
        assertEquals(5, pt.getPriority());
        
        // getTask() testi
        assertEquals(task, pt.getTask());
        
        // toString() testi
        String str = pt.toString();
        assertNotNull(str);
        assertTrue(str.contains("5")); // Priority icermeli
        assertTrue(str.contains("Test Task")); // Task name icermeli
    }
    
    @Test
    public void testPriorityTaskCompareTo() {
        Task t1 = new Task(1, "Task1");
        Task t2 = new Task(2, "Task2");
        
        Heap.PriorityTaskManager.PriorityTask pt1 = 
            new Heap.PriorityTaskManager.PriorityTask(t1, 1);
        Heap.PriorityTaskManager.PriorityTask pt2 = 
            new Heap.PriorityTaskManager.PriorityTask(t2, 5);
        
        // compareTo testi - dusuk priority daha kucuk olmali
        assertTrue(pt1.compareTo(pt2) < 0);
        assertTrue(pt2.compareTo(pt1) > 0);
        
        // Ayni priority
        Heap.PriorityTaskManager.PriorityTask pt3 = 
            new Heap.PriorityTaskManager.PriorityTask(t2, 1);
        assertEquals(0, pt1.compareTo(pt3));
    }
    
    @Test
    public void testPriorityTaskManagerMultipleOperations() {
        Heap.PriorityTaskManager manager = new Heap.PriorityTaskManager();
        
        // Cok sayida gorev ekle
        for (int i = 10; i >= 1; i--) {
            Task t = new Task(i, "Task" + i);
            manager.addTask(t, i);
        }
        
        assertEquals(10, manager.size());
        assertFalse(manager.isEmpty());
        
        // En yuksek oncelikli (priority=1) ilk cikmali
        Task first = manager.peekHighestPriority();
        assertEquals("Task1", first.getName());
        
        // Hepsini cikar ve sirala
        List<Task> allTasks = manager.getAllTasksSorted();
        assertEquals(10, allTasks.size());
    }
    
    // ==================== BFS AND DFS TESTS ====================
    
    @Test
    public void testBfsAndDfs() {
        BfsAndDfs graph = new BfsAndDfs();
        
        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 4);
        graph.addEdge(3, 4);
        graph.addUndirectedEdge(4, 5);
        
        assertEquals(5, graph.getVertexCount());
        assertTrue(graph.getEdgeCount() >= 5);
        assertTrue(graph.containsVertex(1));
        assertFalse(graph.containsVertex(100));
        
        // BFS testi
        List<Integer> bfsResult = graph.bfs(1);
        assertFalse(bfsResult.isEmpty());
        assertEquals(Integer.valueOf(1), bfsResult.get(0));
        
        // Olmayan dugum icin BFS
        assertTrue(graph.bfs(999).isEmpty());
        
        // DFS testi (iterative)
        List<Integer> dfsResult = graph.dfs(1);
        assertFalse(dfsResult.isEmpty());
        assertEquals(Integer.valueOf(1), dfsResult.get(0));
        
        // DFS recursive testi
        List<Integer> dfsRecursive = graph.dfsRecursive(1);
        assertFalse(dfsRecursive.isEmpty());
        
        // Olmayan dugum icin DFS
        assertTrue(graph.dfs(999).isEmpty());
        assertTrue(graph.dfsRecursive(999).isEmpty());
        
        // hasPath testi
        assertTrue(graph.hasPath(1, 4));
        assertFalse(graph.hasPath(1, 999));
        assertFalse(graph.hasPath(999, 1));
        
        // shortestPath testi
        List<Integer> path = graph.shortestPath(1, 4);
        assertFalse(path.isEmpty());
        assertEquals(Integer.valueOf(1), path.get(0));
        assertEquals(Integer.valueOf(4), path.get(path.size() - 1));
        
        assertTrue(graph.shortestPath(1, 999).isEmpty());
        assertTrue(graph.shortestPath(999, 1).isEmpty());
        
        // getLevel testi
        assertEquals(0, graph.getLevel(1, 1));
        assertTrue(graph.getLevel(1, 4) > 0);
        assertEquals(-1, graph.getLevel(1, 999));
        assertEquals(-1, graph.getLevel(999, 1));
        
        // getNeighbors testi
        assertFalse(graph.getNeighbors(1).isEmpty());
        assertTrue(graph.getNeighbors(999).isEmpty());
        
        // toString testi
        assertNotNull(graph.toString());
    }
    
    @Test
    public void testTopologicalSort() {
        BfsAndDfs dag = new BfsAndDfs();
        dag.addEdge(1, 2);
        dag.addEdge(1, 3);
        dag.addEdge(2, 4);
        dag.addEdge(3, 4);
        
        List<Integer> topoSort = dag.topologicalSort();
        assertFalse(topoSort.isEmpty());
        
        // 1 her zaman 2 ve 3'ten once olmali
        assertTrue(topoSort.indexOf(1) < topoSort.indexOf(2));
        assertTrue(topoSort.indexOf(1) < topoSort.indexOf(3));
    }
    
    @Test
    public void testHasCycle() {
        // Dongusuz graf
        BfsAndDfs acyclic = new BfsAndDfs();
        acyclic.addEdge(1, 2);
        acyclic.addEdge(2, 3);
        assertFalse(acyclic.hasCycle());
        
        // Dongulu graf
        BfsAndDfs cyclic = new BfsAndDfs();
        cyclic.addEdge(1, 2);
        cyclic.addEdge(2, 3);
        cyclic.addEdge(3, 1);
        assertTrue(cyclic.hasCycle());
    }
    
    @Test
    public void testConnectedComponents() {
        BfsAndDfs graph = new BfsAndDfs();
        graph.addUndirectedEdge(1, 2);
        graph.addUndirectedEdge(2, 3);
        graph.addVertex(4); // Izole dugum
        
        List<List<Integer>> components = graph.getConnectedComponents();
        assertEquals(2, components.size()); // 2 ayri bilesen
    }
    
    @Test
    public void testGraphClear() {
        BfsAndDfs graph = new BfsAndDfs();
        graph.addEdge(1, 2);
        graph.clear();
        assertEquals(0, graph.getVertexCount());
    }
    
    // ==================== LOGIN SYSTEM TESTS ====================
    
    @Test
    public void testLoginSystem() {
        java.util.LinkedList<User> users = new java.util.LinkedList<>();
        users.add(new User("admin", "123", "Manager"));
        LoginSystem sys = new LoginSystem(users);
        
        assertTrue(sys.checkLogin("admin", "123"));
        assertNotNull(sys.getCurrentUser());
        assertTrue(sys.isCurrentUserManager());
        
        assertFalse(sys.checkLogin("admin", "wrong"));
        assertFalse(sys.checkLogin("ghost", "123"));
        assertFalse(sys.checkLogin(null, "123"));
        assertFalse(sys.checkLogin("", "123"));
    }
    
    @Test
    public void testLoginSystemRegistration() {
        java.util.LinkedList<User> users = new java.util.LinkedList<>();
        LoginSystem sys = new LoginSystem(users);
        
        // Basarili kayit
        assertTrue(sys.register("newuser", "password123", "Member"));
        assertEquals(1, sys.getUserCount());
        
        // Ayni kullanici adi ile kayit (basarisiz)
        assertFalse(sys.register("newuser", "another", "Member"));
        
        // Kisa sifre
        assertFalse(sys.register("user2", "ab", "Member"));
        
        // Bos kullanici adi
        assertFalse(sys.register("", "password", "Member"));
        assertFalse(sys.register(null, "password", "Member"));
        
        // Kullanici adi alinmis mi kontrol
        assertTrue(sys.isUsernameTaken("newuser"));
        assertFalse(sys.isUsernameTaken("nonexistent"));
        assertFalse(sys.isUsernameTaken(null));
        
        // Giris yap
        assertTrue(sys.checkLogin("newuser", "password123"));
        
        // Cikis yap
        sys.logout();
        assertNull(sys.getCurrentUser());
    }
    
    @Test
    public void testLoginSystemPasswordChange() {
        java.util.LinkedList<User> users = new java.util.LinkedList<>();
        users.add(new User("testuser", "oldpass", "Member"));
        LoginSystem sys = new LoginSystem(users);
        
        // Basarili sifre degisikligi
        assertTrue(sys.changePassword("testuser", "oldpass", "newpass"));
        
        // Yanlis eski sifre
        assertFalse(sys.changePassword("testuser", "wrongold", "newpass"));
        
        // Olmayan kullanici
        assertFalse(sys.changePassword("nonexistent", "pass", "newpass"));
    }
}
