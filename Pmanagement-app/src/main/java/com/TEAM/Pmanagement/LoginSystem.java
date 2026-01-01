package com.TEAM.Pmanagement;

import java.util.LinkedList;

/**
 * User login and registration system.
 * Handles user authentication, new registration and role management operations.
 * Supports both regular users and guest mode access.
 * 
 * @author TEAM
 * @version 1.0
 * @since 2025
 * @see User
 */
public class LoginSystem {

    /** List of registered users in the system */
    private LinkedList<User> users;

    /** The currently logged in user, or null if no user is logged in */
    private User currentUser;

    /**
     * Constructs a new LoginSystem with the specified user list.
     * 
     * @param users The list of registered users
     */
    public LoginSystem(LinkedList<User> users) {
        this.users = users;
    }

    /**
     * Checks user login credentials and logs in the user if valid.
     * 
     * @param username The username to check
     * @param password The password to verify
     * @return true if login is successful, false otherwise
     */
    public boolean checkLogin(String username, String password) {
        if (username == null || password == null || username.trim().isEmpty()) {
            return false;
        }

        for (User u : users) {
            // Constant time check for each user (O(N) total search)
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                currentUser = u; // Track current session
                return true;
            }
        }
        return false;
    }

    /**
     * Registers a new user in the system.
     * 
     * @param username The desired username (must be unique)
     * @param password The password (minimum 3 characters)
     * @param role     The user role ("Manager" or "Member")
     * @return true if registration is successful, false otherwise
     */
    public boolean register(String username, String password, String role) {
        // Empty field check
        if (username == null || password == null || username.trim().isEmpty() || password.trim().isEmpty()) {
            return false;
        }

        // Is username already taken?
        if (isUsernameTaken(username)) {
            return false;
        }

        // Password length check for minimum security requirement
        if (password.length() < 3) {
            return false;
        }

        // Create and add new user with default 'Member' role if role is null
        User newUser = new User(username.trim(), password, role != null ? role : "Member");
        users.add(newUser);
        return true;
    }

    /**
     * Checks if a username is already taken by another user.
     * Comparison is case-insensitive.
     * 
     * @param username The username to check
     * @return true if username is taken, false otherwise
     */
    public boolean isUsernameTaken(String username) {
        if (username == null)
            return false;

        for (User u : users) {
            if (u.getUsername().equalsIgnoreCase(username.trim())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Changes the password for a user.
     * 
     * @param username    The username of the user
     * @param oldPassword The current password for verification
     * @param newPassword The new password to set
     * @return true if password was changed successfully, false otherwise
     */
    public boolean changePassword(String username, String oldPassword, String newPassword) {
        for (User u : users) {
            if (u.getUsername().equals(username) && u.getPassword().equals(oldPassword)) {
                // Since User doesn't have a setter, we create a new user and replace it
                int index = users.indexOf(u);
                users.set(index, new User(username, newPassword, u.getRole()));
                return true;
            }
        }
        return false;
    }

    /**
     * Returns the currently logged in user.
     * 
     * @return The current User, or null if no user is logged in
     */
    public User getCurrentUser() {
        return currentUser;
    }

    /**
     * Logs out the current user.
     * Sets the current user to null.
     */
    public void logout() {
        currentUser = null;
    }

    /**
     * Returns the total number of registered users.
     * 
     * @return The count of registered users
     */
    public int getUserCount() {
        return users.size();
    }

    /**
     * Checks if the current user has Manager role.
     * 
     * @return true if current user is a Manager, false otherwise
     */
    public boolean isCurrentUserManager() {
        return currentUser != null && "Manager".equalsIgnoreCase(currentUser.getRole());
    }

    /**
     * Enters guest mode by creating a temporary guest user.
     * Guest users have limited permissions.
     * 
     * @return true if guest mode was enabled successfully
     */
    public boolean enterGuestMode() {
        currentUser = new User("Guest", "", "Guest");
        return true;
    }

    /**
     * Checks if the current user is in guest mode.
     * 
     * @return true if current user is a Guest, false otherwise
     */
    public boolean isGuestMode() {
        return currentUser != null && "Guest".equalsIgnoreCase(currentUser.getRole());
    }
}
