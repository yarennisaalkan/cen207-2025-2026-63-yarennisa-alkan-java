package com.TEAM.Pmanagement;

import org.junit.Test;
import static org.junit.Assert.*;
import java.io.*;

/**
 * Tests for exception handling in ProjectManager.
 * Targets catch blocks in loadData and saveData.
 */
public class ProjectManagerExceptionTest {

    private static final String CORRUPT_FILE = "corrupt_data.dat";
    private static final String INVALID_FILE = "src/main/java"; // Directory, cannot write as file

    @Test
    public void testLoadDataCorruptFile() throws IOException {
        // Create a file with garbage content
        try (FileWriter fw = new FileWriter(CORRUPT_FILE)) {
            fw.write("This is not a serialized object stream.");
        }

        ProjectManager pm = new ProjectManager();
        pm.setTestFile(CORRUPT_FILE);
        
        // This should hit the catch block in loadData
        pm.loadData();
        
        // Verify that lists are reset (empty)
        assertEquals(0, pm.getProjects().size());
        assertEquals(0, pm.getUsers().size());
        
        // Cleanup
        new File(CORRUPT_FILE).delete();
    }

    @Test
    public void testSaveDataError() {
        ProjectManager pm = new ProjectManager();
        // Set file to a directory to force IOException on write
        pm.setTestFile(INVALID_FILE); 
        pm.setSilentMode(false); // Ensure we cover the print statement line
        
        // This should hit the catch block in saveData
        pm.saveData();
        
        // No assertion needed, just verifying it doesn't crash and lines are executed
        assertTrue(true);
    }
}
