/**
 * @file Task.java
 * @brief Task entity class.
 */
package com.TEAM.Pmanagement;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a task within a project.
 * Tasks have status, can be assigned to users, and may depend on other tasks.
 * Used in conjunction with SCC algorithm for cycle detection in dependencies.
 * 
 * @author TEAM
 * @version 1.0
 * @since 2025
 * @see Project
 * @see SccAlgorithm
 */
public class Task implements Serializable {
    /** Serialization version UID for binary file compatibility */
    private static final long serialVersionUID = 1L;

    /** Unique identifier for this task */
    private int id;

    /** The name/title of this task */
    private String name;

    /** Current status of this task: "Pending", "In Progress", or "Completed" */
    private String status;

    /** The user this task is assigned to, or null if unassigned */
    private User assignedUser;

    /** List of task IDs that must be completed before this task can start */
    private List<Integer> dependencies;

    /**
     * Constructs a new Task with the specified ID and name.
     * Default status is "Pending" and no user is assigned.
     * 
     * @param id   Unique identifier for this task
     * @param name The name/title of the task
     */
    public Task(int id, String name) {
        this.id = id;
        this.name = name;
        this.status = "Pending"; // All new tasks start as Pending
        this.assignedUser = null;
        this.dependencies = new ArrayList<>();
    }

    /**
     * Adds a dependency to this task.
     * The specified task must be completed before this task can start.
     * Duplicate dependencies are ignored.
     * 
     * @param taskId The ID of the task this task depends on
     */
    public void addDependency(int taskId) {
        if (!dependencies.contains(taskId)) {
            dependencies.add(taskId);
        }
    }

    /**
     * Assigns this task to a user.
     * 
     * @param user The user to assign this task to
     */
    public void assignTo(User user) {
        this.assignedUser = user;
    }

    /**
     * Updates the status of this task.
     * 
     * @param status The new status ("Pending", "In Progress", or "Completed")
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Gets the name of this task.
     * 
     * @return The task name string
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the current status of this task.
     * 
     * @return The status string
     */
    public String getStatus() {
        return status;
    }

    /**
     * Gets the user this task is assigned to.
     * 
     * @return The assigned User, or null if unassigned
     */
    public User getAssignedUser() {
        return assignedUser;
    }

    /**
     * Gets the unique identifier of this task.
     * 
     * @return The task ID
     */
    public int getId() {
        return id;
    }

    /**
     * Gets the list of task IDs this task depends on.
     * 
     * @return List of dependency task IDs
     */
    public List<Integer> getDependencies() {
        return dependencies;
    }

    /**
     * Returns a string representation of this task.
     * 
     * @return A formatted string showing task details
     */
    @Override
    public String toString() {
        String userStr = (assignedUser != null) ? assignedUser.getUsername() : "Not Assigned";
        return String.format("[ID: %d] %-15s | Status: %-10s | Assigned To: %-10s | Dependent On IDs: %s",
                id, name, status, userStr, dependencies.toString());
    }
}