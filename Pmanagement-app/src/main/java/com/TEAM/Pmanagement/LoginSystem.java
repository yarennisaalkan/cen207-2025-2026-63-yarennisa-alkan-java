package com.TEAM.Pmanagement;

import java.util.LinkedList;

/**
 * Kullanici giris ve kayit sistemi.
 * Kullanici dogrulama, yeni kayit ve rol yonetimi islemleri.
 */
public class LoginSystem {
    
    private LinkedList<User> users;
    private User currentUser;

    public LoginSystem(LinkedList<User> users) {
        this.users = users;
    }

    /**
     * Kullanici girisi kontrol eder
     * @param username Kullanici adi
     * @param password Sifre
     * @return true eger giris basarili ise
     */
    public boolean checkLogin(String username, String password) {
        if (username == null || password == null || username.trim().isEmpty()) {
            return false;
        }
        
        for (User u : users) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                currentUser = u;
                return true;
            }
        }
        return false;
    }
    
    /**
     * Yeni kullanici kaydeder
     * @param username Kullanici adi
     * @param password Sifre
     * @param role Rol (Manager/Member)
     * @return true eger kayit basarili ise
     */
    public boolean register(String username, String password, String role) {
        // Bos alan kontrolu
        if (username == null || password == null || username.trim().isEmpty() || password.trim().isEmpty()) {
            return false;
        }
        
        // Kullanici adi zaten var mi?
        if (isUsernameTaken(username)) {
            return false;
        }
        
        // Sifre uzunluk kontrolu
        if (password.length() < 3) {
            return false;
        }
        
        // Yeni kullanici olustur ve ekle
        User newUser = new User(username.trim(), password, role != null ? role : "Member");
        users.add(newUser);
        return true;
    }
    
    /**
     * Kullanici adi alinmis mi kontrol eder
     * @param username Kontrol edilecek kullanici adi
     * @return true eger kullanici adi alinmissa
     */
    public boolean isUsernameTaken(String username) {
        if (username == null) return false;
        
        for (User u : users) {
            if (u.getUsername().equalsIgnoreCase(username.trim())) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Kullanici sifresini degistirir
     * @param username Kullanici adi
     * @param oldPassword Eski sifre
     * @param newPassword Yeni sifre
     * @return true eger degisiklik basarili ise
     */
    public boolean changePassword(String username, String oldPassword, String newPassword) {
        for (User u : users) {
            if (u.getUsername().equals(username) && u.getPassword().equals(oldPassword)) {
                // User'da setter olmadigi icin yeni user olusturup degistiriyoruz
                int index = users.indexOf(u);
                users.set(index, new User(username, newPassword, u.getRole()));
                return true;
            }
        }
        return false;
    }
    
    /**
     * Mevcut giris yapmis kullaniciyi dondurur
     * @return Mevcut kullanici
     */
    public User getCurrentUser() {
        return currentUser;
    }
    
    /**
     * Kullaniciyi cikis yaptirir
     */
    public void logout() {
        currentUser = null;
    }
    
    /**
     * Kullanici sayisini dondurur
     * @return Kullanici sayisi
     */
    public int getUserCount() {
        return users.size();
    }
    
    /**
     * Mevcut kullanici Manager mi kontrol eder
     * @return true eger Manager ise
     */
    public boolean isCurrentUserManager() {
        return currentUser != null && "Manager".equalsIgnoreCase(currentUser.getRole());
    }
}
