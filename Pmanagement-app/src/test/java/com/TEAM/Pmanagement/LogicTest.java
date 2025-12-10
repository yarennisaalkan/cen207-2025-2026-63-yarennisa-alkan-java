package com.TEAM.Pmanagement;

import static org.junit.Assert.*;
import org.junit.Test;
import java.io.File;

public class LogicTest {
    @Test
    public void testSccAlgorithm() {
        DoublyLinkedList<Task> tasks = new DoublyLinkedList<>();
        Task t1 = new Task(1, "A");
        Task t2 = new Task(2, "B");
        
        // Cycle (1->2->1)
        t1.addDependency(2);
        t2.addDependency(1);
        tasks.add(t1); tasks.add(t2);
        
        SccAlgorithm scc = new SccAlgorithm();
        assertFalse(scc.findCycles(tasks).isEmpty());
        
        // Self Loop (1->1) coverage icin
        Task t3 = new Task(3, "C");
        t3.addDependency(3);
        DoublyLinkedList<Task> tasks2 = new DoublyLinkedList<>();
        tasks2.add(t3);
        assertFalse(scc.findCycles(tasks2).isEmpty());
    }
    
    @Test
    public void testProjectManager() {
        ProjectManager pm = new ProjectManager();
        pm.setTestFile("test_data.dat"); // Test dosyasi kullan
        
        // Create & List
        pm.createProject("TestP", "Desc");
        pm.listProjects(); // Print coverage
        assertEquals(1, pm.getProjects().size());
        
        // Add Task
        pm.addTaskToProject(1, "Task1");
        pm.addTaskToProject(99, "TaskFail"); // Hata durumu
        
        // Dependency
        pm.addDependency(1, 1, 1); // Task ID'leri otomatik 1'den baslar
        pm.addDependency(99, 1, 1); // Proje yok
        
        // Analyze
        pm.analyzeProjectHealth(1);
        pm.analyzeProjectHealth(99);
        
        // Save & Load Coverage
        pm.saveData();
        pm.loadData();
        
        // Temizlik
        new File("test_data.dat").delete();
    }
}