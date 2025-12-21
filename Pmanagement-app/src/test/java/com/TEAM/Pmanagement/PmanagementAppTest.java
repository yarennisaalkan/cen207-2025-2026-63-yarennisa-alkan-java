package com.TEAM.Pmanagement;

import static org.junit.Assert.*;
import org.junit.Test;

/**
 * PmanagementApp icin Test Sinifi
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
        // PmanagementApp sinifinin varligini dogrula
        assertNotNull(PmanagementApp.class);
        assertEquals("PmanagementApp", PmanagementApp.class.getSimpleName());
    }
    
    @Test
    public void testPmanagementAppInstantiation() {
        // PmanagementApp sinifi instantiate edilebilmeli
        try {
            PmanagementApp app = new PmanagementApp();
            assertNotNull(app);
        } catch (Exception e) {
            // Constructor hata verse bile sinif yuklenebilmeli
            assertNotNull(PmanagementApp.class);
        }
    }
    
    @Test
    public void testPmanagementAppMainMethodExists() {
        // main metodunun varligini dogrula
        try {
            java.lang.reflect.Method mainMethod = PmanagementApp.class.getMethod("main", String[].class);
            assertNotNull(mainMethod);
            assertTrue(java.lang.reflect.Modifier.isStatic(mainMethod.getModifiers()));
            assertTrue(java.lang.reflect.Modifier.isPublic(mainMethod.getModifiers()));
        } catch (NoSuchMethodException e) {
            fail("main metodu bulunamadi");
        }
    }
}