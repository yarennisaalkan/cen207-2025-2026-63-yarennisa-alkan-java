/**
 * @file Pmanagement.java
 * @brief Main application class.
 */
package com.TEAM.Pmanagement;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;

/**
 * Simple Project Management Tool - Main Application Class
 * Provides project management, task tracking and analysis features.
 */
public class Pmanagement {

    /** Manager instance handling project logic */
    private ProjectManager manager;
    
    /** Authentication system for user login and registration */
    private LoginSystem loginSystem;
    
    /** Scanner for reading user input from console */
    private Scanner scanner;
    
    /** Output stream for displaying messages to console */
    private PrintStream out;
    
    /** Currently selected menu index */
    private int selectedIndex = 1;

    /**
     * Creates a new Pmanagement instance using standard input/output.
     * Default constructor for normal usage.
     */
    public Pmanagement() {
        this(System.in, System.out);
    }

    /**
     * Creates a new Pmanagement instance with custom input/output streams.
     * Used for testing with mocked input/output.
     * 
     * @param inputStream Input stream for reading user input
     * @param printStream Output stream for displaying messages
     */
    public Pmanagement(InputStream inputStream, PrintStream printStream) {
        this.scanner = new Scanner(inputStream);
        this.out = printStream;
    }

    /**
     * Main application loop.
     * Initializes systems and handles the main menu cycle.
     */
    public void run() {
        manager = new ProjectManager();
        loginSystem = new LoginSystem(manager.getUsers());
        
        boolean running = true;
        while (running && scanner.hasNextLine()) {
            showMainCategoryMenu();
            String choice = scanner.nextLine().trim();
            
            // Check for empty input
            if (choice.isEmpty()) {
                continue;
            }
            
            switch (choice) {
                case "1":
                    showUserAuthenticationMenu();
                    break;
                case "2":
                    if (!isLoggedIn()) {
                        out.println("\n  [!] Please login first to access Project Setup.\n");
                    } else {
                        showProjectSetupMenu();
                    }
                    break;
                case "3":
                    if (!isLoggedIn()) {
                        out.println("\n  [!] Please login first to access Task Assignment.\n");
                    } else {
                        showTaskAssignmentMenu();
                    }
                    break;
                case "4":
                    if (!isLoggedIn()) {
                        out.println("\n  [!] Please login first to access Progress Tracking.\n");
                    } else {
                        showProgressTrackingMenu();
                    }
                    break;
                case "5":
                    if (!isLoggedIn()) {
                        out.println("\n  [!] Please login first to access Reporting.\n");
                    } else {
                        showReportingMenu();
                    }
                    break;
                case "6":
                    out.println("\n  Goodbye! See you again...\n");
                    running = false;
                    break;
                default:
                    out.println("\n  [!] Invalid selection. Please choose between 1-6.\n");
            }
        }
    }
    
    /**
     * Checks if a user is currently logged in.
     * @return true if a user is logged in, false otherwise
     */
    private boolean isLoggedIn() {
        return loginSystem.getCurrentUser() != null;
    }

    /**
     * Displays the main category menu options.
     * Adapts output based on login status.
     */
    private void showMainCategoryMenu() {
        out.println();
        out.println("==========================================");
        out.println("  Simple Project Management Tool - Main Menu");
        out.println("==========================================");
        
        if (isLoggedIn()) {
            User user = loginSystem.getCurrentUser();
            out.println("  Logged in as: " + user.getUsername() + " (" + user.getRole() + ")");
            out.println("------------------------------------------");
        }
        out.println();
        out.println("  1. User Authentication");
        out.println("  2. Project Setup");
        out.println("  3. Task Assignment");
        out.println("  4. Progress Tracking");
        out.println("  5. Reporting");
        out.println("  6. Exit");
        out.println();
        out.println("------------------------------------------");
        out.println("Use number keys to choose an option.");
        out.print("Your choice: ");
    }

    // ==================== USER AUTHENTICATION MENU ====================
    
