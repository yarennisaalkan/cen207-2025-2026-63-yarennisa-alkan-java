package com.TEAM.Pmanagement;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;

public class Pmanagement {

    private ProjectManager manager;
    private LoginSystem loginSystem;
    private Scanner scanner;
    private PrintStream printStream;

    // Normal kullanim icin
    public Pmanagement() {
        this(System.in, System.out);
    }

    // Test icin ozel giris/cikis kapisi
    public Pmanagement(InputStream inputStream, PrintStream printStream) {
        this.scanner = new Scanner(inputStream);
        this.printStream = printStream;
    }

    public void run() {
        manager = new ProjectManager();
        loginSystem = new LoginSystem(manager.getUsers());

        printStream.println("=== SIMPLE PROJECT MANAGEMENT TOOL ===");

        // --- GIRIS EKRANI ---
        boolean isLoggedIn = false;
        
        // Sonsuz dongu yerine Scanner kontrolu (Test bittiginde dongu biter)
        while (scanner.hasNextLine() && !isLoggedIn) {
            printStream.print("Kullanici Adi: ");
            String user = scanner.nextLine();
            printStream.print("Sifre: ");
            String pass = scanner.nextLine();

            if (loginSystem.checkLogin(user, pass)) {
                printStream.println("[BASARILI] Hos geldiniz.");
                isLoggedIn = true;
            } else {
                printStream.println("[HATA] Yanlis giris.");
            }
        }

        if (isLoggedIn) {
            showMainMenu();
        }
    }

    private void showMainMenu() {
        boolean running = true;
        while (running && scanner.hasNextLine()) {
            printStream.println("\n--- ANA MENU ---");
            printStream.println("1. Listele\n2. Olustur\n3. Gorev Ekle\n4. Bagimlilik\n5. SCC Analiz\n6. Cikis");
            printStream.print("Secim: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1": manager.listProjects(); break;
                case "2":
                    printStream.print("Ad: ");
                    String name = scanner.nextLine();
                    printStream.print("Desc: ");
                    String desc = scanner.nextLine();
                    manager.createProject(name, desc);
                    break;
                case "3":
                    try {
                        printStream.print("Prj ID: ");
                        int pid = Integer.parseInt(scanner.nextLine());
                        printStream.print("Gorev Ad: ");
                        String tname = scanner.nextLine();
                        manager.addTaskToProject(pid, tname);
                    } catch (Exception e) { printStream.println("Hata"); }
                    break;
                case "4":
                    try {
                        printStream.print("Prj ID: ");
                        int pId = Integer.parseInt(scanner.nextLine());
                        printStream.print("Hedef Task: ");
                        int tId = Integer.parseInt(scanner.nextLine());
                        printStream.print("Kaynak Task: ");
                        int sId = Integer.parseInt(scanner.nextLine());
                        manager.addDependency(pId, tId, sId);
                    } catch (Exception e) { printStream.println("Hata"); }
                    break;
                case "5":
                    try {
                        printStream.print("Prj ID: ");
                        int pId = Integer.parseInt(scanner.nextLine());
                        manager.analyzeProjectHealth(pId);
                    } catch (Exception e) { printStream.println("Hata"); }
                    break;
                case "6":
                    manager.saveData();
                    printStream.println("Cikis yapiliyor...");
                    running = false; // System.exit yerine donguyu kiriyoruz!
                    break;
                default: printStream.println("Gecersiz.");
            }
        }
    }
}