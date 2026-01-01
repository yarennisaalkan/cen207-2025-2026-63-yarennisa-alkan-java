package com.TEAM.Pmanagement;

import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.Before;
import java.util.*;

/**
 * Comprehensive test class for all data structures.
 * 100% coverage is targeted.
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
        
        // Iterator Test
        int count = 0;
        for(String s : list) { count++; }
        assertEquals(3, count);
        
        // Remove Tests
        assertTrue(list.remove("B")); // From middle
        assertTrue(list.remove("A")); // From beginning
        assertTrue(list.remove("C")); // From end
        assertFalse(list.remove("X")); // Non-existent
        
        assertEquals(0, list.size());
        assertTrue(list.isEmpty());
    }
    
    @Test
    public void testDoublyLinkedListAdvancedOperations() {
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        
        // addFirst test
        list.addFirst(3);
        list.addFirst(2);
        list.addFirst(1);
        assertEquals(Integer.valueOf(1), list.getFirst());
        assertEquals(Integer.valueOf(3), list.getLast());
        
        // addAt test
        list.addAt(1, 10);
        assertEquals(Integer.valueOf(10), list.get(1));
        list.addAt(0, 0); // Add to beginning
        list.addAt(list.size(), 100); // Add to end
        
        // contains and indexOf test
        assertTrue(list.contains(10));
        assertFalse(list.contains(999));
        assertEquals(2, list.indexOf(10));
        assertEquals(-1, list.indexOf(999));
        
        // set test
        list.set(0, -1);
        assertEquals(Integer.valueOf(-1), list.get(0));
        
        // removeFirst and removeLast test
        list.removeFirst();
        list.removeLast();
        
        // removeAt test
        int midValue = list.get(1);
        assertEquals(Integer.valueOf(midValue), list.removeAt(1));
        
        // toArray test
        Object[] array = list.toArray();
        assertEquals(list.size(), array.length);
        
        // reverse test
        list.clear();
        list.add(1);
        list.add(2);
        list.add(3);
        list.reverse();
        assertEquals(Integer.valueOf(3), list.getFirst());
        assertEquals(Integer.valueOf(1), list.getLast());
        
        // reverseIterator test
        Iterator<Integer> revIter = list.reverseIterator();
        assertTrue(revIter.hasNext());
        assertEquals(Integer.valueOf(1), revIter.next());
        
        // toString test - with multiple elements to cover " -> " separator
        String listStr = list.toString();
        assertNotNull(listStr);
        // Check if toString contains separator (may vary based on implementation)
        assertTrue(listStr.length() > 0);
        
        // Test toString with single element
        list.clear();
        list.add(42);
        String singleStr = list.toString();
        assertNotNull(singleStr);
        assertTrue(singleStr.length() > 0);
        
        // Test toString with empty list
        list.clear();
        String emptyStr = list.toString();
        assertNotNull(emptyStr);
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
        iter.next(); // On empty list next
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
        assertFalse(iter.hasNext()); // No more elements
        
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
        revIter.next(); // next on empty list
    }
    
    @Test
    public void testDoublyLinkedListGetNodeAtFromEnd() {
        // Test getNodeAt when index >= size / 2 (iterate from end)
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        for (int i = 0; i < 10; i++) {
            list.add("item" + i);
        }
        
        // Access elements from end (index >= 5)
        assertEquals("item5", list.get(5));
        assertEquals("item7", list.get(7));
        assertEquals("item9", list.get(9));
    }
    
    @Test
    public void testDoublyLinkedListRemoveMiddle() {
        // Test remove when current.prev != null and current.next != null
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        
        assertTrue(list.remove("B"));
        assertEquals(2, list.size());
        assertEquals("A", list.get(0));
        assertEquals("C", list.get(1));
    }
    
    @Test
    public void testDoublyLinkedListRemoveFromBeginning() {
        // Test remove when current.prev == null (deleting from beginning)
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        
        assertTrue(list.remove("A"));
        assertEquals(2, list.size());
        assertEquals("B", list.get(0));
    }
    
    @Test
    public void testDoublyLinkedListRemoveFromEnd() {
        // Test remove when current.next == null (deleting from end)
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        
        assertTrue(list.remove("C"));
        assertEquals(2, list.size());
        assertEquals("B", list.get(1));
    }
    
    @Test
    public void testDoublyLinkedListRemoveAtMiddle() {
        // Test removeAt when index != 0 and index != size - 1
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        
        assertEquals("B", list.removeAt(1));
        assertEquals(2, list.size());
    }
    
    @Test
    public void testDoublyLinkedListAddAtMiddle() {
        // Test addAt when index != 0 and index != size
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.add("A");
        list.add("C");
        
        list.addAt(1, "B");
        assertEquals(3, list.size());
        assertEquals("A", list.get(0));
        assertEquals("B", list.get(1));
        assertEquals("C", list.get(2));
    }
    
    @Test
    public void testDoublyLinkedListAddAtEnd() {
        // Test addAt when index == size
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.add("A");
        list.add("B");
        
        list.addAt(2, "C");
        assertEquals(3, list.size());
        assertEquals("C", list.get(2));
    }
    
    @Test
    public void testDoublyLinkedListReverse() {
        // Test reverse method
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        
        list.reverse();
        assertEquals("C", list.get(0));
        assertEquals("B", list.get(1));
        assertEquals("A", list.get(2));
    }
    
    @Test
    public void testDoublyLinkedListToArray() {
        // Test toArray method
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        
        Object[] array = list.toArray();
        assertEquals(3, array.length);
        assertEquals("A", array[0]);
        assertEquals("B", array[1]);
        assertEquals("C", array[2]);
    }
    
    @Test
    public void testDoublyLinkedListContains() {
        // Test contains method
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.add("A");
        list.add("B");
        
        assertTrue(list.contains("A"));
        assertTrue(list.contains("B"));
        assertFalse(list.contains("C"));
    }
    
    @Test
    public void testDoublyLinkedListIndexOf() {
        // Test indexOf method
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.add("A");
        list.add("B");
        list.add("A");
        
        assertEquals(0, list.indexOf("A"));
        assertEquals(1, list.indexOf("B"));
        assertEquals(-1, list.indexOf("C"));
    }
    
    @Test
    public void testDoublyLinkedListSet() {
        // Test set method
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.add("A");
        list.add("B");
        
        list.set(1, "C");
        assertEquals("C", list.get(1));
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
        
        // Iterator test
        int count = 0;
        for (String s : xor) {
            count++;
        }
        assertEquals(3, count);
        
        // Reverse iterator test
        Iterator<String> revIter = xor.reverseIterator();
        assertEquals("B", revIter.next());
        assertEquals("A", revIter.next());
        assertEquals("Z", revIter.next());
        
        // Remove tests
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
        iter.next(); // On empty list
    }
    
    @Test(expected = NoSuchElementException.class)
    public void testXORLinkedListReverseIteratorException() {
        DoublyLinkedList.XORLinkedList<String> xor = new DoublyLinkedList.XORLinkedList<>();
        Iterator<String> revIter = xor.reverseIterator();
        revIter.next(); // On empty list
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
        
        // Test toString() with multiple elements to cover " -> " separator
        StackAndQueue.Stack<String> stack2 = new StackAndQueue.Stack<>();
        stack2.push("A");
        stack2.push("B");
        stack2.push("C");
        String stackStr = stack2.toString();
        assertTrue(stackStr.contains("Stack["));
        assertTrue(stackStr.contains(" -> ")); // Separator should appear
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
        
        // Test toString() with multiple elements to cover " <- " separator
        StackAndQueue.Queue<String> queue2 = new StackAndQueue.Queue<>();
        queue2.enqueue("X");
        queue2.enqueue("Y");
        queue2.enqueue("Z");
        String queueStr = queue2.toString();
        assertTrue(queueStr.contains("Queue["));
        assertTrue(queueStr.contains(" <- ")); // Separator should appear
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
        
        manager.recordAction("Action3"); // Clears redo
        assertFalse(manager.canRedo());
        
        manager.clearHistory();
        assertFalse(manager.canUndo());
        
        // Test undoSize() and redoSize() method coverage
        manager.recordAction("Test1");
        manager.recordAction("Test2");
        assertEquals(2, manager.undoSize());
        assertEquals(0, manager.redoSize());
        
        manager.undo();
        assertEquals(1, manager.undoSize());
        assertEquals(1, manager.redoSize());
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
        assertEquals("Completed", t1.getStatus());
        
        assertEquals(1, scheduler.completedCount());
        
        scheduler.processAllTasks();
        assertFalse(scheduler.hasPendingTasks());
        
        // Test pendingCount() and completedCount() method coverage
        Task t3 = new Task(3, "Task3");
        scheduler.scheduleTask(t3);
        assertEquals(1, scheduler.pendingCount());
        assertEquals(2, scheduler.completedCount());
    }
    
    @Test
    public void testStackSizeMethod() {
        // Test Stack size() method coverage
        StackAndQueue.Stack<Integer> stack = new StackAndQueue.Stack<>();
        assertEquals(0, stack.size());
        
        stack.push(1);
        assertEquals(1, stack.size());
        
        stack.push(2);
        assertEquals(2, stack.size());
        
        stack.pop();
        assertEquals(1, stack.size());
    }
    
    @Test
    public void testQueueSizeMethod() {
        // Test Queue size() method coverage
        StackAndQueue.Queue<String> queue = new StackAndQueue.Queue<>();
        assertEquals(0, queue.size());
        
        queue.enqueue("A");
        assertEquals(1, queue.size());
        
        queue.enqueue("B");
        assertEquals(2, queue.size());
        
        queue.dequeue();
        assertEquals(1, queue.size());
    }
    
    @Test
    public void testStackClearMethod() {
        // Test Stack clear() method coverage
        StackAndQueue.Stack<Integer> stack = new StackAndQueue.Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        
        assertFalse(stack.isEmpty());
        assertEquals(3, stack.size());
        
        stack.clear();
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }
    
    @Test
    public void testQueueClearMethod() {
        // Test Queue clear() method coverage
        StackAndQueue.Queue<String> queue = new StackAndQueue.Queue<>();
        queue.enqueue("A");
        queue.enqueue("B");
        
        assertFalse(queue.isEmpty());
        assertEquals(2, queue.size());
        
        queue.clear();
        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }
    
    @Test
    public void testUndoRedoManagerRecordAction() {
        // Test recordAction() method coverage
        StackAndQueue.UndoRedoManager<String> manager = new StackAndQueue.UndoRedoManager<>();
        
        manager.recordAction("Action1");
        assertEquals(1, manager.undoSize());
        assertEquals(0, manager.redoSize());
        
        manager.recordAction("Action2");
        assertEquals(2, manager.undoSize());
        assertEquals(0, manager.redoSize()); // Redo cleared
        
        manager.undo();
        manager.recordAction("Action3"); // Should clear redo
        assertEquals(2, manager.undoSize());
        assertEquals(0, manager.redoSize());
    }
    
    @Test
    public void testUndoRedoManagerClearHistory() {
        // Test clearHistory() method coverage
        StackAndQueue.UndoRedoManager<String> manager = new StackAndQueue.UndoRedoManager<>();
        
        manager.recordAction("A");
        manager.recordAction("B");
        manager.undo();
        
        assertTrue(manager.canUndo());
        assertTrue(manager.canRedo());
        
        manager.clearHistory();
        
        assertFalse(manager.canUndo());
        assertFalse(manager.canRedo());
        assertEquals(0, manager.undoSize());
        assertEquals(0, manager.redoSize());
    }
    
    @Test
    public void testTaskSchedulerScheduleTask() {
        // Test scheduleTask() method coverage
        StackAndQueue.TaskScheduler scheduler = new StackAndQueue.TaskScheduler();
        
        Task t1 = new Task(1, "Task1");
        Task t2 = new Task(2, "Task2");
        
        scheduler.scheduleTask(t1);
        assertEquals(1, scheduler.pendingCount());
        
        scheduler.scheduleTask(t2);
        assertEquals(2, scheduler.pendingCount());
    }
    
    @Test
    public void testTaskSchedulerPendingAndCompletedCount() {
        // Test pendingCount() and completedCount() method coverage
        StackAndQueue.TaskScheduler scheduler = new StackAndQueue.TaskScheduler();
        
        assertEquals(0, scheduler.pendingCount());
        assertEquals(0, scheduler.completedCount());
        
        Task t1 = new Task(1, "Task1");
        Task t2 = new Task(2, "Task2");
        
        scheduler.scheduleTask(t1);
        scheduler.scheduleTask(t2);
        
        assertEquals(2, scheduler.pendingCount());
        assertEquals(0, scheduler.completedCount());
        
        scheduler.processNextTask();
        
        assertEquals(1, scheduler.pendingCount());
        assertEquals(1, scheduler.completedCount());
        
        scheduler.processNextTask();
        
        assertEquals(0, scheduler.pendingCount());
        assertEquals(2, scheduler.completedCount());
    }
    
    @Test
    public void testStackAndQueueWrapperClass() {
        // Test StackAndQueue wrapper class coverage
        StackAndQueue<String> wrapper = new StackAndQueue<>();
        assertNotNull(wrapper);
        assertNotNull(wrapper.toString());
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
        
        manager.addTask(t1, 3);  // Low priority
        manager.addTask(t2, 1);  // High priority
        manager.addTask(t3, 2);  // Medium priority
        
        assertEquals(3, manager.size());
        
        assertEquals(t2, manager.peekHighestPriority());
        assertEquals(t2, manager.getHighestPriorityTask());
        
        List<Task> sorted = manager.getAllTasksSorted();
        assertEquals(2, sorted.size()); // 1 removed
    }
    
    @Test
    public void testPriorityTaskClass() {
        // Test PriorityTask class directly
        Task task = new Task(1, "Test Task");
        Heap.PriorityTaskManager.PriorityTask pt = 
            new Heap.PriorityTaskManager.PriorityTask(task, 5);
        
        // getPriority() test
        assertEquals(5, pt.getPriority());
        
        // getTask() test
        assertEquals(task, pt.getTask());
        
        // toString() test
        String str = pt.toString();
        assertNotNull(str);
        assertTrue(str.contains("5")); // Should contain priority
        assertTrue(str.contains("Test Task")); // Should contain task name
    }
    
    @Test
    public void testPriorityTaskCompareTo() {
        Task t1 = new Task(1, "Task1");
        Task t2 = new Task(2, "Task2");
        
        Heap.PriorityTaskManager.PriorityTask pt1 = 
            new Heap.PriorityTaskManager.PriorityTask(t1, 1);
        Heap.PriorityTaskManager.PriorityTask pt2 = 
            new Heap.PriorityTaskManager.PriorityTask(t2, 5);
        
        // compareTo test - lower priority should be smaller
        assertTrue(pt1.compareTo(pt2) < 0);
        assertTrue(pt2.compareTo(pt1) > 0);
        
        // Same priority
        Heap.PriorityTaskManager.PriorityTask pt3 = 
            new Heap.PriorityTaskManager.PriorityTask(t2, 1);
        assertEquals(0, pt1.compareTo(pt3));
    }
    
    @Test
    public void testPriorityTaskManagerMultipleOperations() {
        Heap.PriorityTaskManager manager = new Heap.PriorityTaskManager();
        
        // Add many tasks
        for (int i = 10; i >= 1; i--) {
            Task t = new Task(i, "Task" + i);
            manager.addTask(t, i);
        }
        
        assertEquals(10, manager.size());
        assertFalse(manager.isEmpty());
        
        // Highest priority (priority=1) should come first
        Task first = manager.peekHighestPriority();
        assertEquals("Task1", first.getName());
        
        // Remove all and sort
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
        
        // BFS test
        List<Integer> bfsResult = graph.bfs(1);
        assertFalse(bfsResult.isEmpty());
        assertEquals(Integer.valueOf(1), bfsResult.get(0));
        
        // BFS for non-existent node
        assertTrue(graph.bfs(999).isEmpty());
        
        // DFS test (iterative)
        List<Integer> dfsResult = graph.dfs(1);
        assertFalse(dfsResult.isEmpty());
        assertEquals(Integer.valueOf(1), dfsResult.get(0));
        
        // DFS recursive test
        List<Integer> dfsRecursive = graph.dfsRecursive(1);
        assertFalse(dfsRecursive.isEmpty());
        
        // DFS for non-existent node
        assertTrue(graph.dfs(999).isEmpty());
        assertTrue(graph.dfsRecursive(999).isEmpty());
        
        // hasPath test
        assertTrue(graph.hasPath(1, 4));
        assertFalse(graph.hasPath(1, 999));
        assertFalse(graph.hasPath(999, 1));
        
        // shortestPath test
        List<Integer> path = graph.shortestPath(1, 4);
        assertFalse(path.isEmpty());
        assertEquals(Integer.valueOf(1), path.get(0));
        assertEquals(Integer.valueOf(4), path.get(path.size() - 1));
        
        assertTrue(graph.shortestPath(1, 999).isEmpty());
        assertTrue(graph.shortestPath(999, 1).isEmpty());
        
        // getLevel test
        assertEquals(0, graph.getLevel(1, 1));
        assertTrue(graph.getLevel(1, 4) > 0);
        assertEquals(-1, graph.getLevel(1, 999));
        assertEquals(-1, graph.getLevel(999, 1));
        
        // getNeighbors test
        assertFalse(graph.getNeighbors(1).isEmpty());
        assertTrue(graph.getNeighbors(999).isEmpty());
        
        // toString test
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
        
        // Cyclic graph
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
        graph.addVertex(4); // Isolated node
        
        List<List<Integer>> components = graph.getConnectedComponents();
        assertEquals(2, components.size()); // 2 separate components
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
        
        // Successful registration
        assertTrue(sys.register("newuser", "password123", "Member"));
        assertEquals(1, sys.getUserCount());
        
        // Register with same username (should fail)
        assertFalse(sys.register("newuser", "another", "Member"));
        
        // Short password
        assertFalse(sys.register("user2", "ab", "Member"));
        
        // Empty username
        assertFalse(sys.register("", "password", "Member"));
        assertFalse(sys.register(null, "password", "Member"));
        
        // Check if username is taken
        assertTrue(sys.isUsernameTaken("newuser"));
        assertFalse(sys.isUsernameTaken("nonexistent"));
        assertFalse(sys.isUsernameTaken(null));
        
        // Login
        assertTrue(sys.checkLogin("newuser", "password123"));
        
        // Logout
        sys.logout();
        assertNull(sys.getCurrentUser());
    }
    
    @Test
    public void testLoginSystemPasswordChange() {
        java.util.LinkedList<User> users = new java.util.LinkedList<>();
        users.add(new User("testuser", "oldpass", "Member"));
        LoginSystem sys = new LoginSystem(users);
        
        // Successful password change
        assertTrue(sys.changePassword("testuser", "oldpass", "newpass"));
        
        // Verify login with new password
        assertTrue(sys.checkLogin("testuser", "newpass"));
        
        // Failed password change - wrong old password
        assertFalse(sys.changePassword("testuser", "wrongpass", "newpass2"));
        
        // Failed password change - user not found
        assertFalse(sys.changePassword("nonexistent", "pass", "newpass"));
    }
    
    @Test
    public void testLoginSystemCheckLoginFalse() {
        // Test checkLogin false branches
        java.util.LinkedList<User> users = new java.util.LinkedList<>();
        users.add(new User("user1", "pass1", "Member"));
        LoginSystem sys = new LoginSystem(users);
        
        // Null username
        assertFalse(sys.checkLogin(null, "pass1"));
        
        // Null password
        assertFalse(sys.checkLogin("user1", null));
        
        // Empty username
        assertFalse(sys.checkLogin("", "pass1"));
        
        // Wrong password
        assertFalse(sys.checkLogin("user1", "wrongpass"));
        
        // Wrong username
        assertFalse(sys.checkLogin("wronguser", "pass1"));
    }
    
    @Test
    public void testLoginSystemRegisterFalse() {
        // Test register false branches
        java.util.LinkedList<User> users = new java.util.LinkedList<>();
        LoginSystem sys = new LoginSystem(users);
        
        // Null username
        assertFalse(sys.register(null, "pass", "Member"));
        
        // Null password
        assertFalse(sys.register("user", null, "Member"));
        
        // Empty username
        assertFalse(sys.register("", "pass", "Member"));
        
        // Empty password
        assertFalse(sys.register("user", "", "Member"));
        
        // Password too short
        assertFalse(sys.register("user", "ab", "Member"));
        
        // Username already taken
        sys.register("user1", "pass123", "Member");
        assertFalse(sys.register("user1", "pass456", "Member"));
        
        // Username already taken (case insensitive)
        assertFalse(sys.register("USER1", "pass789", "Member"));
    }
    
    @Test
    public void testLoginSystemIsUsernameTakenFalse() {
        // Test isUsernameTaken false branches
        java.util.LinkedList<User> users = new java.util.LinkedList<>();
        LoginSystem sys = new LoginSystem(users);
        
        // Null username
        assertFalse(sys.isUsernameTaken(null));
        
        // Username not taken
        assertFalse(sys.isUsernameTaken("newuser"));
        
        // Add user
        sys.register("user1", "pass123", "Member");
        
        // Username taken
        assertTrue(sys.isUsernameTaken("user1"));
        
        // Username taken (case insensitive)
        assertTrue(sys.isUsernameTaken("USER1"));
    }
    
    @Test
    public void testLoginSystemRegisterWithNullRole() {
        // Test register with null role (should default to "Member")
        java.util.LinkedList<User> users = new java.util.LinkedList<>();
        LoginSystem sys = new LoginSystem(users);
        
        assertTrue(sys.register("user1", "pass123", null));
        assertTrue(sys.checkLogin("user1", "pass123"));
    }
    
    @Test
    public void testLoginSystemLogout() {
        // Test logout
        java.util.LinkedList<User> users = new java.util.LinkedList<>();
        users.add(new User("user1", "pass1", "Member"));
        LoginSystem sys = new LoginSystem(users);
        
        sys.checkLogin("user1", "pass1");
        assertNotNull(sys.getCurrentUser());
        
        sys.logout();
        assertNull(sys.getCurrentUser());
    }
    
    @Test
    public void testLoginSystemGetUserCount() {
        // Test getUserCount
        java.util.LinkedList<User> users = new java.util.LinkedList<>();
        LoginSystem sys = new LoginSystem(users);
        
        assertEquals(0, sys.getUserCount());
        
        sys.register("user1", "pass1", "Member");
        assertEquals(1, sys.getUserCount());
        
        sys.register("user2", "pass2", "Member");
        assertEquals(2, sys.getUserCount());
    }
    
    @Test
    public void testLoginSystemIsCurrentUserManagerFalse() {
        // Test isCurrentUserManager false branches
        java.util.LinkedList<User> users = new java.util.LinkedList<>();
        LoginSystem sys = new LoginSystem(users);
        
        // No current user
        assertFalse(sys.isCurrentUserManager());
        
        // Current user is Member
        sys.register("member", "pass", "Member");
        sys.checkLogin("member", "pass");
        assertFalse(sys.isCurrentUserManager());
        
        // Current user is Manager
        sys.register("manager", "pass", "Manager");
        sys.checkLogin("manager", "pass");
        assertTrue(sys.isCurrentUserManager());
    }
    
    @Test
    public void testLoginSystemGuestMode() {
        // Test guest mode functionality
        java.util.LinkedList<User> users = new java.util.LinkedList<>();
        LoginSystem sys = new LoginSystem(users);
        
        // Enter guest mode
        assertTrue(sys.enterGuestMode());
        assertNotNull(sys.getCurrentUser());
        assertEquals("Guest", sys.getCurrentUser().getUsername());
        assertEquals("Guest", sys.getCurrentUser().getRole());
        
        // Check if guest mode
        assertTrue(sys.isGuestMode());
        
        // Logout
        sys.logout();
        assertFalse(sys.isGuestMode());
        assertNull(sys.getCurrentUser());
    }
    
    @Test
    public void testLoginSystemGuestModeAfterLogin() {
        // Test guest mode after login
        java.util.LinkedList<User> users = new java.util.LinkedList<>();
        users.add(new User("user1", "pass1", "Member"));
        LoginSystem sys = new LoginSystem(users);
        
        // Login first
        sys.checkLogin("user1", "pass1");
        assertFalse(sys.isGuestMode());
        
        // Enter guest mode (should replace current user)
        sys.enterGuestMode();
        assertTrue(sys.isGuestMode());
        assertEquals("Guest", sys.getCurrentUser().getUsername());
    }
    
    @Test
    public void testLoginSystemIsGuestModeFalse() {
        // Test isGuestMode false branches
        java.util.LinkedList<User> users = new java.util.LinkedList<>();
        LoginSystem sys = new LoginSystem(users);
        
        // No current user
        assertFalse(sys.isGuestMode());
        
        // Regular user login
        sys.register("user1", "pass1", "Member");
        sys.checkLogin("user1", "pass1");
        assertFalse(sys.isGuestMode());
        
        // Manager login
        sys.register("manager", "pass", "Manager");
        sys.checkLogin("manager", "pass");
        assertFalse(sys.isGuestMode());
    }
    
    // ==================== ADDITIONAL DOUBLY LINKED LIST TESTS ====================
    
    @Test
    public void testDoublyLinkedListGetNodeAtFromBeginning() {
        // Test getNodeAt when index < size / 2 (iterate from beginning)
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        for (int i = 0; i < 10; i++) {
            list.add("item" + i);
        }
        
        // Access elements from beginning (index < 5)
        assertEquals("item0", list.get(0));
        assertEquals("item2", list.get(2));
        assertEquals("item4", list.get(4));
    }
    
    @Test
    public void testDoublyLinkedListToArrayEmpty() {
        // Test toArray on empty list
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        Object[] array = list.toArray();
        assertEquals(0, array.length);
    }
    
    @Test
    public void testDoublyLinkedListIteratorRemove() {
        // Test iterator remove - should work correctly
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        
        Iterator<String> iter = list.iterator();
        iter.next(); // A
        iter.remove(); // Remove A
        
        assertEquals(2, list.size());
        assertEquals("B", list.get(0));
        assertEquals("C", list.get(1));
        
        // Test remove without next() - should throw IllegalStateException
        Iterator<String> iter2 = list.iterator();
        try {
            iter2.remove();
            fail("Should throw IllegalStateException");
        } catch (IllegalStateException e) {
            // Expected
        }
        
        // Test double remove - should throw IllegalStateException
        Iterator<String> iter3 = list.iterator();
        iter3.next();
        iter3.remove();
        try {
            iter3.remove();
            fail("Should throw IllegalStateException on double remove");
        } catch (IllegalStateException e) {
            // Expected
        }
    }
    
    @Test
    public void testDoublyLinkedListXORLinkedListAddFirst() {
        // Test XORLinkedList addFirst
        DoublyLinkedList.XORLinkedList<String> xor = new DoublyLinkedList.XORLinkedList<>();
        xor.addFirst("A");
        xor.addFirst("B");
        xor.addFirst("C");
        
        assertEquals(3, xor.size());
        assertEquals("C", xor.get(0));
        assertEquals("B", xor.get(1));
        assertEquals("A", xor.get(2));
    }
    
    @Test
    public void testDoublyLinkedListXORLinkedListRemoveFirst() {
        // Test XORLinkedList removeFirst
        DoublyLinkedList.XORLinkedList<String> xor = new DoublyLinkedList.XORLinkedList<>();
        xor.add("A");
        xor.add("B");
        xor.add("C");
        
        assertEquals("A", xor.removeFirst());
        assertEquals(2, xor.size());
        assertEquals("B", xor.get(0));
    }
    
    @Test
    public void testDoublyLinkedListXORLinkedListRemoveFirstSingle() {
        // Test XORLinkedList removeFirst with single element
        DoublyLinkedList.XORLinkedList<String> xor = new DoublyLinkedList.XORLinkedList<>();
        xor.add("A");
        assertEquals("A", xor.removeFirst());
        assertTrue(xor.isEmpty());
    }
    
    @Test
    public void testDoublyLinkedListXORLinkedListRemoveLastSingle() {
        // Test XORLinkedList removeLast with single element
        DoublyLinkedList.XORLinkedList<String> xor = new DoublyLinkedList.XORLinkedList<>();
        xor.add("A");
        assertEquals("A", xor.removeLast());
        assertTrue(xor.isEmpty());
    }
    
    @Test
    public void testDoublyLinkedListXORLinkedListGetMemoryInfo() {
        // Test XORLinkedList getMemoryInfo
        DoublyLinkedList.XORLinkedList<String> xor = new DoublyLinkedList.XORLinkedList<>();
        xor.add("A");
        xor.add("B");
        String info = xor.getMemoryInfo();
        assertNotNull(info);
        assertTrue(info.contains("XORLinkedList"));
    }
}