    /**
     * Displays and handles the User Authentication menu.
     * Options: Login, Register, Guest Mode, Logout.
     */
    private void showUserAuthenticationMenu() {
        boolean inMenu = true;
        while (inMenu) {
            try {
                out.println();
                out.println("==========================================");
                out.println("       USER AUTHENTICATION");
                out.println("==========================================");
                if (isLoggedIn()) {
                    out.println("  Current User: " + loginSystem.getCurrentUser().getUsername());
                    out.println("------------------------------------------");
                }
            out.println();
            out.println("  1. Login");
            out.println("  2. Register");
            out.println("  3. Guest Mode");
            out.println("  4. Logout");
            out.println("  5. Back to Main Menu");
            out.println();
                out.print("Your choice: ");
                out.flush();
                
                if (!scanner.hasNextLine()) {
                    break;
                }
                
                String choice = scanner.nextLine().trim();
                
                if (choice.isEmpty()) {
                    continue;
                }
                
                switch (choice) {
                    case "1":
                        handleLogin();
                        break;
                    case "2":
                        handleRegister();
                        break;
                    case "3":
                        handleGuestMode();
                        break;
                    case "4":
                        if (isLoggedIn()) {
                            manager.saveData();
                            loginSystem.logout();
                            out.println("\n  [OK] Logged out successfully.\n");
                        } else {
                            out.println("\n  [!] You are not logged in.\n");
                        }
                        break;
                    case "5":
                        inMenu = false;
                        // Return immediately without message
                        return;
                    default:
                        out.println("\n  [!] Invalid selection. Please choose between 1-5.\n");
                }
            } catch (Exception e) {
                out.println("\n  [X] ERROR: An error occurred. Returning to main menu.\n");
                inMenu = false;
            }
        }
    }

    /**
     * Handles the user login process.
     * Prompts for username/password and validates credentials.
     * 
     * @return true if login successful
     */
    private boolean handleLogin() {
        out.println("\n  --- LOGIN ---");
        out.print("  Username: ");
        if (!scanner.hasNextLine()) return false;
        String username = scanner.nextLine().trim();
        out.print("  Password: ");
        if (!scanner.hasNextLine()) return false;
        String password = scanner.nextLine();

        if (loginSystem.checkLogin(username, password)) {
            User user = loginSystem.getCurrentUser();
            out.println();
            out.println("  +===============================================+");
            out.println("  |  [OK] LOGIN SUCCESSFUL!                       |");
            out.println("  |  Welcome, " + padRight(user.getUsername(), 20) + "     |");
            out.println("  |  Role: " + padRight(user.getRole(), 20) + "            |");
            out.println("  +===============================================+");
            return true;
        } else {
            out.println("\n  [X] ERROR: Username or password incorrect!");
            out.println("      If you are not registered, select option '2'.\n");
            return false;
        }
    }

    /**
     * Handles new user registration process.
     * Takes username, password and role input.
     */
    private void handleRegister() {
        out.println("\n  --- NEW USER REGISTRATION ---");
        out.print("  Username (min 3 characters): ");
        if (!scanner.hasNextLine()) return;
        String username = scanner.nextLine().trim();
        
        if (username.length() < 3) {
            out.println("  [X] ERROR: Username must be at least 3 characters!\n");
            return;
        }
        
        if (loginSystem.isUsernameTaken(username)) {
            out.println("  [X] ERROR: This username is already taken!\n");
            return;
        }
        
        out.print("  Password (min 3 characters): ");
        if (!scanner.hasNextLine()) return;
        String password = scanner.nextLine();
        
        if (password.length() < 3) {
            out.println("  [X] ERROR: Password must be at least 3 characters!\n");
            return;
        }
        
        out.print("  Confirm Password: ");
        if (!scanner.hasNextLine()) return;
        String passwordConfirm = scanner.nextLine();
        
        if (!password.equals(passwordConfirm)) {
            out.println("  [X] ERROR: Passwords do not match!\n");
            return;
        }
        
        out.println("  Select Role:");
        out.println("    1. Manager");
        out.println("    2. Member");
        out.print("  Your choice (1-2): ");
        if (!scanner.hasNextLine()) return;
        String roleChoice = scanner.nextLine().trim();
        String role = roleChoice.equals("1") ? "Manager" : "Member";
        
        if (loginSystem.register(username, password, role)) {
            manager.saveData();
            out.println();
            out.println("  +===============================================+");
            out.println("  |  [OK] REGISTRATION SUCCESSFUL!                 |");
            out.println("  |  Welcome, " + padRight(username, 20) + "     |");
            out.println("  |  You can now login.                            |");
            out.println("  +===============================================+");
            out.println();
        } else {
            out.println("  [X] ERROR: Registration failed! Please try again.\n");
        }
    }
    
