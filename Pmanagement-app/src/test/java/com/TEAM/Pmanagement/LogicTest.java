package com.TEAM.Pmanagement;

import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.Before;
import org.junit.After;
import java.io.File;
import java.util.List;

/**
 * Is mantigi siniflari icin test sinifi.
 * SccAlgorithm, ProjectManager siniflari test edilir.
 */
public class LogicTest {
    
    private static final String TEST_DATA_FILE = "test_logic_data.dat";
    
    @After
    public void cleanup() {
        new File(TEST_DATA_FILE).delete();
    }
    
    // ==================== SCC ALGORITHM TESTS ====================
    
    @Test
    public void testSccAlgorithmCycle() {
        DoublyLinkedList<Task> tasks = new DoublyLinkedList<>();
        Task t1 = new Task(1, "A");
        Task t2 = new Task(2, "B");
        
        // Cycle (1->2->1)
        t1.addDependency(2);
        t2.addDependency(1);
        tasks.add(t1);
        tasks.add(t2);
        
        SccAlgorithm scc = new SccAlgorithm();
        List<List<Integer>> cycles = scc.findCycles(tasks);
        assertFalse(cycles.isEmpty());
    }
    
    @Test
    public void testSccAlgorithmSelfLoop() {
        // Self Loop (1->1) coverage icin
        Task t3 = new Task(3, "C");
        t3.addDependency(3);
        DoublyLinkedList<Task> tasks2 = new DoublyLinkedList<>();
        tasks2.add(t3);
        
        SccAlgorithm scc = new SccAlgorithm();
        assertFalse(scc.findCycles(tasks2).isEmpty());
    }
    
    @Test
    public void testSccAlgorithmNoCycle() {
        DoublyLinkedList<Task> tasks = new DoublyLinkedList<>();
        Task t1 = new Task(1, "A");
        Task t2 = new Task(2, "B");
        Task t3 = new Task(3, "C");
        
        // Linear bagimlilik (dongu yok): 1 -> 2 -> 3
        t2.addDependency(1);
        t3.addDependency(2);
        tasks.add(t1);
        tasks.add(t2);
        tasks.add(t3);
        
        SccAlgorithm scc = new SccAlgorithm();
        List<List<Integer>> cycles = scc.findCycles(tasks);
        assertTrue(cycles.isEmpty());
    }
    
    @Test
    public void testSccAlgorithmComplexCycle() {
        DoublyLinkedList<Task> tasks = new DoublyLinkedList<>();
        Task t1 = new Task(1, "A");
        Task t2 = new Task(2, "B");
        Task t3 = new Task(3, "C");
        Task t4 = new Task(4, "D");
        
        // Karmasik dongu: 1->2->3->1 ve 4 izole
        t1.addDependency(2);
        t2.addDependency(3);
        t3.addDependency(1);
        
        tasks.add(t1);
        tasks.add(t2);
        tasks.add(t3);
        tasks.add(t4);
        
        SccAlgorithm scc = new SccAlgorithm();
        List<List<Integer>> cycles = scc.findCycles(tasks);
        assertFalse(cycles.isEmpty());
        
        // En az bir dongude 3 eleman olmali
        boolean found3Cycle = false;
        for (List<Integer> cycle : cycles) {
            if (cycle.size() == 3) {
                found3Cycle = true;
            }
        }
        assertTrue(found3Cycle);
    }
    
    @Test
    public void testSccAlgorithmEmptyTasks() {
        DoublyLinkedList<Task> emptyTasks = new DoublyLinkedList<>();
        SccAlgorithm scc = new SccAlgorithm();
        List<List<Integer>> cycles = scc.findCycles(emptyTasks);
        assertTrue(cycles.isEmpty());
    }
    
    @Test
    public void testSccAlgorithmInvalidDependency() {
        DoublyLinkedList<Task> tasks = new DoublyLinkedList<>();
        Task t1 = new Task(1, "A");
        
        // Var olmayan goreve bagimlilik
        t1.addDependency(999);
        tasks.add(t1);
        
        SccAlgorithm scc = new SccAlgorithm();
        List<List<Integer>> cycles = scc.findCycles(tasks);
        // Bu durumda dongu olmamali
        assertTrue(cycles.isEmpty());
    }
    
    // ==================== PROJECT MANAGER TESTS ====================
    
    @Test
    public void testProjectManagerBasicOperations() {
        ProjectManager pm = new ProjectManager();
        pm.setTestFile(TEST_DATA_FILE);
        
        // Create & List
        pm.createProject("TestP", "Desc");
        pm.listProjects(); // Print coverage
        assertEquals(1, pm.getProjects().size());
        
        // Get by ID
        Project p = pm.getProjectById(1);
        assertNotNull(p);
        assertEquals("TestP", p.getProjectName());
        
        assertNull(pm.getProjectById(999)); // Olmayan proje
    }
    
    @Test
    public void testProjectManagerTaskOperations() {
        ProjectManager pm = new ProjectManager();
        pm.setTestFile(TEST_DATA_FILE);
        
        pm.createProject("TestP", "Desc");
        
        // Add Task
        pm.addTaskToProject(1, "Task1");
        pm.addTaskToProject(1, "Task2");
        pm.addTaskToProject(99, "TaskFail"); // Hata durumu - olmayan proje
        
        Project p = pm.getProjectById(1);
        assertEquals(2, p.getTasks().size());
    }
    
    @Test
    public void testProjectManagerDependency() {
        ProjectManager pm = new ProjectManager();
        pm.setTestFile(TEST_DATA_FILE);
        
        pm.createProject("TestP", "Desc");
        pm.addTaskToProject(1, "Task1");
        pm.addTaskToProject(1, "Task2");
        
        // Dependency ekleme
        pm.addDependency(1, 1, 2); // Task 1, Task 2'ye bagimli
        pm.addDependency(99, 1, 1); // Proje yok
        pm.addDependency(1, 99, 1); // Task yok
        
        Project p = pm.getProjectById(1);
        Task t1 = null;
        for (Task t : p.getTasks()) {
            if (t.getId() == 1) t1 = t;
        }
        assertNotNull(t1);
        assertTrue(t1.getDependencies().contains(2));
    }
    
    @Test
    public void testProjectManagerAnalyzeHealth() {
        ProjectManager pm = new ProjectManager();
        pm.setTestFile(TEST_DATA_FILE);
        
        pm.createProject("TestP", "Desc");
        pm.addTaskToProject(1, "Task1");
        pm.addTaskToProject(1, "Task2");
        
        // Dongu olustur
        pm.addDependency(1, 1, 2);
        pm.addDependency(1, 2, 1);
        
        // Analyze
        pm.analyzeProjectHealth(1);
        pm.analyzeProjectHealth(99); // Olmayan proje
    }
    
    @Test
    public void testProjectManagerSaveLoad() {
        ProjectManager pm = new ProjectManager();
        pm.setTestFile(TEST_DATA_FILE);
        
        pm.createProject("TestP", "Desc");
        pm.saveData();
        
        // Yeni manager ile yukle
        ProjectManager pm2 = new ProjectManager();
        pm2.setTestFile(TEST_DATA_FILE);
        pm2.loadData();
    }
    
    @Test
    public void testProjectManagerEmptyList() {
        ProjectManager pm = new ProjectManager();
        pm.setTestFile(TEST_DATA_FILE);
        pm.listProjects(); // Bos liste coverage
    }
    
    @Test
    public void testProjectManagerUsers() {
        ProjectManager pm = new ProjectManager();
        
        // Varsayilan kullanicilar yuklenmiş olmali
        assertFalse(pm.getUsers().isEmpty());
    }
}
