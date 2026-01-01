package com.TEAM.Pmanagement;

import java.io.Serializable;

/**
 * Generic node class for doubly linked list data structure.
 * This class represents a single node that can hold any type of data.
 * It is designed to be used with DoublyLinkedList for bidirectional traversal.
 * 
 * @param <T> The type of data this node will hold (e.g., Task, Project)
 * @author TEAM
 * @version 1.0
 * @since 2025
 * @see DoublyLinkedList
 */
public class Node<T> implements Serializable {
    /** Serialization version UID for binary file compatibility */
    private static final long serialVersionUID = 1L;

    /** The data stored in this node */
    T data;
    
    /** Reference to the previous node in the list */
    Node<T> prev;
    
    /** Reference to the next node in the list */
    Node<T> next;

    /**
     * Constructs a new node with the specified data.
     * Previous and next references are initialized to null.
     * 
     * @param data The data to be stored in this node
     */
    public Node(T data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}