    /**
     * Activates guest mode for limited access.
     * @return true if guest mode activated successfully
     */
    private boolean handleGuestMode() {
        if (loginSystem.enterGuestMode()) {
            User guest = loginSystem.getCurrentUser();
            out.println();
            out.println("  +===============================================+");
            out.println("  |  [OK] GUEST MODE ENABLED!                     |");
            out.println("  |  Welcome, " + padRight(guest.getUsername(), 20) + "     |");
            out.println("  |  Role: " + padRight(guest.getRole(), 20) + "            |");
            out.println("  |  Note: Some features may be limited.         |");
            out.println("  +===============================================+");
            return true;
        }
        return false;
    }

    // ==================== PROJECT SETUP MENU ====================
    
    /**
     * Displays Project Setup menu and handles user selection.
     * Options: Create Project, Manage Projects, Search Projects.
     */
    private void showProjectSetupMenu() {
        boolean inMenu = true;
        while (inMenu) {
            try {
                out.println();
                out.println("==========================================");
                out.println("          PROJECT SETUP");
                out.println("==========================================");
                out.println();
                out.println("  1. Create Project");
                out.println("  2. Manage Projects");
                out.println("  3. Search Projects (KMP)");
                out.println("  4. Back to Main Menu");
                out.println();
            out.print("Your choice: ");
                out.flush();
                
                String choice = "";
                if (scanner.hasNextLine()) {
                    choice = scanner.nextLine().trim();
                } else {
                    break;
                }
                
                if (choice.isEmpty()) {
                    continue;
                }

                switch (choice) {
                    case "1":
                        createProject();
                        break;
                    case "2":
                        listProjects();
                        // Menu will continue and show again in next iteration
                        break;
                    case "3":
                        searchProjects();
                        break;
                    case "4":
                        inMenu = false;
                        // Return immediately without message
                        return;
                    default:
                        out.println("\n  [!] Invalid selection. Please choose between 1-4.\n");
                }
            } catch (Exception e) {
                out.println("\n  [X] ERROR: An error occurred. Returning to main menu.\n");
                inMenu = false;
            }
        }
    }

    // ==================== TASK ASSIGNMENT MENU ====================
    
    /**
     * Displays Task Assignment menu and handles user selection.
     * Options: Assign Task, Manage Tasks, Dependencies, Analysis, Compression.
     */
    private void showTaskAssignmentMenu() {
        boolean inMenu = true;
        while (inMenu) {
            try {
                out.println();
                out.println("==========================================");
                out.println("         TASK ASSIGNMENT");
                out.println("==========================================");
                out.println();
                out.println("  1. Assign Task");
                out.println("  2. Manage Tasks");
                out.println("  3. Add Task Dependency");
                out.println("  4. SCC Analysis (Deadlock Detection)");
                out.println("  5. Compress Data (Huffman)");
                out.println("  6. Back to Main Menu");
                out.println();
                out.print("Your choice: ");
                out.flush();
                
                if (!scanner.hasNextLine()) {
                    break;
                }
                
                String choice = scanner.nextLine().trim();
                
                if (choice.isEmpty()) {
                    continue;
                }
                
                switch (choice) {
                    case "1":
                        addTaskToProject();
                        break;
                    case "2":
                        showProjectTasks();
                        break;
                    case "3":
                        addDependency();
                        break;
                    case "4":
                        analyzeProject();
                        break;
                    case "5":
                        compressData();
                        break;
                    case "6":
                        inMenu = false;
                        // Return immediately without message
                        return;
                    default:
                        out.println("\n  [!] Invalid selection. Please choose between 1-6.\n");
                }
            } catch (Exception e) {
                out.println("\n  [X] ERROR: An error occurred. Returning to main menu.\n");
                inMenu = false;
            }
        }
    }

    // ==================== PROGRESS TRACKING MENU ====================
    
