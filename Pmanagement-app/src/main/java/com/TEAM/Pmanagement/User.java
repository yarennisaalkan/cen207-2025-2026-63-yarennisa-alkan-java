package com.TEAM.Pmanagement;

import java.io.Serializable;

// "implements Serializable" demek: Bu nesne Binary dosya olarak kaydedilebilir demektir.
public class User implements Serializable {
    private static final long serialVersionUID = 1L; // Versiyon kontrolu icin

    private String username;
    private String password;
    private String role; // "Manager", "Member" gibi

    public User(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // Getter Metotlari (Verilere ulasmak icin)
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getRole() { return role; }

    @Override
    public String toString() {
        return username + " (" + role + ")";
    }
}