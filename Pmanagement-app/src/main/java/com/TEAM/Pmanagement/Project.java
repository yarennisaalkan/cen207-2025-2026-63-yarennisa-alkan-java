/**
 * @file Project.java
 * @brief Project entity class.
 */
package com.TEAM.Pmanagement;

import java.io.Serializable;

/**
 * Represents a project in the project management system.
 * A project contains multiple tasks and has a unique identifier.
 * Uses DoublyLinkedList for efficient task management.
 * 
 * @author TEAM
 * @version 1.0
 * @since 2025
 * @see Task
 * @see DoublyLinkedList
 */
public class Project implements Serializable {
    /** Serialization version UID for binary file compatibility */
    private static final long serialVersionUID = 1L;

    /** Unique identifier for this project */
    private int id;

    /** The name of this project */
    private String projectName;

    /** A brief description of this project */
    private String description;

    /**
     * List of tasks belonging to this project, stored in a custom DoublyLinkedList
     */
    private DoublyLinkedList<Task> tasks;

    /**
     * Constructs a new Project with the specified details.
     * Initializes an empty task list.
     * 
     * @param id          Unique identifier for this project
     * @param projectName The name of the project
     * @param description A brief description of the project
     */
    public Project(int id, String projectName, String description) {
        this.id = id;
        this.projectName = projectName;
        this.description = description;
        // Initialize tasks as an empty doubly linked list
        this.tasks = new DoublyLinkedList<>();
    }

    /**
     * Adds a task to this project.
     * 
     * @param t The task to be added
     */
    public void addTask(Task t) {
        tasks.add(t);
    }

    /**
     * Gets all tasks belonging to this project.
     * 
     * @return DoublyLinkedList containing all tasks
     */
    public DoublyLinkedList<Task> getTasks() {
        return tasks;
    }

    /**
     * Gets the name of this project.
     * 
     * @return The project name string
     */
    public String getProjectName() {
        return projectName;
    }

    /**
     * Gets the unique identifier of this project.
     * 
     * @return The project ID
     */
    public int getId() {
        return id;
    }

    /**
     * Gets the description of this project.
     * 
     * @return The project description string
     */
    public String getDescription() {
        return description;
    }

    /**
     * Returns a string representation of this project.
     * 
     * @return A formatted string showing project details
     */
    @Override
    public String toString() {
        return "PROJECT [" + id + "]: " + projectName + " - " + description + " (Task Count: " + tasks.size() + ")";
    }
}