    /**
     * Displays Progress Tracking menu and handles user selection.
     * Options: Update Status, View Timeline.
     */
    private void showProgressTrackingMenu() {
        boolean inMenu = true;
        while (inMenu) {
            try {
                out.println();
                out.println("==========================================");
                out.println("        PROGRESS TRACKING");
                out.println("==========================================");
                out.println();
                out.println("  1. Update Task Status");
                out.println("  2. View Progress Timeline");
                out.println("  3. Back to Main Menu");
                out.println();
                out.print("Your choice: ");
                out.flush();
                
                if (!scanner.hasNextLine()) {
                    break;
                }
                
                String choice = scanner.nextLine().trim();
                
                if (choice.isEmpty()) {
                    continue;
                }
                
                switch (choice) {
                    case "1":
                        updateTaskStatus();
                        break;
                    case "2":
                        viewProgressTimeline();
                        break;
                    case "3":
                        inMenu = false;
                        // Return immediately without message
                        return;
                    default:
                        out.println("\n  [!] Invalid selection. Please choose between 1-3.\n");
                }
            } catch (Exception e) {
                out.println("\n  [X] ERROR: An error occurred. Returning to main menu.\n");
                inMenu = false;
            }
        }
    }

    // ==================== REPORTING MENU ====================
    
    /**
     * Displays Reporting menu and handles user selection.
     * Options: Single Report, All Reports, Dependencies.
     */
    private void showReportingMenu() {
        boolean inMenu = true;
        while (inMenu) {
            try {
                out.println();
                out.println("==========================================");
                out.println("           REPORTING");
                out.println("==========================================");
                out.println();
                out.println("  1. Generate Single Project Report");
                out.println("  2. Generate All Project Reports");
                out.println("  3. View Project Dependencies (BFS/DFS)");
                out.println("  4. Back to Main Menu");
                out.println();
                out.print("Your choice: ");
                out.flush();
                
                if (!scanner.hasNextLine()) {
                    break;
                }
                
                String choice = scanner.nextLine().trim();
                
                if (choice.isEmpty()) {
                    continue;
                }
                
                switch (choice) {
                    case "1":
                        generateProjectReport();
                        break;
                    case "2":
                        generateAllProjectReports();
                        break;
                    case "3":
                        viewProjectDependencies();
                        break;
                    case "4":
                        inMenu = false;
                        // Return immediately without message
                        return;
                    default:
                        out.println("\n  [!] Invalid selection. Please choose between 1-4.\n");
                }
            } catch (Exception e) {
                out.println("\n  [X] ERROR: An error occurred. Returning to main menu.\n");
                inMenu = false;
            }
        }
    }

    // ==================== PROJECT OPERATIONS ====================

    /**
     * Lists all existing projects with their ID, name, task count and description.
     */
    private void listProjects() {
        out.println("\n  +============================================================+");
        out.println("  |                     PROJECTS                               |");
        out.println("  +============================================================+");
        
        if (manager.getProjects().isEmpty()) {
            out.println("  |  No projects found yet.                                   |");
            out.println("  |  Create a new project from Project Setup menu.            |");
        } else {
            for (Project p : manager.getProjects()) {
                String line = String.format("  |  [%d] %-20s | Tasks: %-3d | %s",
                        p.getId(), 
                        truncate(p.getProjectName(), 20),
                        p.getTasks().size(),
                        truncate(p.getDescription(), 15));
                out.println(padRight(line, 63) + "|");
            }
        }
        out.println("  +============================================================+");
        out.println();
    }

    /**
     * Creates a new project with user input.
     * Asks for project name and description.
     */
    private void createProject() {
        out.println("\n  --- CREATE NEW PROJECT ---");
        out.print("  Project Name: ");
        out.flush();
        
        try {
        String name = scanner.nextLine().trim();
        
        if (name.isEmpty()) {
                out.println("  [X] ERROR: Project name cannot be empty!\n");
            return;
        }
        
            out.print("  Project Description: ");
            out.flush();
        String desc = scanner.nextLine().trim();
        
        manager.createProject(name, desc.isEmpty() ? "No description" : desc);
            manager.saveData();
            out.println("  [OK] Project created successfully: " + name);
        } catch (Exception e) {
            out.println("  [X] ERROR: Failed to create project. Please try again.\n");
        }
    }

