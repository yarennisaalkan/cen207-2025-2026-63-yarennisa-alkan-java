/**
 * @file BfsAndDfs.java
 * @brief BFS and DFS graph algorithm implementations.
 */
package com.TEAM.Pmanagement;

import java.io.Serializable;
import java.util.*;

/**
 * BFS (Breadth-First Search) and DFS (Depth-First Search) algorithms on graphs.
 * Used to analyze project dependencies and task ordering.
 */
public class BfsAndDfs implements Serializable {
    /** Serial version UID. */
    private static final long serialVersionUID = 1L;
    
    /** Graph structure: Adjacency list for each vertex */
    private Map<Integer, List<Integer>> adjacencyList;
    
    /** Number of vertices in the graph */
    private int vertexCount;
    
    /**
     * Creates empty graph.
     * Initializes an empty adjacency list.
     */
    public BfsAndDfs() {
        this.adjacencyList = new HashMap<>();
        this.vertexCount = 0;
    }
    
    /**
     * Adds vertex to graph
     * @param vertex Vertex to add
     */
    public void addVertex(int vertex) {
        if (!adjacencyList.containsKey(vertex)) {
            adjacencyList.put(vertex, new ArrayList<>());
            vertexCount++;
        }
    }
    
    /**
     * Adds directed edge between two vertices
     * @param from Source vertex
     * @param to Target vertex
     */
    public void addEdge(int from, int to) {
        addVertex(from);
        addVertex(to);
        adjacencyList.get(from).add(to);
    }
    
    /**
     * Adds undirected edge between two vertices
     * @param v1 First vertex
     * @param v2 Second vertex
     */
    public void addUndirectedEdge(int v1, int v2) {
        addVertex(v1);
        addVertex(v2);
        adjacencyList.get(v1).add(v2);
        adjacencyList.get(v2).add(v1);
    }
    
