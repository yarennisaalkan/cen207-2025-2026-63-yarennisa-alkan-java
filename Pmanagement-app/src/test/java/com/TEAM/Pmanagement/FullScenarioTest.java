package com.TEAM.Pmanagement;

import org.junit.Test;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class FullScenarioTest {

    @Test
    public void testAllMenuOptions() {
        // SENARYO:
        // 1. Yanlis Giris -> Dogru Giris (admin/1234)
        // 2. Proje Olustur (Secim 2) -> P1 -> D1
        // 3. Gorev Ekle (Secim 3) -> ID 1 -> T1
        // 4. Hatali Gorev Ekleme (Secim 3 -> Harf girisi)
        // 5. Bagimlilik Ekle (Secim 4) -> 1 -> 1 -> 1 (Kendine bagla)
        // 6. Hatali Bagimlilik (Secim 4 -> Harf)
        // 7. Analiz Et (Secim 5) -> 1
        // 8. Hatali Analiz (Secim 5 -> Harf)
        // 9. Listele (Secim 1)
        // 10. Gecersiz Secim (99)
        // 11. Cikis (Secim 6)
        
        StringBuilder input = new StringBuilder();
        // Login
        input.append("admin\nwrong\n");
        input.append("admin\n1234\n");
        
        // Menu Steps
        input.append("2\nP1\nD1\n"); // Olustur
        input.append("3\n1\nT1\n"); // Gorev Ekle
        input.append("3\nNotNumber\n"); // Gorev Hata
        input.append("4\n1\n1\n1\n"); // Bagimlilik
        input.append("4\nNotNum\n"); // Bagimlilik Hata
        input.append("5\n1\n"); // Analiz
        input.append("5\nNotNum\n"); // Analiz Hata
        input.append("1\n"); // Listele
        input.append("99\n"); // Yanlis Menu
        input.append("6\n"); // Cikis
        
        ByteArrayInputStream in = new ByteArrayInputStream(input.toString().getBytes());
        // Ciktilari gormek istemiyorsak bos bir stream verebiliriz ama hata cikmasin diye System.out verelim
        Pmanagement app = new Pmanagement(in, System.out);
        
        // Dosya adini test yapalim ki gercek veriyi bozmasin (ProjectManager'a ulasamiyoruz ama sorun degil)
        // Eger ProjectManager static degilse her run'da yeni dosya okur.
        // Bu test ana akişi kapsar.
        app.run();
    }
}