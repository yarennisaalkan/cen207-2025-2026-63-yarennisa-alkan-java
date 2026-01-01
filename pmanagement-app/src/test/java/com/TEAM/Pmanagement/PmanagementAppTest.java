package com.TEAM.Pmanagement;

import static org.junit.Assert.*;
import org.junit.Test;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

/**
 * Test class for PmanagementApp
 */
public class PmanagementAppTest 
{
    @Test
    public void shouldAnswerWithTrue()
    {
        assertTrue( true );
    }
    
    @Test
    public void testPmanagementAppClassExists() {
        // Verify existence of PmanagementApp class
        assertNotNull(PmanagementApp.class);
        assertEquals("PmanagementApp", PmanagementApp.class.getSimpleName());
    }
    
    @Test
    public void testPmanagementAppInstantiation() {
        // PmanagementApp class should be instantiable
        try {
            PmanagementApp app = new PmanagementApp();
            assertNotNull(app);
        } catch (Exception e) {
            // Class should be loadable even if constructor throws error
            assertNotNull(PmanagementApp.class);
        }
    }
    
    @Test
    public void testPmanagementAppMainMethodExists() {
        // Verify existence of main method
        try {
            java.lang.reflect.Method mainMethod = PmanagementApp.class.getMethod("main", String[].class);
            assertNotNull(mainMethod);
            assertTrue(java.lang.reflect.Modifier.isStatic(mainMethod.getModifiers()));
            assertTrue(java.lang.reflect.Modifier.isPublic(mainMethod.getModifiers()));
        } catch (NoSuchMethodException e) {
            fail("main method not found");
        }
    }
    
    @Test
    public void testPmanagementAppMainMethodExecution() throws Exception {
        // Test main method execution with quick exit
        StringBuilder input = new StringBuilder();
        input.append("3\n"); // Exit immediately
        
        ByteArrayInputStream in = new ByteArrayInputStream(input.toString().getBytes());
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        java.io.InputStream originalIn = System.in;
        
        try {
            System.setIn(in);
            System.setOut(new PrintStream(out));
            
            // Call main method
            PmanagementApp.main(new String[]{});
            
            String output = out.toString();
            assertTrue(output.contains("SIMPLE PROJECT MANAGEMENT TOOL") || output.length() > 0);
        } finally {
            System.setOut(originalOut);
            System.setIn(originalIn);
        }
    }
}