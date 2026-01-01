package com.TEAM.Pmanagement;

import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Test class for model classes.
 * User, Task, Project, Node classes are tested.
 */
public class ModelsTest {
    
    @Test
    public void testUser() {
        User u = new User("test", "pass", "role");
        assertEquals("test", u.getUsername());
        assertEquals("pass", u.getPassword());
        assertEquals("role", u.getRole());
        assertNotNull(u.toString());
        assertTrue(u.toString().contains("test"));
    }

    @Test
    public void testTask() {
        Task t = new Task(1, "Task");
        
        // Default values
        assertEquals(1, t.getId());
        assertEquals("Task", t.getName());
        assertEquals("Pending", t.getStatus());
        assertNull(t.getAssignedUser());
        assertTrue(t.getDependencies().isEmpty());
        
        // Change status
        t.setStatus("Done");
        assertEquals("Done", t.getStatus());
        
        // Assign user
        User u = new User("ali", "1", "user");
        t.assignTo(u);
        assertEquals(u, t.getAssignedUser());
        
        // Add dependency
        t.addDependency(2);
        t.addDependency(2); // Should not add same thing (for coverage)
        t.addDependency(3);
        assertEquals(2, t.getDependencies().size());
        
        assertNotNull(t.toString());
        assertTrue(t.toString().contains("Task"));
        
        // Unassigned task toString test
        Task t2 = new Task(2, "Empty");
        assertNotNull(t2.toString());
        assertTrue(t2.toString().contains("Not Assigned"));
        
        // Assigned task toString test (assignedUser != null branch)
        Task t3 = new Task(3, "Assigned Task");
        User assignedUser = new User("assigneduser", "pass", "Member");
        t3.assignTo(assignedUser);
        String t3Str = t3.toString();
        assertNotNull(t3Str);
        assertTrue(t3Str.contains("assigneduser")); // Should contain username
    }

    @Test
    public void testProject() {
        Project p = new Project(1, "P1", "Desc");
        assertEquals(1, p.getId());
        assertEquals("P1", p.getProjectName());
        assertEquals("Desc", p.getDescription());
        
        // Tasks should be empty
        assertEquals(0, p.getTasks().size());
        
        // Add task
        Task t = new Task(1, "T");
        p.addTask(t);
        assertEquals(1, p.getTasks().size());
        
        // toString
        assertNotNull(p.toString());
        assertTrue(p.toString().contains("P1"));
        assertTrue(p.toString().contains("1")); // Task count
    }
    
    @Test
    public void testNode() {
        Node<String> node = new Node<>("Data");
        assertEquals("Data", node.data);
        assertNull(node.prev);
        assertNull(node.next);
        
        // Test other node types
        Node<Integer> intNode = new Node<>(42);
        assertEquals(Integer.valueOf(42), intNode.data);
        
        // prev and next link test
        Node<String> node2 = new Node<>("Data2");
        node.next = node2;
        node2.prev = node;
        
        assertEquals(node2, node.next);
        assertEquals(node, node2.prev);
    }
    
    @Test
    public void testProjectWithMultipleTasks() {
        Project p = new Project(1, "Test Project", "A test project");
        
        Task t1 = new Task(1, "Task 1");
        Task t2 = new Task(2, "Task 2");
        Task t3 = new Task(3, "Task 3");
        
        p.addTask(t1);
        p.addTask(t2);
        p.addTask(t3);
        
        assertEquals(3, p.getTasks().size());
        
        // Iterate over tasks
        int count = 0;
        for (Task t : p.getTasks()) {
            count++;
        }
        assertEquals(3, count);
    }
    
    @Test
    public void testTaskDependencyChain() {
        Task t1 = new Task(1, "Task 1");
        Task t2 = new Task(2, "Task 2");
        Task t3 = new Task(3, "Task 3");
        
        // t1 -> t2 -> t3 chain
        t2.addDependency(1);
        t3.addDependency(2);
        
        assertTrue(t2.getDependencies().contains(1));
        assertTrue(t3.getDependencies().contains(2));
    }
}
