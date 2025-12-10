package com.TEAM.Pmanagement;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Task implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private String status;     // "Beklemede", "Yapiliyor", "Tamamlandi"
    private User assignedUser; // Gorev kime ait?
    
    // --- SCC (DONGU BULMA) ALGORITMASI ICIN GEREKLI ---
    // Bu gorevin baslamasi icin hangi gorevlerin bitmesi gerekiyor?
    // Burada gorevlerin ID numaralarini tutuyoruz.
    private List<Integer> dependencies; 

    public Task(int id, String name) {
        this.id = id;
        this.name = name;
        this.status = "Beklemede"; // Varsayilan durum
        this.assignedUser = null;  // Baslangicta kimseye atanmamis
        this.dependencies = new ArrayList<>(); // Bagimlilik listesini baslat
    }

    // --- YONETIM METOTLARI ---

    // Baska bir gorevi buna bagimlilik olarak ekle
    public void addDependency(int taskId) {
        // Ayni gorevi iki kere eklememek icin kontrol
        if (!dependencies.contains(taskId)) {
            dependencies.add(taskId);
        }
    }

    // Gorevi bir kullaniciya ata
    public void assignTo(User user) {
        this.assignedUser = user;
    }

    // Durumu guncelle
    public void setStatus(String status) {
        this.status = status;
    }

    // --- GETTER METOTLARI (VERI OKUMA) ---

    public String getName() { return name; }
    public String getStatus() { return status; }
    public User getAssignedUser() { return assignedUser; }
    public int getId() { return id; }
    public List<Integer> getDependencies() { return dependencies; }

    // --- YAZDIRMA METODU ---
    
    @Override
    public String toString() {
        String userStr = (assignedUser != null) ? assignedUser.getUsername() : "Atanmadi";
        // Bagimliliklari da yazdiralim ki gorelim
        return String.format("[ID: %d] %-15s | Durum: %-10s | Kime: %-10s | Bagli Oldugu ID'ler: %s",
                id, name, status, userStr, dependencies.toString());
    }
}