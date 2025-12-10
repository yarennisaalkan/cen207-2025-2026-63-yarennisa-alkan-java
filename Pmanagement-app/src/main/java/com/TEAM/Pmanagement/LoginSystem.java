package com.TEAM.Pmanagement;

import java.util.LinkedList;

public class LoginSystem {
    
    private LinkedList<User> users;
    private User currentUser;

    // ARTIK DISARIDAN LISTE ALIYOR (ProjectManager'dan gelecek)
    public LoginSystem(LinkedList<User> users) {
        this.users = users;
    }

    public boolean checkLogin(String username, String password) {
        for (User u : users) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                currentUser = u;
                return true;
            }
        }
        return false;
    }
    
    public User getCurrentUser() {
        return currentUser;
    }
}