    /**
     * Adds a new task to an existing project.
     * Asks for project ID and task name.
     */
    private void addTaskToProject() {
        if (manager.getProjects().isEmpty()) {
            out.println("\n  [!] You must create a project first.");
            return;
        }
        
        listProjects();
        out.println("\n  --- ADD TASK TO PROJECT ---");
        out.print("  Project ID: ");
        
        try {
            if (!scanner.hasNextLine()) return;
            String input = scanner.nextLine().trim();
            
            if (input.isEmpty()) {
                out.println("  [!] No input provided. Returning to menu...\n");
                return;
            }
            
            int projectId = Integer.parseInt(input);
            Project p = manager.getProjectById(projectId);
            
            if (p == null) {
                out.println("  [X] ERROR: Project not found!\n");
                return;
            }
            
            out.print("  Task Name: ");
            if (!scanner.hasNextLine()) return;
            String taskName = scanner.nextLine().trim();
            
            if (taskName.isEmpty()) {
                out.println("  [X] ERROR: Task name cannot be empty!\n");
                return;
            }
            
            manager.addTaskToProject(projectId, taskName);
            out.println("  [OK] Task added successfully: " + taskName);
            
        } catch (NumberFormatException e) {
            out.println("  [X] ERROR: Please enter a valid project ID!\n");
        }
    }

    /**
     * Adds dependency between two tasks.
     * Requires project ID, source task ID and target task ID.
     */
    private void addDependency() {
        if (manager.getProjects().isEmpty()) {
            out.println("\n  [!] You must create a project first.");
            return;
        }
        
        listProjects();
        out.println("\n  --- ADD TASK DEPENDENCY ---");
        out.print("  Project ID: ");
        
        try {
            if (!scanner.hasNextLine()) return;
            String input = scanner.nextLine().trim();
            
            if (input.isEmpty()) {
                out.println("  [!] No input provided. Returning to menu...\n");
                return;
            }
            
            int projectId = Integer.parseInt(input);
            Project p = manager.getProjectById(projectId);
            
            if (p == null) {
                out.println("  [X] ERROR: Project not found!\n");
                return;
            }
            
            if (p.getTasks().isEmpty()) {
                out.println("  [!] No tasks in this project yet.\n");
                return;
            }
            
            // Show tasks
            out.println("\n  Tasks in Project:");
            for (Task t : p.getTasks()) {
                out.println("    [" + t.getId() + "] " + t.getName());
            }
            
            out.print("\n  Target Task ID (dependent): ");
            if (!scanner.hasNextLine()) return;
            String targetInput = scanner.nextLine().trim();
            if (targetInput.isEmpty()) {
                out.println("  [!] No input provided. Returning to menu...\n");
                return;
            }
            int targetId = Integer.parseInt(targetInput);
            
            out.print("  Source Task ID (dependency): ");
            if (!scanner.hasNextLine()) return;
            String sourceInput = scanner.nextLine().trim();
            if (sourceInput.isEmpty()) {
                out.println("  [!] No input provided. Returning to menu...\n");
                return;
            }
            int sourceId = Integer.parseInt(sourceInput);
            
            manager.addDependency(projectId, targetId, sourceId);
            out.println("  [OK] Dependency added: Task " + targetId + " -> Task " + sourceId);
            
        } catch (NumberFormatException e) {
            out.println("  [X] ERROR: Please enter a valid ID!\n");
        }
    }

