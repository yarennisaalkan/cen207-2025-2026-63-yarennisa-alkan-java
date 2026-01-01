/**
 * @file PmanagementApp.java
 * @brief Application entry point.
 */
package com.TEAM.Pmanagement;

import java.io.IOException;

/**
 * Main application entry point for the Project Management System.
 * This class contains the main method that initializes and runs the application.
 * 
 * @author TEAM
 * @version 1.0
 * @since 2025
 * @see Pmanagement
 */
public class PmanagementApp {

    /**
     * Default constructor for PmanagementApp.
     * Initializes the application entry point.
     */
    public PmanagementApp() {
        // Default constructor
    }

    /**
     * Application entry point.
     * Creates a new Pmanagement instance and starts the main application loop.
     * 
     * @param args Command line arguments (not used)
     * @throws IOException If an I/O error occurs during execution
     */
    public static void main(String[] args) throws IOException {
        Pmanagement pm = new Pmanagement();
        pm.run();
    }
}
