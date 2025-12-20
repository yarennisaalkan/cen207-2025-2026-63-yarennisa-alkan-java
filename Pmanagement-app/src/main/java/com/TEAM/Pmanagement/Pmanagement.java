package com.TEAM.Pmanagement;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;

/**
 * Simple Project Management Tool - Ana Uygulama Sinifi
 * Proje yonetimi, gorev takibi ve analiz ozellikleri sunar.
 */
public class Pmanagement {

    private ProjectManager manager;
    private LoginSystem loginSystem;
    private Scanner scanner;
    private PrintStream out;

    // Normal kullanim icin
    public Pmanagement() {
        this(System.in, System.out);
    }

    // Test icin ozel giris/cikis kapisi
    public Pmanagement(InputStream inputStream, PrintStream printStream) {
        this.scanner = new Scanner(inputStream);
        this.out = printStream;
    }

    public void run() {
        manager = new ProjectManager();
        loginSystem = new LoginSystem(manager.getUsers());

        showWelcomeScreen();
        
        boolean running = true;
        while (running && scanner.hasNextLine()) {
            showAuthMenu();
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    if (handleLogin()) {
                        showMainMenu();
                    }
                    break;
                case "2":
                    handleRegister();
                    break;
                case "3":
                    out.println("\n Gule gule! Tekrar gorusmek uzere...\n");
                    running = false;
                    break;
                default:
                    out.println("[!] Gecersiz secim. Lutfen 1-3 arasinda secin.");
            }
        }
    }

    private void showWelcomeScreen() {
        out.println();
        out.println("+==============================================================+");
        out.println("|                                                              |");
        out.println("|      *** SIMPLE PROJECT MANAGEMENT TOOL ***                  |");
        out.println("|                                                              |");
        out.println("|   Proje Yonetimi | Gorev Takibi | Bagimlilik Analizi         |");
        out.println("|                                                              |");
        out.println("+==============================================================+");
        out.println();
    }

    private void showAuthMenu() {
        out.println("+------------------------------------+");
        out.println("|         GIRIS MENUSU               |");
        out.println("+------------------------------------+");
        out.println("|  1. Giris Yap                      |");
        out.println("|  2. Kayit Ol                       |");
        out.println("|  3. Cikis                          |");
        out.println("+------------------------------------+");
        out.print("Seciminiz: ");
    }

    private boolean handleLogin() {
        out.println("\n--- GIRIS YAP ---");
        out.print("Kullanici Adi: ");
        String username = scanner.nextLine().trim();
        out.print("Sifre: ");
        String password = scanner.nextLine();

        if (loginSystem.checkLogin(username, password)) {
            User user = loginSystem.getCurrentUser();
            out.println();
            out.println("+===============================================+");
            out.println("|  [OK] GIRIS BASARILI!                         |");
            out.println("|  Hos geldiniz, " + padRight(user.getUsername(), 20) + "     |");
            out.println("|  Rol: " + padRight(user.getRole(), 20) + "            |");
            out.println("+===============================================+");
            return true;
        } else {
            out.println("\n[X] HATA: Kullanici adi veya sifre yanlis!");
            out.println("    Kayitli degilseniz '2' ile kayit olabilirsiniz.\n");
            return false;
        }
    }

    private void handleRegister() {
        out.println("\n--- YENI KULLANICI KAYDI ---");
        out.print("Kullanici Adi (min 3 karakter): ");
        String username = scanner.nextLine().trim();
        
        if (username.length() < 3) {
            out.println("[X] HATA: Kullanici adi en az 3 karakter olmalidir!\n");
            return;
        }
        
        if (loginSystem.isUsernameTaken(username)) {
            out.println("[X] HATA: Bu kullanici adi zaten alinmis!\n");
            return;
        }
        
        out.print("Sifre (min 3 karakter): ");
        String password = scanner.nextLine();
        
        if (password.length() < 3) {
            out.println("[X] HATA: Sifre en az 3 karakter olmalidir!\n");
            return;
        }
        
        out.print("Sifre Tekrar: ");
        String passwordConfirm = scanner.nextLine();
        
        if (!password.equals(passwordConfirm)) {
            out.println("[X] HATA: Sifreler eslesmiyor!\n");
            return;
        }
        
        out.println("Rol Secin:");
        out.println("  1. Manager (Yonetici)");
        out.println("  2. Member (Uye)");
        out.print("Seciminiz (1-2): ");
        String roleChoice = scanner.nextLine().trim();
        String role = roleChoice.equals("1") ? "Manager" : "Member";
        
        if (loginSystem.register(username, password, role)) {
            manager.saveData();
            out.println();
            out.println("+===============================================+");
            out.println("|  [OK] KAYIT BASARILI!                         |");
            out.println("|  Hos geldiniz, " + padRight(username, 20) + "     |");
            out.println("|  Simdi giris yapabilirsiniz.                  |");
            out.println("+===============================================+");
            out.println();
        } else {
            out.println("[X] HATA: Kayit basarisiz! Lutfen tekrar deneyin.\n");
        }
    }

    private void showMainMenu() {
        boolean running = true;
        while (running && scanner.hasNextLine()) {
            User currentUser = loginSystem.getCurrentUser();
            out.println();
            out.println("+-------------------------------------------------+");
            out.println("|              ANA MENU                           |");
            out.println("|  Kullanici: " + padRight(currentUser.getUsername() + " (" + currentUser.getRole() + ")", 28) + "   |");
            out.println("+-------------------------------------------------+");
            out.println("|  1. Projeleri Listele                           |");
            out.println("|  2. Yeni Proje Olustur                          |");
            out.println("|  3. Projeye Gorev Ekle                          |");
            out.println("|  4. Gorev Bagimliligi Ekle                      |");
            out.println("|  5. Proje Gorevlerini Gor                       |");
            out.println("|  6. SCC Analizi (Deadlock Tespit)               |");
            out.println("|  7. Proje Ara (KMP)                             |");
            out.println("|  8. Veri Sikistir (Huffman)                     |");
            out.println("|  9. Cikis Yap                                   |");
            out.println("+-------------------------------------------------+");
            out.print("Seciminiz: ");
            
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    listProjects();
                    break;
                case "2":
                    createProject();
                    break;
                case "3":
                    addTaskToProject();
                    break;
                case "4":
                    addDependency();
                    break;
                case "5":
                    showProjectTasks();
                    break;
                case "6":
                    analyzeProject();
                    break;
                case "7":
                    searchProjects();
                    break;
                case "8":
                    compressData();
                    break;
                case "9":
                    manager.saveData();
                    loginSystem.logout();
                    out.println("\n[OK] Cikis yapildi. Ana menuye donuluyor...\n");
                    running = false;
                    break;
                default:
                    out.println("[!] Gecersiz secim. Lutfen 1-9 arasinda secin.");
            }
        }
    }

    private void listProjects() {
        out.println("\n+============================================================+");
        out.println("|                     PROJELER                               |");
        out.println("+============================================================+");
        
        if (manager.getProjects().isEmpty()) {
            out.println("|  Henuz hic proje bulunmuyor.                               |");
            out.println("|  '2' ile yeni proje olusturabilirsiniz.                    |");
        } else {
            for (Project p : manager.getProjects()) {
                String line = String.format("|  [%d] %-20s | Gorev: %-3d | %s",
                        p.getId(), 
                        truncate(p.getProjectName(), 20),
                        p.getTasks().size(),
                        truncate(p.getDescription(), 15));
                out.println(padRight(line, 61) + "|");
            }
        }
        out.println("+============================================================+");
    }

    private void createProject() {
        out.println("\n--- YENI PROJE OLUSTUR ---");
        out.print("Proje Adi: ");
        String name = scanner.nextLine().trim();
        
        if (name.isEmpty()) {
            out.println("[X] HATA: Proje adi bos olamaz!");
            return;
        }
        
        out.print("Proje Aciklamasi: ");
        String desc = scanner.nextLine().trim();
        
        manager.createProject(name, desc.isEmpty() ? "Aciklama yok" : desc);
        out.println("[OK] Proje basariyla olusturuldu: " + name);
    }

    private void addTaskToProject() {
        if (manager.getProjects().isEmpty()) {
            out.println("[!] Once bir proje olusturmalisiniz.");
            return;
        }
        
        listProjects();
        out.println("\n--- PROJEYE GOREV EKLE ---");
        out.print("Proje ID: ");
        
        try {
            int projectId = Integer.parseInt(scanner.nextLine().trim());
            Project p = manager.getProjectById(projectId);
            
            if (p == null) {
                out.println("[X] HATA: Proje bulunamadi!");
                return;
            }
            
            out.print("Gorev Adi: ");
            String taskName = scanner.nextLine().trim();
            
            if (taskName.isEmpty()) {
                out.println("[X] HATA: Gorev adi bos olamaz!");
                return;
            }
            
            manager.addTaskToProject(projectId, taskName);
            out.println("[OK] Gorev basariyla eklendi: " + taskName);
            
        } catch (NumberFormatException e) {
            out.println("[X] HATA: Gecerli bir proje ID girin!");
        }
    }

    private void addDependency() {
        if (manager.getProjects().isEmpty()) {
            out.println("[!] Once bir proje olusturmalisiniz.");
            return;
        }
        
        listProjects();
        out.println("\n--- GOREV BAGIMLILIGI EKLE ---");
        out.print("Proje ID: ");
        
        try {
            int projectId = Integer.parseInt(scanner.nextLine().trim());
            Project p = manager.getProjectById(projectId);
            
            if (p == null) {
                out.println("[X] HATA: Proje bulunamadi!");
                return;
            }
            
            if (p.getTasks().isEmpty()) {
                out.println("[!] Bu projede henuz gorev yok.");
                return;
            }
            
            // Gorevleri goster
            out.println("\nProjedeki Gorevler:");
            for (Task t : p.getTasks()) {
                out.println("  [" + t.getId() + "] " + t.getName());
            }
            
            out.print("\nHedef Gorev ID (Bagimli olan): ");
            int targetId = Integer.parseInt(scanner.nextLine().trim());
            
            out.print("Kaynak Gorev ID (Bagimlilik): ");
            int sourceId = Integer.parseInt(scanner.nextLine().trim());
            
            manager.addDependency(projectId, targetId, sourceId);
            out.println("[OK] Bagimlilik eklendi: Gorev " + targetId + " -> Gorev " + sourceId);
            
        } catch (NumberFormatException e) {
            out.println("[X] HATA: Gecerli bir ID girin!");
        }
    }

    private void showProjectTasks() {
        if (manager.getProjects().isEmpty()) {
            out.println("[!] Henuz proje bulunmuyor.");
            return;
        }
        
        listProjects();
        out.print("\nProje ID: ");
        
        try {
            int projectId = Integer.parseInt(scanner.nextLine().trim());
            Project p = manager.getProjectById(projectId);
            
            if (p == null) {
                out.println("[✗] HATA: Proje bulunamadi!");
                return;
            }
            
            out.println("\n+============================================================+");
            out.println("|  PROJE: " + padRight(p.getProjectName(), 50) + "|");
            out.println("+============================================================+");
            
            if (p.getTasks().isEmpty()) {
                out.println("|  Bu projede henuz gorev bulunmuyor.                        |");
            } else {
                for (Task t : p.getTasks()) {
                    String deps = t.getDependencies().isEmpty() ? "-" : t.getDependencies().toString();
                    String line = String.format("|  [%d] %-20s | Durum: %-10s | Bag: %s",
                            t.getId(), 
                            truncate(t.getName(), 20),
                            t.getStatus(),
                            truncate(deps, 10));
                    out.println(padRight(line, 61) + "|");
                }
            }
            out.println("+============================================================+");
            
        } catch (NumberFormatException e) {
            out.println("[X] HATA: Gecerli bir proje ID girin!");
        }
    }

    private void analyzeProject() {
        if (manager.getProjects().isEmpty()) {
            out.println("[!] Henuz proje bulunmuyor.");
            return;
        }
        
        listProjects();
        out.print("\nAnaliz edilecek Proje ID: ");
        
        try {
            int projectId = Integer.parseInt(scanner.nextLine().trim());
            out.println("\n--- SCC ANALIZI (Strongly Connected Components) ---");
            out.println("Bu analiz, gorevler arasinda dongusel bagimliliklari (deadlock) tespit eder.\n");
            manager.analyzeProjectHealth(projectId);
        } catch (NumberFormatException e) {
            out.println("[X] HATA: Gecerli bir proje ID girin!");
        }
    }

    private void searchProjects() {
        out.println("\n--- PROJE ARA (KMP Algoritmasi) ---");
        out.print("Aranacak kelime: ");
        String searchTerm = scanner.nextLine().trim();
        
        if (searchTerm.isEmpty()) {
            out.println("[X] HATA: Arama terimi bos olamaz!");
            return;
        }
        
        KmpAlgorithm kmp = new KmpAlgorithm();
        DoublyLinkedList<Project> projectList = new DoublyLinkedList<>();
        for (Project p : manager.getProjects()) {
            projectList.add(p);
        }
        
        java.util.List<Project> results = kmp.searchProjects(projectList, searchTerm);
        
        out.println("\n+============================================================+");
        out.println("|                  ARAMA SONUCLARI                           |");
        out.println("+============================================================+");
        
        if (results.isEmpty()) {
            out.println("|  '" + searchTerm + "' icin sonuc bulunamadi.                       |");
        } else {
            out.println("|  '" + searchTerm + "' icin " + results.size() + " sonuc bulundu:                         |");
            out.println("+------------------------------------------------------------+");
            for (Project p : results) {
                String line = String.format("|  [%d] %s - %s", p.getId(), p.getProjectName(), p.getDescription());
                out.println(padRight(line, 61) + "|");
            }
        }
        out.println("+============================================================+");
    }

    private void compressData() {
        out.println("\n--- HUFFMAN SIKISTIRMA ---");
        out.print("Sikistirilacak metin girin: ");
        String text = scanner.nextLine();
        
        if (text.isEmpty()) {
            out.println("[X] HATA: Metin bos olamaz!");
            return;
        }
        
        HuffmanCoding huffman = new HuffmanCoding();
        String compressed = huffman.compress(text);
        String decompressed = huffman.decompress(compressed);
        double ratio = huffman.getCompressionRatio(text, compressed);
        
        out.println("\n+============================================================+");
        out.println("|              HUFFMAN SIKISTIRMA SONUCU                     |");
        out.println("+============================================================+");
        out.println("|  Orijinal:    " + padRight(truncate(text, 40), 44) + "|");
        out.println("|  Sikistirilmis: " + padRight(truncate(compressed, 40), 42) + "|");
        out.println("|  Acilmis:     " + padRight(truncate(decompressed, 40), 44) + "|");
        out.println("+------------------------------------------------------------+");
        out.println("|  Orijinal Boyut:     " + padRight(text.length() * 8 + " bit", 37) + "|");
        out.println("|  Sikistirilmis:      " + padRight(compressed.length() + " bit", 37) + "|");
        out.println("|  Sikistirma Orani:   " + padRight(String.format("%.2f%%", ratio), 37) + "|");
        out.println("|  Dogrulama:          " + padRight(text.equals(decompressed) ? "BASARILI [OK]" : "HATALI [X]", 37) + "|");
        out.println("+============================================================+");
    }

    // Yardimci metodlar
    private String padRight(String s, int n) {
        if (s == null) s = "";
        return String.format("%-" + n + "s", s);
    }
    
    private String truncate(String s, int maxLen) {
        if (s == null) return "";
        return s.length() <= maxLen ? s : s.substring(0, maxLen - 3) + "...";
    }
}
