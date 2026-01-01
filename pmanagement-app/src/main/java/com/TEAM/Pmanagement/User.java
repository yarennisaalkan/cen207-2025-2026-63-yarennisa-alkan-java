/**
 * @file User.java
 * @brief User entity class.
 */
package com.TEAM.Pmanagement;

import java.io.Serializable;

/**
 * Represents a user in the project management system.
 * This class stores user credentials and role information.
 * Implements Serializable for binary file persistence.
 * 
 * @author TEAM
 * @version 1.0
 * @since 2025
 * @see LoginSystem
 */
public class User implements Serializable {
    /** Serialization version UID for binary file compatibility */
    private static final long serialVersionUID = 1L;

    /** The unique username for this user */
    private String username;
    
    /** The user's password (stored for authentication) */
    private String password;
    
    /** The role of this user (e.g., "Manager", "Member", "Guest") */
    private String role;

    /**
     * Constructs a new User with the specified credentials.
     * 
     * @param username The unique username for this user
     * @param password The user's password
     * @param role The role assigned to this user (e.g., "Manager", "Member")
     */
    public User(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    /**
     * Gets the username of this user.
     * 
     * @return The username string
     */
    public String getUsername() { return username; }
    
    /**
     * Gets the password of this user.
     * 
     * @return The password string
     */
    public String getPassword() { return password; }
    
    /**
     * Gets the role of this user.
     * 
     * @return The role string (e.g., "Manager", "Member")
     */
    public String getRole() { return role; }

    /**
     * Returns a string representation of this user.
     * 
     * @return A formatted string showing username and role
     */
    @Override
    public String toString() {
        return username + " (" + role + ")";
    }
}