    /**
     * BFS (Breadth-First Search) - Shortest path finding
     * @param start Starting vertex
     * @return List of visited vertices in order
     */
    public List<Integer> bfs(int start) {
        List<Integer> visited = new ArrayList<>();
        
        if (!adjacencyList.containsKey(start)) {
            return visited;
        }
        
        Set<Integer> visitedSet = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();
        
        queue.add(start);
        visitedSet.add(start);
        
        while (!queue.isEmpty()) {
            int current = queue.poll();
            visited.add(current);
            
            for (int neighbor : adjacencyList.get(current)) {
                if (!visitedSet.contains(neighbor)) {
                    visitedSet.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        
        return visited;
    }
    
    /**
     * DFS (Depth-First Search) - Iterative version
     * @param start Starting vertex
     * @return List of visited vertices in order
     */
    public List<Integer> dfs(int start) {
        List<Integer> visited = new ArrayList<>();
        
        if (!adjacencyList.containsKey(start)) {
            return visited;
        }
        
        Set<Integer> visitedSet = new HashSet<>();
        Stack<Integer> stack = new Stack<>();
        
        stack.push(start);
        
        while (!stack.isEmpty()) {
            int current = stack.pop();
            
            if (!visitedSet.contains(current)) {
                visitedSet.add(current);
                visited.add(current);
                
                // Add neighbors in reverse order (for correct ordering)
                List<Integer> neighbors = adjacencyList.get(current);
                for (int i = neighbors.size() - 1; i >= 0; i--) {
                    if (!visitedSet.contains(neighbors.get(i))) {
                        stack.push(neighbors.get(i));
                    }
                }
            }
        }
        
        return visited;
    }
    
    /**
     * DFS (Depth-First Search) - Recursive version
     * @param start Starting vertex
     * @return List of visited vertices in order
     */
    public List<Integer> dfsRecursive(int start) {
        List<Integer> visited = new ArrayList<>();
        Set<Integer> visitedSet = new HashSet<>();
        
        if (adjacencyList.containsKey(start)) {
            dfsHelper(start, visitedSet, visited);
        }
        
        return visited;
    }
    
    /**
     * Recursive helper for DFS traversal.
     * 
     * @param vertex Current vertex being visited
     * @param visitedSet Set of visited vertices
     * @param visited List of vertices in visit order
     */
    private void dfsHelper(int vertex, Set<Integer> visitedSet, List<Integer> visited) {
        visitedSet.add(vertex);
        visited.add(vertex);
        
        for (int neighbor : adjacencyList.get(vertex)) {
            if (!visitedSet.contains(neighbor)) {
                dfsHelper(neighbor, visitedSet, visited);
            }
        }
    }
    
    /**
     * Checks if there is a path between two vertices (using BFS)
     * @param from Starting vertex
     * @param to Target vertex
     * @return true if path exists
     */
    public boolean hasPath(int from, int to) {
        if (!adjacencyList.containsKey(from) || !adjacencyList.containsKey(to)) {
            return false;
        }
        
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();
        
        queue.add(from);
        visited.add(from);
        
        while (!queue.isEmpty()) {
            int current = queue.poll();
            
            if (current == to) {
                return true;
            }
            
            for (int neighbor : adjacencyList.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        
        return false;
    }
    
    /**
     * Finds shortest path between two vertices (using BFS)
     * @param from Starting vertex
     * @param to Target vertex
     * @return Path list (empty list if no path exists)
     */
    public List<Integer> shortestPath(int from, int to) {
        List<Integer> path = new ArrayList<>();
        
        if (!adjacencyList.containsKey(from) || !adjacencyList.containsKey(to)) {
            return path;
        }
        
        Map<Integer, Integer> parent = new HashMap<>();
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();
        
        queue.add(from);
        visited.add(from);
        parent.put(from, null);
        
        boolean found = false;
        
        while (!queue.isEmpty() && !found) {
            int current = queue.poll();
            
            if (current == to) {
                found = true;
                break;
            }
            
            for (int neighbor : adjacencyList.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    parent.put(neighbor, current);
                    queue.add(neighbor);
                }
            }
        }
        
        if (found) {
            Integer current = to;
            while (current != null) {
                path.add(0, current);
                current = parent.get(current);
            }
        }
        
        return path;
    }
    
    /**
     * Topological sorting (for DAG) - For task dependencies
     * @return Topologically sorted vertex list
     */
    public List<Integer> topologicalSort() {
        List<Integer> result = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();
        Stack<Integer> stack = new Stack<>();
        
        for (int vertex : adjacencyList.keySet()) {
            if (!visited.contains(vertex)) {
                topologicalSortHelper(vertex, visited, stack);
            }
        }
        
        while (!stack.isEmpty()) {
            result.add(stack.pop());
        }
        
        return result;
    }
    
    /**
     * Recursive helper for topological sort.
     * 
     * @param vertex Current vertex
     * @param visited Set of visited vertices
     * @param stack Stack to store sorted order
     */
    private void topologicalSortHelper(int vertex, Set<Integer> visited, Stack<Integer> stack) {
        visited.add(vertex);
        
        for (int neighbor : adjacencyList.get(vertex)) {
            if (!visited.contains(neighbor)) {
                topologicalSortHelper(neighbor, visited, stack);
            }
        }
        
        stack.push(vertex);
    }
    
    /**
     * Checks if graph has cycle (using DFS)
     * @return true if cycle exists
     */
    public boolean hasCycle() {
        Set<Integer> visited = new HashSet<>();
        Set<Integer> recursionStack = new HashSet<>();
        
        for (int vertex : adjacencyList.keySet()) {
            if (hasCycleHelper(vertex, visited, recursionStack)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Recursive helper for cycle detection.
     * 
     * @param vertex Current vertex
     * @param visited Set of visited vertices
     * @param recursionStack Stack to track current path
     * @return true if cycle is found
     */
    private boolean hasCycleHelper(int vertex, Set<Integer> visited, Set<Integer> recursionStack) {
        if (recursionStack.contains(vertex)) {
            return true;
        }
        
        if (visited.contains(vertex)) {
            return false;
        }
        
        visited.add(vertex);
        recursionStack.add(vertex);
        
        for (int neighbor : adjacencyList.get(vertex)) {
            if (hasCycleHelper(neighbor, visited, recursionStack)) {
                return true;
            }
        }
        
        recursionStack.remove(vertex);
        return false;
    }
    
    /**
     * Calculates connection count (level count) - using BFS
     * @param start Starting vertex
     * @param end Target vertex
     * @return Level count (-1 if no path exists)
     */
    public int getLevel(int start, int end) {
        if (!adjacencyList.containsKey(start) || !adjacencyList.containsKey(end)) {
            return -1;
        }
        
        if (start == end) {
            return 0;
        }
        
        Map<Integer, Integer> level = new HashMap<>();
        Queue<Integer> queue = new LinkedList<>();
        
        queue.add(start);
        level.put(start, 0);
        
        while (!queue.isEmpty()) {
            int current = queue.poll();
            
            for (int neighbor : adjacencyList.get(current)) {
                if (!level.containsKey(neighbor)) {
                    level.put(neighbor, level.get(current) + 1);
                    
                    if (neighbor == end) {
                        return level.get(neighbor);
                    }
                    
                    queue.add(neighbor);
                }
            }
        }
        
        return -1;
    }
    
    /**
     * Finds all connected components (for undirected graph)
     * @return Connected component lists
     */
    public List<List<Integer>> getConnectedComponents() {
        List<List<Integer>> components = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();
        
        for (int vertex : adjacencyList.keySet()) {
            if (!visited.contains(vertex)) {
                List<Integer> component = new ArrayList<>();
                bfsComponent(vertex, visited, component);
                components.add(component);
            }
        }
        
        return components;
    }
    
    /**
     * BFS helper for finding connected components.
     * 
     * @param start Starting vertex
     * @param visited Set of visited vertices
     * @param component List to store component vertices
     */
    private void bfsComponent(int start, Set<Integer> visited, List<Integer> component) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(start);
        visited.add(start);
        
        while (!queue.isEmpty()) {
            int current = queue.poll();
            component.add(current);
            
            for (int neighbor : adjacencyList.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
    }
    
    /**
     * Returns vertex count
     * @return Vertex count
     */
    public int getVertexCount() {
        return vertexCount;
    }
    
    /**
     * Returns edge count
     * @return Edge count
     */
    public int getEdgeCount() {
        int count = 0;
        for (List<Integer> neighbors : adjacencyList.values()) {
            count += neighbors.size();
        }
        return count;
    }
    
    /**
     * Returns neighbors of a vertex
     * @param vertex Vertex
     * @return Neighbor list
     */
    public List<Integer> getNeighbors(int vertex) {
        if (adjacencyList.containsKey(vertex)) {
            return new ArrayList<>(adjacencyList.get(vertex));
        }
        return new ArrayList<>();
    }
    
    /**
     * Clears graph
     */
    public void clear() {
        adjacencyList.clear();
        vertexCount = 0;
    }
    
    /**
     * Checks if vertex exists
     * @param vertex Vertex to check
     * @return true if vertex exists
     */
    public boolean containsVertex(int vertex) {
        return adjacencyList.containsKey(vertex);
    }
    
    /**
     * Returns string representation of the graph.
     * @return String representation.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Graph (").append(vertexCount).append(" vertices):\n");
        for (Map.Entry<Integer, List<Integer>> entry : adjacencyList.entrySet()) {
            sb.append("  ").append(entry.getKey()).append(" -> ").append(entry.getValue()).append("\n");
        }
        return sb.toString();
    }
}
