package com.TEAM.Pmanagement;

import java.io.*;
import java.util.LinkedList;
import java.util.List;

/**
 * Proje Yonetici Sinifi
 * Proje, gorev ve kullanici verilerini yonetir.
 * Dosya islemleri ile kalici depolama saglar.
 */
public class ProjectManager {

    private String DATA_FILE = "pmanagement_data.dat";
    private LinkedList<Project> projects;
    private LinkedList<User> users;
    private boolean silentMode = false;

    public ProjectManager() {
        projects = new LinkedList<>();
        users = new LinkedList<>();
        
        loadData();
        
        // Varsayilan admin kullanicisi yoksa ekle
        if (users.isEmpty()) {
            users.add(new User("admin", "1234", "Manager"));
            saveData();
        }
    }

    // --- TEST ICIN OZEL METOTLAR ---
    public void setTestFile(String fileName) {
        this.DATA_FILE = fileName;
        this.users = new LinkedList<>();
        this.projects = new LinkedList<>();
    }
    
    public void setSilentMode(boolean silent) {
        this.silentMode = silent;
    }

    // --- DOSYA ISLEMLERI ---

    public void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(users);
            oos.writeObject(projects);
            if (!silentMode) {
                System.out.println("[Sistem] Veriler kaydedildi.");
            }
        } catch (IOException e) {
            if (!silentMode) {
                System.out.println("[Hata] Kayit hatasi: " + e.getMessage());
            }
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
                // Dosya bozuksa veya uyumsuzsa sifirla
                users = new LinkedList<>();
                projects = new LinkedList<>();
            }
        }
    }
    
    /**
     * Tum verileri sifirlar (yeni baslangic icin)
     */
    public void resetAllData() {
        users = new LinkedList<>();
        projects = new LinkedList<>();
        users.add(new User("admin", "1234", "Manager"));
        saveData();
    }

    // --- PROJE YONETIM METOTLARI ---

    public void createProject(String name, String desc) {
        // Benzersiz ID olustur
        int newId = 1;
        for (Project p : projects) {
            if (p.getId() >= newId) {
                newId = p.getId() + 1;
            }
        }
        
        Project p = new Project(newId, name, desc);
        projects.add(p);
        saveData();
    }

    public void addTaskToProject(int projectId, String taskName) {
        Project p = getProjectById(projectId);
        if (p != null) {
            // Benzersiz Task ID
            int newTaskId = 1;
            for (Task t : p.getTasks()) {
                if (t.getId() >= newTaskId) {
                    newTaskId = t.getId() + 1;
                }
            }
            
            Task t = new Task(newTaskId, taskName);
            p.addTask(t);
            saveData();
        }
    }

    public void addDependency(int projectId, int taskId, int dependencyId) {
        Project p = getProjectById(projectId);
        if (p != null) {
            Task targetTask = null;
            
            for (Task t : p.getTasks()) {
                if (t.getId() == taskId) {
                    targetTask = t;
                    break;
                }
            }
            
            if (targetTask != null) {
                targetTask.addDependency(dependencyId);
                saveData();
            }
        }
    }

    public void analyzeProjectHealth(int projectId) {
        Project p = getProjectById(projectId);
        if (p == null) {
            System.out.println("[X] HATA: Proje bulunamadi!");
            return;
        }

        SccAlgorithm scc = new SccAlgorithm();
        List<List<Integer>> cycles = scc.findCycles(p.getTasks());

        if (cycles.isEmpty()) {
            System.out.println("+===============================================+");
            System.out.println("|  [OK] PROJE SAGLIKLI                          |");
            System.out.println("|  Gorevler arasinda dongu (deadlock) yok.      |");
            System.out.println("|  Tum gorevler sirasyla tamamlanabilir.        |");
            System.out.println("+===============================================+");
        } else {
            System.out.println("+===============================================+");
            System.out.println("|  [!] UYARI: DEADLOCK TESPIT EDILDI!           |");
            System.out.println("+-----------------------------------------------+");
            for (List<Integer> cycle : cycles) {
                System.out.println("|  Kilitlenen Gorevler: " + cycle.toString());
            }
            System.out.println("+-----------------------------------------------+");
            System.out.println("|  Cozum: Dongudeki bagimliliklardan birini     |");
            System.out.println("|         kaldirarak sorunu giderebilirsiniz.   |");
            System.out.println("+===============================================+");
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

    // --- KULLANICI YONETIMI ---
    
    public void addUser(User user) {
        users.add(user);
        saveData();
    }
    
    public User getUserByUsername(String username) {
        for (User u : users) {
            if (u.getUsername().equals(username)) {
                return u;
            }
        }
        return null;
    }

    // --- GETTER METOTLARI ---
    
    public LinkedList<User> getUsers() { 
        return users; 
    }
    
    public LinkedList<Project> getProjects() { 
        return projects; 
    }
    
    public int getProjectCount() {
        return projects.size();
    }
    
    public int getUserCount() {
        return users.size();
    }
}