    /**
     * Displays all tasks within a specific project.
     * Shows task ID, name, status and dependencies.
     */
    private void showProjectTasks() {
        if (manager.getProjects().isEmpty()) {
            out.println("\n  [!] No projects found yet.");
            return;
        }
        
        listProjects();
        out.print("\n  Project ID: ");
        
        try {
            if (!scanner.hasNextLine()) return;
            String input = scanner.nextLine().trim();
            
            if (input.isEmpty()) {
                out.println("  [!] No input provided. Returning to menu...\n");
                return;
            }
            
            int projectId = Integer.parseInt(input);
            Project p = manager.getProjectById(projectId);
            
            if (p == null) {
                out.println("  [X] ERROR: Project not found!\n");
                return;
            }
            
            out.println("\n  +============================================================+");
            out.println("  |  PROJECT: " + padRight(p.getProjectName(), 48) + "|");
            out.println("  +============================================================+");
            
            if (p.getTasks().isEmpty()) {
                out.println("  |  No tasks in this project yet.                           |");
            } else {
                for (Task t : p.getTasks()) {
                    String deps = t.getDependencies().isEmpty() ? "-" : t.getDependencies().toString();
                    String line = String.format("  |  [%d] %-20s | Status: %-10s | Dep: %s",
                            t.getId(), 
                            truncate(t.getName(), 20),
                            t.getStatus(),
                            truncate(deps, 10));
                    out.println(padRight(line, 63) + "|");
                }
            }
            out.println("  +============================================================+");
            
        } catch (NumberFormatException e) {
            out.println("  [X] ERROR: Please enter a valid project ID!\n");
        }
    }

    /**
     * Performs SCC (Strongly Connected Components) analysis.
     * Detects circular dependencies in project tasks.
     */
    private void analyzeProject() {
        if (manager.getProjects().isEmpty()) {
            out.println("\n  [!] No projects found yet.");
            return;
        }
        
        listProjects();
        out.print("\n  Project ID to analyze: ");
        
        try {
            if (!scanner.hasNextLine()) return;
            String input = scanner.nextLine().trim();
            
            if (input.isEmpty()) {
                out.println("  [!] No input provided. Returning to menu...\n");
                return;
            }
            
            int projectId = Integer.parseInt(input);
            out.println("\n  --- SCC ANALYSIS (Strongly Connected Components) ---");
            out.println("  This analysis detects circular dependencies (deadlock) between tasks.\n");
            manager.analyzeProjectHealth(projectId);
        } catch (NumberFormatException e) {
            out.println("  [X] ERROR: Please enter a valid project ID!\n");
        }
    }

    /**
     * Searches for projects using KMP algorithm.
     * Matches search term against project name and description.
     */
    private void searchProjects() {
        out.println("\n  --- SEARCH PROJECTS (KMP Algorithm) ---");
        out.print("  Search term: ");
        if (!scanner.hasNextLine()) return;
        String searchTerm = scanner.nextLine().trim();
        
        if (searchTerm.isEmpty()) {
            out.println("  [X] ERROR: Search term cannot be empty!\n");
            return;
        }
        
        KmpAlgorithm kmp = new KmpAlgorithm();
        DoublyLinkedList<Project> projectList = new DoublyLinkedList<>();
        for (Project p : manager.getProjects()) {
            projectList.add(p);
        }
        
        java.util.List<Project> results = kmp.searchProjects(projectList, searchTerm);
        
        out.println("\n  +============================================================+");
        out.println("  |                  SEARCH RESULTS                            |");
        out.println("  +============================================================+");
        
        if (results.isEmpty()) {
            out.println("  |  No results found for '" + searchTerm + "'.                        |");
        } else {
            out.println("  |  " + results.size() + " result(s) found for '" + searchTerm + "':                        |");
            out.println("  +------------------------------------------------------------+");
            for (Project p : results) {
                String line = String.format("  |  [%d] %s - %s", p.getId(), p.getProjectName(), p.getDescription());
                out.println(padRight(line, 63) + "|");
            }
        }
        out.println("  +============================================================+");
    }

