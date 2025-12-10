package com.TEAM.Pmanagement;

import java.io.Serializable;

public class Project implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String projectName;
    private String description;
    
    // ARTIK OZEL LISTEMIZI KULLANIYORUZ
    private DoublyLinkedList<Task> tasks; 

    public Project(int id, String projectName, String description) {
        this.id = id;
        this.projectName = projectName;
        this.description = description;
        this.tasks = new DoublyLinkedList<>(); 
    }

    public void addTask(Task t) {
        tasks.add(t);
    }

    public DoublyLinkedList<Task> getTasks() {
        return tasks;
    }

    public String getProjectName() { return projectName; }
    public int getId() { return id; }
    public String getDescription() { return description; } // Bunu da ekledim lazim olur

    @Override
    public String toString() {
        return "PROJE [" + id + "]: " + projectName + " - " + description + " (Gorev Sayisi: " + tasks.size() + ")";
    }
}