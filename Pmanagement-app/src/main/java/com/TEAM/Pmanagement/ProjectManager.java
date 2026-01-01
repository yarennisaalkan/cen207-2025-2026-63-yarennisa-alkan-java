/**
 * @file ProjectManager.java
 * @brief Project management logic.
 */
package com.TEAM.Pmanagement;

import java.io.*;
import java.util.LinkedList;
import java.util.List;

/**
 * Project Manager class.
 * Manages project, task and user data.
 * Provides persistent storage through file operations.
 * 
 * @author TEAM
 * @version 1.0
 * @since 2025
 * @see Project
 * @see Task
 * @see User
 */
public class ProjectManager {

    /** File name used for persistent data storage. */
    private String DATA_FILE = "pmanagement_data.dat";

    /** List containing all managed projects. */
    private LinkedList<Project> projects;

    /** List containing all registered users. */
    private LinkedList<User> users;

    /**
     * Silent mode flag.
     * If true, non-critical console output will be suppressed.
     * Useful for automated testing.
     */
    private boolean silentMode = false;

    /**
     * Constructs a new ProjectManager.
     * Loads existing data and creates default admin user if needed.
     */
    public ProjectManager() {
        projects = new LinkedList<>();
        users = new LinkedList<>();

        loadData();

        // Add default admin user if valid user doesn't exist
        if (users.isEmpty()) {
            users.add(new User("admin", "1234", "Manager"));
            saveData();
        }
    }

    /**
     * Sets a custom data file for testing purposes.
     * Resets all data when called.
     * 
     * @param fileName The test file name to use
     */
    public void setTestFile(String fileName) {
        this.DATA_FILE = fileName;
        this.users = new LinkedList<>();
        this.projects = new LinkedList<>();
    }

    /**
     * Enables or disables silent mode.
     * In silent mode, console output is suppressed.
     * 
     * @param silent true to enable silent mode
     */
    public void setSilentMode(boolean silent) {
        this.silentMode = silent;
    }

