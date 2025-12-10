package com.TEAM.Pmanagement;

import static org.junit.Assert.*;
import org.junit.Test;

public class ModelsTest {
    @Test
    public void testUser() {
        User u = new User("test", "pass", "role");
        assertEquals("test", u.getUsername());
        assertEquals("pass", u.getPassword());
        assertEquals("role", u.getRole());
        assertNotNull(u.toString());
    }

    @Test
    public void testTask() {
        Task t = new Task(1, "Gorev");
        t.setStatus("Done");
        assertEquals("Done", t.getStatus());
        assertEquals(1, t.getId());
        assertEquals("Gorev", t.getName());
        
        User u = new User("ali", "1", "user");
        t.assignTo(u);
        assertEquals(u, t.getAssignedUser());
        
        t.addDependency(2);
        t.addDependency(2); // Ayni seyi eklememeli (Coverage icin)
        assertEquals(1, t.getDependencies().size());
        
        assertNotNull(t.toString());
        
        // Atanmamis gorev toString testi
        Task t2 = new Task(2, "Bos");
        assertNotNull(t2.toString());
    }

    @Test
    public void testProject() {
        Project p = new Project(1, "P1", "Desc");
        assertEquals(1, p.getId());
        assertEquals("P1", p.getProjectName());
        assertNotNull(p.getDescription()); // Bunu ekledigimizden emin ol Project.java'da
        
        Task t = new Task(1, "T");
        p.addTask(t);
        assertEquals(1, p.getTasks().size());
        assertNotNull(p.toString());
    }
    
    @Test
    public void testNode() {
        Node<String> node = new Node<>("Data");
        assertEquals("Data", node.data);
    }
}