    /**
     * Updates the status of a specific task.
     * Options: Pending, In Progress, Completed.
     */
    private void updateTaskStatus() {
        if (manager.getProjects().isEmpty()) {
            out.println("\n  [!] You must create a project first.");
            return;
        }
        
        listProjects();
        out.println("\n  --- UPDATE TASK STATUS ---");
        out.print("  Project ID: ");
        
        try {
            if (!scanner.hasNextLine()) return;
            String input = scanner.nextLine().trim();
            
            if (input.isEmpty()) {
                out.println("  [!] No input provided. Returning to menu...\n");
                return;
            }
            
            int projectId = Integer.parseInt(input);
            Project p = manager.getProjectById(projectId);
            
            if (p == null) {
                out.println("  [X] ERROR: Project not found!\n");
                return;
            }
            
            if (p.getTasks().isEmpty()) {
                out.println("  [!] No tasks in this project yet.\n");
                return;
            }
            
            // Show tasks
            out.println("\n  Tasks in Project:");
            for (Task t : p.getTasks()) {
                out.println("    [" + t.getId() + "] " + t.getName() + " - Status: " + t.getStatus());
            }
            
            out.print("\n  Task ID to update: ");
            if (!scanner.hasNextLine()) return;
            String taskInput = scanner.nextLine().trim();
            if (taskInput.isEmpty()) {
                out.println("  [!] No input provided. Returning to menu...\n");
                return;
            }
            int taskId = Integer.parseInt(taskInput);
            
            out.println("\n  Select new status:");
            out.println("    1. Pending");
            out.println("    2. In Progress");
            out.println("    3. Completed");
            out.print("  Your choice (1-3): ");
            if (!scanner.hasNextLine()) return;
            String statusChoice = scanner.nextLine().trim();
            
            if (statusChoice.isEmpty()) {
                out.println("  [!] No input provided. Returning to menu...\n");
                return;
            }
            
            String newStatus;
            switch (statusChoice) {
                case "1":
                    newStatus = "Pending";
                    break;
                case "2":
                    newStatus = "In Progress";
                    break;
                case "3":
                    newStatus = "Completed";
                    break;
                default:
                    out.println("  [X] ERROR: Invalid status selection!\n");
                    return;
            }
            
            if (manager.updateTaskStatus(projectId, taskId, newStatus)) {
                out.println("  [OK] Task status updated successfully: " + newStatus);
            } else {
                out.println("  [X] ERROR: Task not found or update failed!\n");
            }
            
        } catch (NumberFormatException e) {
            out.println("  [X] ERROR: Please enter a valid ID!\n");
        }
    }
    
    /**
     * Displays progress timeline (Gantt chart style) for a project.
     */
    private void viewProgressTimeline() {
        if (manager.getProjects().isEmpty()) {
            out.println("\n  [!] No projects found yet.");
            return;
        }
        
        listProjects();
        out.print("\n  Project ID: ");
        
        try {
            if (!scanner.hasNextLine()) return;
            String input = scanner.nextLine().trim();
            
            if (input.isEmpty()) {
                out.println("  [!] No input provided. Returning to menu...\n");
                return;
            }
            
            int projectId = Integer.parseInt(input);
            manager.viewProgressTimeline(projectId);
        } catch (NumberFormatException e) {
            out.println("  [X] ERROR: Please enter a valid project ID!\n");
        }
    }
    
    /**
     * Generates a detailed text report for a single project.
     */
    private void generateProjectReport() {
        if (manager.getProjects().isEmpty()) {
            out.println("\n  [!] No projects found yet.");
            return;
        }
        
        listProjects();
        out.print("\n  Project ID: ");
        
        try {
            if (!scanner.hasNextLine()) return;
            String input = scanner.nextLine().trim();
            
            if (input.isEmpty()) {
                out.println("  [!] No input provided. Returning to menu...\n");
                return;
            }
            
            int projectId = Integer.parseInt(input);
            manager.generateProjectReport(projectId);
        } catch (NumberFormatException e) {
            out.println("  [X] ERROR: Please enter a valid project ID!\n");
        }
    }
    
    /**
     * Generates detailed reports for all existing projects.
     */
    private void generateAllProjectReports() {
        if (manager.getProjects().isEmpty()) {
            out.println("\n  [!] No projects found yet.");
            return;
        }
        
        out.println("\n  +============================================================+");
        out.println("  |              ALL PROJECT REPORTS                          |");
        out.println("  +============================================================+");
        
        for (Project p : manager.getProjects()) {
            out.println("\n  --- Project: " + p.getProjectName() + " (ID: " + p.getId() + ") ---");
            manager.generateProjectReport(p.getId());
        }
        
        out.println("\n  +============================================================+");
        out.println("  |  [OK] All project reports generated successfully.         |");
        out.println("  +============================================================+");
    }
    
