package com.TEAM.Pmanagement;

import org.junit.Test;
import static org.junit.Assert.*;

public class PmanagementTest {

    @Test
    public void testPmanagementClassExists() {
        // Pmanagement sinifinin varligini kontrol ediyoruz
        Pmanagement project = new Pmanagement();
        assertNotNull("Pmanagement nesnesi olusturulamadi!", project);
    }
}