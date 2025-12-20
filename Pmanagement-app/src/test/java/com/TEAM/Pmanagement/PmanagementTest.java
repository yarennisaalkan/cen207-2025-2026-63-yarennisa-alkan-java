package com.TEAM.Pmanagement;

import org.junit.Test;
import static org.junit.Assert.*;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

/**
 * Pmanagement ana sinifi icin testler.
 */
public class PmanagementTest {

    @Test
    public void testPmanagementClassExists() {
        // Pmanagement sinifinin varligini kontrol ediyoruz
        Pmanagement project = new Pmanagement();
        assertNotNull("Pmanagement nesnesi olusturulamadi!", project);
    }
    
    @Test
    public void testPmanagementWithCustomStreams() {
        // Basarili giris ve cikis senaryosu
        StringBuilder input = new StringBuilder();
        input.append("1\n");           // Giris yap sec
        input.append("admin\n1234\n"); // Giris bilgileri
        input.append("9\n");           // Ana menudan cikis
        input.append("3\n");           // Tamamen cikis
        
        ByteArrayInputStream in = new ByteArrayInputStream(input.toString().getBytes());
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(out);
        
        Pmanagement pm = new Pmanagement(in, printStream);
        pm.run();
        
        String output = out.toString();
        assertTrue(output.contains("SIMPLE PROJECT MANAGEMENT TOOL"));
    }
    
    @Test
    public void testPmanagementFailedLogin() {
        // Basarisiz giris ve kayit menusu senaryosu
        StringBuilder input = new StringBuilder();
        input.append("1\n");                 // Giris yap sec
        input.append("wronguser\nwrong\n");  // Yanlis bilgiler
        input.append("3\n");                 // Cikis
        
        ByteArrayInputStream in = new ByteArrayInputStream(input.toString().getBytes());
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(out);
        
        Pmanagement pm = new Pmanagement(in, printStream);
        pm.run();
        
        String output = out.toString();
        assertTrue(output.contains("HATA") || output.contains("yanlis"));
    }
    
    @Test
    public void testPmanagementMenuOptions() {
        // Tum menu seceneklerini test et
        StringBuilder input = new StringBuilder();
        input.append("1\n");           // Giris sec
        input.append("admin\n1234\n"); // Giris
        input.append("1\n");           // Listele
        input.append("9\n");           // Cikis
        input.append("3\n");           // Tamamen cikis
        
        ByteArrayInputStream in = new ByteArrayInputStream(input.toString().getBytes());
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(out);
        
        Pmanagement pm = new Pmanagement(in, printStream);
        pm.run();
        
        String output = out.toString();
        assertTrue(output.contains("ANA MENU"));
    }
    
    @Test
    public void testRegistration() {
        // Kayit senaryosu
        StringBuilder input = new StringBuilder();
        input.append("2\n");                  // Kayit ol sec
        input.append("testkullanici\n");      // Kullanici adi
        input.append("test123\n");            // Sifre
        input.append("test123\n");            // Sifre tekrar
        input.append("2\n");                  // Member rol
        input.append("3\n");                  // Cikis
        
        ByteArrayInputStream in = new ByteArrayInputStream(input.toString().getBytes());
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(out);
        
        Pmanagement pm = new Pmanagement(in, printStream);
        pm.run();
        
        String output = out.toString();
        assertTrue(output.contains("KAYIT") || output.contains("Kayit"));
    }
}
