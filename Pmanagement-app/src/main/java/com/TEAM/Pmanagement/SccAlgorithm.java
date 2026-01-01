/**
 * @file SccAlgorithm.java
 * @brief SCC Algorithm implementation.
 */
package com.TEAM.Pmanagement;

import java.util.*;

/**
 * Strongly Connected Components (SCC) detection using Tarjan's Algorithm.
 * Used to detect circular dependencies (deadlocks) in task dependencies.
 * A cycle exists when task A depends on task B, which depends on task C, 
 * which depends back on task A.
 * 
 * @author TEAM
 * @version 1.0
 * @since 2025
 * @see Task
 * @see DoublyLinkedList
 */
public class SccAlgorithm {

    /** Total number of tasks in the graph */
    private int V;
    
    /** Discovery time counter for DFS traversal */
    private int time;
    
    /** Adjacency list representation of the dependency graph */
    private List<List<Integer>> graph;
    
    /** Discovery times for each node during DFS */
    private int[] disc;
    
    /** Lowest discovery time reachable from subtree */
    private int[] low;
    
    /** Tracks whether a node is currently on the stack */
    private boolean[] stackMember;
    
    /** Stack used during DFS traversal */
    private Stack<Integer> st;
    
    /** List of detected cycles (each cycle is a list of task IDs) */
    private List<List<Integer>> foundCycles;

    /** Maps task IDs to sequential indices (0, 1, 2...) */
    private Map<Integer, Integer> idToIndex;
    
    /** Maps sequential indices back to task IDs */
    private Map<Integer, Integer> indexToId;

    /**
     * Default constructor.
     * Initializes an empty SCC finder.
     */
    public SccAlgorithm() {
        // Empty constructor - initialization done in findCycles
    }

    /**
     * Finds all cycles (circular dependencies) in the given task list.
     * Uses Tarjan's algorithm to detect strongly connected components.
     * 
     * @param tasks The list of tasks to analyze for cycles
     * @return List of cycles, where each cycle is a list of task IDs involved
     */
    public List<List<Integer>> findCycles(DoublyLinkedList<Task> tasks) {
        this.foundCycles = new ArrayList<>();
        this.st = new Stack<>();
        this.time = 0;
        this.idToIndex = new HashMap<>();
        this.indexToId = new HashMap<>();
        
        int size = tasks.size();
        this.V = size;
        this.disc = new int[size];
        this.low = new int[size];
        this.stackMember = new boolean[size];
        this.graph = new ArrayList<>();

        // 1. Initialize arrays and lists
        for (int i = 0; i < size; i++) {
            graph.add(new ArrayList<>());
            disc[i] = -1;
            low[i] = -1;
            stackMember[i] = false;
        }

        // 2. Create ID to index mappings
        int index = 0;
        for (Task t : tasks) {
            idToIndex.put(t.getId(), index);
            indexToId.put(index, t.getId());
            index++;
        }

        // 3. Build the dependency graph
        for (Task t : tasks) {
            int u = idToIndex.get(t.getId());
            
            for (Integer depId : t.getDependencies()) {
                if (idToIndex.containsKey(depId)) {
                    int v = idToIndex.get(depId);
                    graph.get(u).add(v);
                }
            }
        }

        // 4. Run Tarjan's algorithm on all unvisited nodes
        for (int i = 0; i < V; i++) {
            if (disc[i] == -1) {
                SCCUtil(i);
            }
        }

        return foundCycles;
    }

    /**
     * Recursive utility function for Tarjan's SCC algorithm.
     * Performs DFS and identifies strongly connected components.
     * 
     * @param u The current node being visited
     */
    private void SCCUtil(int u) {
        disc[u] = time;
        low[u] = time;
        time++;
        st.push(u);
        stackMember[u] = true;

        // Visit all neighbors
        for (int v : graph.get(u)) {
            if (disc[v] == -1) {
                SCCUtil(v);
                low[u] = Math.min(low[u], low[v]);
            } else if (stackMember[v]) {
                low[u] = Math.min(low[u], disc[v]);
            }
        }

        // Check if u is a root node of an SCC
        int w = -1;
        if (low[u] == disc[u]) {
            List<Integer> component = new ArrayList<>();
            while (w != u) {
                w = st.pop();
                component.add(indexToId.get(w));
                stackMember[w] = false;
            }
            
            // Only add as cycle if more than one element or has self-loop
            if (component.size() > 1 || (component.size() == 1 && hasSelfLoop(u))) {
                foundCycles.add(component);
            }
        }
    }
    
    /**
     * Checks if a node has a self-loop (depends on itself).
     * 
     * @param u The node to check
     * @return true if the node has an edge pointing to itself
     */
    private boolean hasSelfLoop(int u) {
        for (int v : graph.get(u)) {
            if (v == u) return true;
        }
        return false;
    }
}