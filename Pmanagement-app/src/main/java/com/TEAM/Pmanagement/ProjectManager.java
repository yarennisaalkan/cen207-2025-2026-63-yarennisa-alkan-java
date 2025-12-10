package com.TEAM.Pmanagement;

import java.io.*;
import java.util.LinkedList;
import java.util.List;

public class ProjectManager {

    // Testlerde dosya adini degistirebilmek icin 'final' yapmadik
    private String DATA_FILE = "pmanagement_data.dat";

    private LinkedList<Project> projects;
    private LinkedList<User> users;

    public ProjectManager() {
        // Listeleri baslat
        projects = new LinkedList<>();
        users = new LinkedList<>();
        
        // Verileri yukle
        loadData();
        
        // Eger hic kullanici yoksa varsayilanlari ekle
        if (users.isEmpty()) {
            users.add(new User("admin", "1234", "Manager"));
            users.add(new User("ali", "123", "Member"));
            users.add(new User("veli", "123", "Member"));
            saveData();
        }
    }

    // --- TEST ICIN OZEL METOT ---
    public void setTestFile(String fileName) {
        this.DATA_FILE = fileName;
        this.users = new LinkedList<>();
        this.projects = new LinkedList<>();
    }

    // --- DOSYA ISLEMLERI ---

    public void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(users);
            oos.writeObject(projects);
            System.out.println("[Sistem] Veriler kaydedildi.");
        } catch (IOException e) {
            System.out.println("[Hata] Kayit hatasi: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void loadData() {
        File file = new File(DATA_FILE);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
                users = (LinkedList<User>) ois.readObject();
                projects = (LinkedList<Project>) ois.readObject();
            } catch (Exception e) {
                System.out.println("[Uyari] Veri dosyasi okunamadi veya bozuk. Sifirlaniyor.");
                users = new LinkedList<>();
                projects = new LinkedList<>();
            }
        }
    }

    // --- PROJE YONETIM METOTLARI ---

    public void createProject(String name, String desc) {
        int newId = projects.size() + 1;
        Project p = new Project(newId, name, desc);
        projects.add(p);
        saveData();
        System.out.println("Proje olusturuldu: " + name);
    }

    public void addTaskToProject(int projectId, String taskName) {
        Project p = getProjectById(projectId);
        if (p != null) {
            // Task ID otomatik artan
            int newTaskId = p.getTasks().size() + 1; 
            Task t = new Task(newTaskId, taskName);
            p.addTask(t);
            saveData();
            System.out.println("Gorev eklendi: " + taskName);
        } else {
            System.out.println("Proje bulunamadi!");
        }
    }

    public void addDependency(int projectId, int taskId, int dependencyId) {
        Project p = getProjectById(projectId);
        if (p != null) {
            Task targetTask = null;
            
            // Bizim ozel DoublyLinkedList uzerinde donuyoruz
            for(Task t : p.getTasks()) {
                if(t.getId() == taskId) targetTask = t;
            }
            
            if (targetTask != null) {
                targetTask.addDependency(dependencyId);
                saveData();
                System.out.println("Bagimlilik eklendi.");
            } else {
                System.out.println("Gorev bulunamadi.");
            }
        }
    }

    public void analyzeProjectHealth(int projectId) {
        Project p = getProjectById(projectId);
        if (p == null) {
            System.out.println("HATA: Proje bulunamadi!");
            return;
        }

        System.out.println("\n--- SCC ANALIZI ---");
        SccAlgorithm scc = new SccAlgorithm();
        
        // Bizim DoublyLinkedList'i gonderiyoruz
        List<List<Integer>> cycles = scc.findCycles(p.getTasks());

        if (cycles.isEmpty()) {
            System.out.println("[OK] Dongu yok. Proje saglikli.");
        } else {
            System.out.println("[UYARI] DEADLOCK TESPIT EDILDI!");
            for (List<Integer> cycle : cycles) {
                System.out.println("Kilitlenen Gorevler: " + cycle.toString());
            }
        }
    }

    public void listProjects() {
        if (projects.isEmpty()) {
            System.out.println("Hic proje yok.");
            return;
        }
        System.out.println("\n--- PROJELER ---");
        for (Project p : projects) {
            System.out.println(p.toString());
        }
    }
    
    public Project getProjectById(int id) {
        for (Project p : projects) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    public LinkedList<User> getUsers() { return users; }
    public LinkedList<Project> getProjects() { return projects; }
}