    /**
     * Visualizes project dependencies using BFS/DFS.
     * Shows which tasks depend on which others.
     */
    private void viewProjectDependencies() {
        if (manager.getProjects().isEmpty()) {
            out.println("\n  [!] No projects found yet.");
            return;
        }
        
        listProjects();
        out.print("\n  Project ID: ");
        
        try {
            if (!scanner.hasNextLine()) return;
            String input = scanner.nextLine().trim();
            
            if (input.isEmpty()) {
                out.println("  [!] No input provided. Returning to menu...\n");
                return;
            }
            
            int projectId = Integer.parseInt(input);
            Project p = manager.getProjectById(projectId);
            
            if (p == null) {
                out.println("  [X] ERROR: Project not found!\n");
                return;
            }
            
            if (p.getTasks().isEmpty()) {
                out.println("  [!] No tasks in this project yet.\n");
                return;
            }
            
            out.println("\n  +============================================================+");
            out.println("  |  PROJECT DEPENDENCIES (BFS/DFS Analysis)                 |");
            out.println("  +============================================================+");
            out.println("  |  Project: " + padRight(p.getProjectName(), 48) + "|");
            out.println("  +------------------------------------------------------------+");
            
            BfsAndDfs graph = new BfsAndDfs();
            for (Task t : p.getTasks()) {
                for (Integer depId : t.getDependencies()) {
                    graph.addEdge(t.getId(), depId);
                }
            }
            
            if (p.getTasks().size() > 0) {
                out.println("  |  Task Dependencies:                                      |");
                for (Task t : p.getTasks()) {
                    if (!t.getDependencies().isEmpty()) {
                        String deps = t.getDependencies().toString();
                        out.println("  |    Task [" + t.getId() + "] " + padRight(truncate(t.getName(), 20), 20) + 
                                   " depends on: " + padRight(deps, 20) + "|");
                    }
                }
            } else {
                out.println("  |  No dependencies found in this project.                 |");
            }
            
            out.println("  +============================================================+");
            
        } catch (NumberFormatException e) {
            out.println("  [X] ERROR: Please enter a valid project ID!\n");
        }
    }

    /**
     * Demonstrates Huffman coding compression.
     * Compresses user input string.
     */
    private void compressData() {
        out.println("\n  --- HUFFMAN COMPRESSION ---");
        out.print("  Enter text to compress: ");
        if (!scanner.hasNextLine()) return;
        String text = scanner.nextLine();
        
        if (text.isEmpty()) {
            out.println("  [X] ERROR: Text cannot be empty!\n");
            return;
        }
        
        HuffmanCoding huffman = new HuffmanCoding();
        String compressed = huffman.compress(text);
        String decompressed = huffman.decompress(compressed);
        double ratio = huffman.getCompressionRatio(text, compressed);
        
        out.println("\n  +============================================================+");
        out.println("  |              HUFFMAN COMPRESSION RESULT                    |");
        out.println("  +============================================================+");
        out.println("  |  Original:    " + padRight(truncate(text, 40), 44) + "|");
        out.println("  |  Compressed:  " + padRight(truncate(compressed, 40), 42) + "|");
        out.println("  |  Decompressed: " + padRight(truncate(decompressed, 40), 43) + "|");
        out.println("  +------------------------------------------------------------+");
        out.println("  |  Original Size:     " + padRight(text.length() * 8 + " bit", 37) + "|");
        out.println("  |  Compressed:        " + padRight(compressed.length() + " bit", 37) + "|");
        out.println("  |  Compression Ratio: " + padRight(String.format("%.2f%%", ratio), 37) + "|");
        out.println("  |  Verification:      " + padRight(text.equals(decompressed) ? "SUCCESS [OK]" : "FAILED [X]", 37) + "|");
        out.println("  +============================================================+");
    }

    // Helper methods
    /**
     * Pads a string with spaces on the right to a specified length.
     * 
     * @param s The string to pad
     * @param n The total length desired
     * @return The padded string
     */
    private String padRight(String s, int n) {
        if (s == null) s = "";
        return String.format("%-" + n + "s", s);
    }
    
    /**
     * Truncates a string to a specified maximum length.
     * Adds ellipsis (...) if truncated.
     * 
     * @param s The string to truncate
     * @param maxLen The maximum allowed length
     * @return The truncated string
     */
    private String truncate(String s, int maxLen) {
        if (s == null) return "";
        return s.length() <= maxLen ? s : s.substring(0, maxLen - 3) + "...";
    }
}
