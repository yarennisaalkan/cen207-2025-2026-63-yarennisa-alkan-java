package com.TEAM.Pmanagement;

import java.io.*;
import java.util.LinkedList; // Project listesi icin java'nin listesini tutuyoruz
import com.TEAM.Pmanagement.DoublyLinkedList; // Task icin bizimkini kullaniyoruz

public class ProjectManager {

    private LinkedList<Project> projects;
    private LinkedList<User> users;
    private final String DATA_FILE = "pmanagement_data.dat";

    public ProjectManager() {
        loadData();
        if (users.isEmpty()) {
            users.add(new User("admin", "1234", "Manager"));
            users.add(new User("ali", "123", "Member"));
            users.add(new User("veli", "123", "Member"));
            saveData();
        }
    }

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
                System.out.println("[Sistem] Veriler yuklendi.");
            } catch (Exception e) {
                System.out.println("[Uyari] Eski veri yapisi uyumsuz, sifirlaniyor...");
                users = new LinkedList<>();
                projects = new LinkedList<>();
            }
        } else {
            users = new LinkedList<>();
            projects = new LinkedList<>();
        }
    }

    public void createProject(String name, String desc) {
        int newId = projects.size() + 1;
        Project p = new Project(newId, name, desc);
        projects.add(p);
        saveData();
        System.out.println("Proje olusturuldu: " + name);
    }
    
    // GOREV EKLEME (ARTIK BAGIMLILIK SISTEMI VAR)
    public void addTaskToProject(int projectId, String taskName) {
        Project p = getProjectById(projectId);
        if (p != null) {
            // Task ID otomatik artan yapalim (Basitce)
            int newTaskId = p.getTasks().size() + 1; 
            Task t = new Task(newTaskId, taskName);
            p.addTask(t);
            saveData();
            System.out.println("Gorev eklendi: " + taskName);
        } else {
            System.out.println("Proje bulunamadi!");
        }
    }

    public void listProjects() {
        if (projects.isEmpty()) {
            System.out.println("Hic proje yok.");
            return;
        }
        System.out.println("\n--- PROJE LISTESI ---");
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
    
    
 // --- SCC ANALIZ METODU ---

    public void analyzeProjectHealth(int projectId) {
        Project p = getProjectById(projectId);
        if (p == null) {
            System.out.println("HATA: Proje bulunamadi!");
            return;
        }

        System.out.println("\n--- PROJE SAGLIK ANALIZI (SCC ALGORITMASI) ---");
        System.out.println("Analiz edilen proje: " + p.getProjectName());

        SccAlgorithm scc = new SccAlgorithm();
        
        // Bizim ozel DoublyLinkedList'imizi algoritmaya gonderiyoruz
        java.util.List<java.util.List<Integer>> cycles = scc.findCycles(p.getTasks());

        if (cycles.isEmpty()) {
            System.out.println("[OK] Projede mantik hatasi (dongu) yok. Gorevler yapilabilir.");
        } else {
            System.out.println("[UYARI] PROJEDE DONGUSEL BAGIMLILIK (DEADLOCK) TESPIT EDILDI!");
            System.out.println("Asagidaki gorev gruplari birbirini kilitliyor:");
            
            int count = 1;
            for (java.util.List<Integer> cycle : cycles) {
                System.out.print(count + ". Kilitlenme Grubu (Task ID'leri): " + cycle.toString());
                System.out.println(" -> Bu gorevler asla bitmez!");
                count++;
            }
        }
    }
    
    // Gorevler arasi bagimlilik eklemek icin yeni metot
    public void addDependency(int projectId, int taskId, int dependencyId) {
        Project p = getProjectById(projectId);
        if (p != null) {
            // Tasklari bulmamiz lazim. DoublyLinkedList uzerinde donuyoruz.
            Task targetTask = null;
            Task depTask = null;
            
            for(Task t : p.getTasks()) {
                if(t.getId() == taskId) targetTask = t;
                if(t.getId() == dependencyId) depTask = t;
            }
            
            if (targetTask != null && depTask != null) {
                targetTask.addDependency(dependencyId);
                saveData(); // Kaydet
                System.out.println("Bagimlilik eklendi: Task " + taskId + " artik Task " + dependencyId + "'ye bagli.");
            } else {
                System.out.println("Hata: Gorevler bulunamadi.");
            }
        }
    }
}