    /**
     * Saves all data (users and projects) to persistent storage.
     */
    public void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(users);
            oos.writeObject(projects);
            if (!silentMode) {
                System.out.println("[System] Data saved.");
            }
        } catch (IOException e) {
            if (!silentMode) {
                System.out.println("[Error] Save error: " + e.getMessage());
            }
        }
    }

    /**
     * Loads data from persistent storage.
     * Resets data if file is corrupted or incompatible.
     */
    @SuppressWarnings("unchecked")
    public void loadData() {
        File file = new File(DATA_FILE);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
                users = (LinkedList<User>) ois.readObject();
                projects = (LinkedList<Project>) ois.readObject();
            } catch (Exception e) {
                // Reset if file is corrupted or incompatible
                users = new LinkedList<>();
                projects = new LinkedList<>();
            }
        }
    }

    /**
     * Resets all data to initial state.
     * Creates default admin user.
     */
    public void resetAllData() {
        users = new LinkedList<>();
        projects = new LinkedList<>();
        users.add(new User("admin", "1234", "Manager"));
        saveData();
    }

    /**
     * Creates a new project with the given name and description.
     * Automatically assigns a unique ID.
     * 
     * @param name Project name
     * @param desc Project description
     */
    public void createProject(String name, String desc) {
        // Create unique ID by finding the maximum existing ID and incrementing
        int newId = 1;
        for (Project p : projects) {
            if (p.getId() >= newId) {
                newId = p.getId() + 1;
            }
        }

        Project p = new Project(newId, name, desc);
        projects.add(p);
        saveData(); // Persist changes
    }

    /**
     * Adds a new task to a project.
     * Automatically assigns a unique task ID.
     * 
     * @param projectId The project ID to add the task to
     * @param taskName  The name of the task
     */
    public void addTaskToProject(int projectId, String taskName) {
        Project p = getProjectById(projectId);
        if (p != null) {
            // Incrementing max existing task ID to ensure uniqueness within project
            int newTaskId = 1;
            for (Task t : p.getTasks()) {
                if (t.getId() >= newTaskId) {
                    newTaskId = t.getId() + 1;
                }
            }

            Task t = new Task(newTaskId, taskName);
            p.addTask(t);
            saveData(); // Auto-save after adding task
        }
    }

    /**
     * Adds a dependency between two tasks.
     * 
     * @param projectId    The project ID
     * @param taskId       The task that will depend on another
     * @param dependencyId The task ID that must be completed first
     */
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

    /**
     * Analyzes project health for circular dependencies.
     * Uses SCC algorithm to detect deadlocks.
     * 
     * @param projectId The project ID to analyze
     */
    public void analyzeProjectHealth(int projectId) {
        Project p = getProjectById(projectId);
        if (p == null) {
            System.out.println("[X] ERROR: Project not found!");
            return;
        }

        // Use Tarjan's SCC algorithm to identify cycles in the dependency graph
        SccAlgorithm scc = new SccAlgorithm();
        List<List<Integer>> cycles = scc.findCycles(p.getTasks());

        if (cycles.isEmpty()) {
            System.out.println("+===============================================+");
            System.out.println("|  [OK] PROJECT HEALTHY                         |");
            System.out.println("|  No cycles (deadlocks) among tasks.           |");
            System.out.println("|  All tasks can be completed in order.         |");
            System.out.println("+===============================================+");
        } else {
            System.out.println("+===============================================+");
            System.out.println("|  [!] WARNING: DEADLOCK DETECTED!              |");
            System.out.println("+-----------------------------------------------+");
            for (List<Integer> cycle : cycles) {
                System.out.println("|  Deadlocked Tasks: " + cycle.toString());
            }
            System.out.println("+-----------------------------------------------+");
            System.out.println("|  Solution: Remove one of the dependencies     |");
            System.out.println("|            in the cycle to resolve the issue. |");
            System.out.println("+===============================================+");
        }
    }

    /**
     * Lists all projects to console.
     */
    public void listProjects() {
        if (projects.isEmpty()) {
            System.out.println("No projects found.");
            return;
        }
        System.out.println("\n--- PROJECTS ---");
        for (Project p : projects) {
            System.out.println(p.toString());
        }
    }

    /**
     * Finds a project by its ID.
     * 
     * @param id The project ID to search for
     * @return The Project if found, null otherwise
     */
    public Project getProjectById(int id) {
        for (Project p : projects) {
            if (p.getId() == id)
                return p;
        }
        return null;
    }

    /**
     * Adds a new user to the system.
     * 
     * @param user The User to add
     */
    public void addUser(User user) {
        users.add(user);
        saveData();
    }

    /**
     * Finds a user by username.
     * 
     * @param username The username to search for
     * @return The User if found, null otherwise
     */
    public User getUserByUsername(String username) {
        for (User u : users) {
            if (u.getUsername().equals(username)) {
                return u;
            }
        }
        return null;
    }

    /**
     * Gets all registered users.
     * 
     * @return LinkedList of all users
     */
    public LinkedList<User> getUsers() {
        return users;
    }

    /**
     * Gets all projects.
     * 
     * @return LinkedList of all projects
     */
    public LinkedList<Project> getProjects() {
        return projects;
    }

    /**
     * Gets the total number of projects.
     * 
     * @return Project count
     */
    public int getProjectCount() {
        return projects.size();
    }

    /**
     * Gets the total number of users.
     * 
     * @return User count
     */
    public int getUserCount() {
        return users.size();
    }

    /**
     * Updates the status of a task.
     * 
     * @param projectId The project ID
     * @param taskId    The task ID
     * @param newStatus The new status to set
     * @return true if update was successful
     */
    public boolean updateTaskStatus(int projectId, int taskId, String newStatus) {
        Project p = getProjectById(projectId);
        if (p == null) {
            return false;
        }

        for (Task t : p.getTasks()) {
            if (t.getId() == taskId) {
                t.setStatus(newStatus);
                saveData();
                return true;
            }
        }
        return false;
    }

    /**
     * Finds a task by project ID and task ID.
     * 
     * @param projectId The project ID
     * @param taskId    The task ID
     * @return The Task if found, null otherwise
     */
    public Task getTaskById(int projectId, int taskId) {
        Project p = getProjectById(projectId);
        if (p == null) {
            return null;
        }

        for (Task t : p.getTasks()) {
            if (t.getId() == taskId) {
                return t;
            }
        }
        return null;
    }

    // --- REPORTING METHODS ---

    /**
     * Displays progress timeline for a project.
     * Shows all tasks with their current status.
     * 
     * @param projectId The project ID to display timeline for
     */
    public void viewProgressTimeline(int projectId) {
        Project p = getProjectById(projectId);
        if (p == null) {
            System.out.println("[X] HATA: Proje bulunamadi!");
            return;
        }

        System.out.println("\n+============================================================+");
        System.out.println("|  PROGRESS TIMELINE: " + padRight(p.getProjectName(), 40) + "|");
        System.out.println("+============================================================+");

        if (p.getTasks().isEmpty()) {
            System.out.println("|  No tasks in this project yet.                           |");
        } else {
            for (Task t : p.getTasks()) {
                String line = String.format("|  [%d] %-30s | Status: %-15s |",
                        t.getId(),
                        truncate(t.getName(), 30),
                        t.getStatus());
                System.out.println(padRight(line, 63) + "|");
            }
        }
        System.out.println("+============================================================+");
    }

    /**
     * Generates a detailed report for a single project.
     * Includes task counts by status.
     * 
     * @param projectId The project ID to generate report for
     */
    public void generateProjectReport(int projectId) {
        Project p = getProjectById(projectId);
        if (p == null) {
            System.out.println("[X] HATA: Proje bulunamadi!");
            return;
        }

        System.out.println("\n+============================================================+");
        System.out.println("|  PROJECT REPORT: " + padRight(p.getProjectName(), 44) + "|");
        System.out.println("+============================================================+");
        System.out.println("|  Project ID:     " + padRight(String.valueOf(p.getId()), 45) + "|");
        System.out.println("|  Description:    " + padRight(truncate(p.getDescription(), 43), 45) + "|");
        System.out.println("|  Total Tasks:    " + padRight(String.valueOf(p.getTasks().size()), 45) + "|");

        int pending = 0, inProgress = 0, completed = 0;
        for (Task t : p.getTasks()) {
            String status = t.getStatus();
            if ("Pending".equals(status))
                pending++;
            else if ("In Progress".equals(status))
                inProgress++;
            else if ("Completed".equals(status))
                completed++;
        }

        System.out.println("|  Pending:        " + padRight(String.valueOf(pending), 45) + "|");
        System.out.println("|  In Progress:    " + padRight(String.valueOf(inProgress), 45) + "|");
        System.out.println("|  Completed:      " + padRight(String.valueOf(completed), 45) + "|");
        System.out.println("+============================================================+");
    }

    /**
     * Generates reports for all projects.
     * Iterates through all projects and generates individual reports.
     */
    public void generateAllProjectReports() {
        if (projects.isEmpty()) {
            System.out.println("[!] No projects found yet.");
            return;
        }

        for (Project p : projects) {
            generateProjectReport(p.getId());
        }
    }

    /**
     * Views project dependencies.
     * Placeholder method for compatibility with Pmanagement class.
     */
    public void viewProjectDependencies() {
        // This method is called from Pmanagement but the actual logic is in Pmanagement
        // This is a placeholder to maintain compatibility
    }

    /**
     * Pads a string to the right with spaces.
     * 
     * @param s String to pad
     * @param n Total length
     * @return Padded string
     */
    private String padRight(String s, int n) {
        if (s == null)
            s = "";
        return String.format("%-" + n + "s", s);
    }

    /**
     * Truncates a string to maximum length.
     * 
     * @param s      String to truncate
     * @param maxLen Maximum length
     * @return Truncated string with ellipsis if needed
     */
    private String truncate(String s, int maxLen) {
        if (s == null)
            return "";
        return s.length() <= maxLen ? s : s.substring(0, maxLen - 3) + "...";
    }
}
