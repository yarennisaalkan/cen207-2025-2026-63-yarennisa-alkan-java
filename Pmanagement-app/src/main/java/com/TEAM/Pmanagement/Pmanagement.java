package com.TEAM.Pmanagement;

import java.util.Scanner;

public class Pmanagement {

    // Artik "static" degiller, nesneye ozguler
    private ProjectManager manager;
    private LoginSystem loginSystem;
    private Scanner scanner;

    // Hata veren kisim burasiydi. Artik "main" degil "run" metodu var.
    public void run() {
        // 1. Veri Yoneticisini Baslat (Dosyadan verileri yukler)
        manager = new ProjectManager();
        
        // 2. Giris Sistemini Baslat (Manager'daki kullanicilari kullanir)
        loginSystem = new LoginSystem(manager.getUsers());
        
        scanner = new Scanner(System.in);

        System.out.println("=========================================");
        System.out.println("   SIMPLE PROJECT MANAGEMENT TOOL V1.0   ");
        System.out.println("=========================================");

        // --- GIRIS EKRANI ---
        while (true) {
            System.out.print("\nKullanici Adi (Varsayilan: admin): ");
            String user = scanner.nextLine();
            System.out.print("Sifre (Varsayilan: 1234): ");
            String pass = scanner.nextLine();

            if (loginSystem.checkLogin(user, pass)) {
                System.out.println("\n[BASARILI] Hos geldiniz, " + loginSystem.getCurrentUser().getUsername());
                break; // Giris basarili, donguden cik
            } else {
                System.out.println("[HATA] Yanlis kullanici adi veya sifre! Tekrar deneyin.");
            }
        }

        // --- ANA MENU ---
        showMainMenu();
    }

    private void showMainMenu() {
        while (true) {
            System.out.println("\n--------------------------------");
            System.out.println("          ANA MENU");
            System.out.println("--------------------------------");
            System.out.println("1. Projeleri Listele");
            System.out.println("2. Yeni Proje Olustur");
            System.out.println("3. Projeye Gorev Ekle");
            System.out.println("4. Gorevler Arasi Bagimlilik Ekle (SCC Icin)");
            System.out.println("5. Proje Saglik Analizi Yap (SCC / Deadlock Kontrol)");
            System.out.println("6. Cikis ve Kaydet");
            System.out.print("Seciminiz: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    manager.listProjects();
                    break;
                case "2":
                    System.out.print("Proje Adi: ");
                    String pName = scanner.nextLine();
                    System.out.print("Aciklama: ");
                    String pDesc = scanner.nextLine();
                    manager.createProject(pName, pDesc);
                    break;
                case "3":
                    manager.listProjects();
                    System.out.print("Hangi Proje ID'sine gorev eklenecek?: ");
                    try {
                        int pId = Integer.parseInt(scanner.nextLine());
                        System.out.print("Gorev Adi: ");
                        String tName = scanner.nextLine();
                        manager.addTaskToProject(pId, tName);
                    } catch (NumberFormatException e) {
                        System.out.println("[Hata] Lutfen sayi giriniz.");
                    }
                    break;
                case "4":
                    System.out.println("\n--- BAGIMLILIK EKLEME ---");
                    System.out.print("Proje ID: ");
                    try {
                        int pId = Integer.parseInt(scanner.nextLine());
                        Project p = manager.getProjectById(pId);
                        if(p != null) {
                            System.out.println(p);
                            for(Task t : p.getTasks()) System.out.println(t);
                            
                            System.out.print("Hangi Gorev BEKLEYECEK? (Task ID): ");
                            int targetId = Integer.parseInt(scanner.nextLine());
                            
                            System.out.print("Hangi Gorevin BITMESI LAZIM? (Dependency ID): ");
                            int sourceId = Integer.parseInt(scanner.nextLine());
                            
                            manager.addDependency(pId, targetId, sourceId);
                        } else {
                            System.out.println("Proje bulunamadi.");
                        }
                    } catch (Exception e) {
                        System.out.println("[Hata] Gecersiz giris.");
                    }
                    break;
                case "5":
                    System.out.print("Analiz edilecek Proje ID: ");
                    try {
                        int pId = Integer.parseInt(scanner.nextLine());
                        manager.analyzeProjectHealth(pId);
                    } catch (NumberFormatException e) {
                        System.out.println("Sayi giriniz.");
                    }
                    break;
                case "6":
                    System.out.println("Veriler kaydediliyor ve cikiliyor...");
                    manager.saveData(); 
                    System.out.println("Gule gule!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Gecersiz secim.");
            }
        }
    }
}