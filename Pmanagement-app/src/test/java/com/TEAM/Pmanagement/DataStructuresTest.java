package com.TEAM.Pmanagement;

import static org.junit.Assert.*;
import org.junit.Test;
import java.util.Iterator;
import java.util.LinkedList;

public class DataStructuresTest {
    @Test
    public void testDoublyLinkedList() {
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        assertTrue(list.isEmpty());
        
        list.add("A");
        list.add("B");
        list.add("C");
        assertEquals(3, list.size());
        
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
    }
    
    @Test
    public void testLoginSystem() {
        LinkedList<User> users = new LinkedList<>();
        users.add(new User("admin", "123", "M"));
        LoginSystem sys = new LoginSystem(users);
        
        assertTrue(sys.checkLogin("admin", "123"));
        assertNotNull(sys.getCurrentUser());
        
        assertFalse(sys.checkLogin("admin", "wrong"));
        assertFalse(sys.checkLogin("ghost", "123"));
    }
}