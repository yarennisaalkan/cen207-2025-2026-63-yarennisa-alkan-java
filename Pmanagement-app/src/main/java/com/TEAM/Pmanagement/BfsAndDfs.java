package com.TEAM.Pmanagement;

import java.io.Serializable;
import java.util.*;

/**
 * Graf uzerinde BFS (Breadth-First Search) ve DFS (Depth-First Search) algoritmalari.
 * Proje bagimliliklarini analiz etmek ve gorev siralama icin kullanilir.
 */
public class BfsAndDfs implements Serializable {
    private static final long serialVersionUID = 1L;
    
    // Graf yapisi: Her dugum icin komsu listesi
    private Map<Integer, List<Integer>> adjacencyList;
    private int vertexCount;
    
    /**
     * Bos graf olusturur
     */
    public BfsAndDfs() {
        this.adjacencyList = new HashMap<>();
        this.vertexCount = 0;
    }
    
    /**
     * Graf'a dugum ekler
     * @param vertex Eklenecek dugum
     */
    public void addVertex(int vertex) {
        if (!adjacencyList.containsKey(vertex)) {
            adjacencyList.put(vertex, new ArrayList<>());
            vertexCount++;
        }
    }
    
    /**
     * Iki dugum arasinda yonlu kenar ekler
     * @param from Kaynak dugum
     * @param to Hedef dugum
     */
    public void addEdge(int from, int to) {
        addVertex(from);
        addVertex(to);
        adjacencyList.get(from).add(to);
    }
    
    /**
     * Iki dugum arasinda yonsuz kenar ekler
     * @param v1 Birinci dugum
     * @param v2 Ikinci dugum
     */
    public void addUndirectedEdge(int v1, int v2) {
        addVertex(v1);
        addVertex(v2);
        adjacencyList.get(v1).add(v2);
        adjacencyList.get(v2).add(v1);
    }
    
    /**
     * BFS (Genislik Oncelikli Arama) - En kisa yol bulma
     * @param start Baslangic dugumu
     * @return Ziyaret sirasi listesi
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
     * DFS (Derinlik Oncelikli Arama) - Iteratif versiyon
     * @param start Baslangic dugumu
     * @return Ziyaret sirasi listesi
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
                
                // Komşuları ters sırada ekle (doğru sıralama için)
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
     * DFS (Derinlik Oncelikli Arama) - Recursive versiyon
     * @param start Baslangic dugumu
     * @return Ziyaret sirasi listesi
     */
    public List<Integer> dfsRecursive(int start) {
        List<Integer> visited = new ArrayList<>();
        Set<Integer> visitedSet = new HashSet<>();
        
        if (adjacencyList.containsKey(start)) {
            dfsHelper(start, visitedSet, visited);
        }
        
        return visited;
    }
    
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
     * Iki dugum arasinda yol var mi kontrol eder (BFS ile)
     * @param from Baslangic dugumu
     * @param to Hedef dugum
     * @return true eger yol varsa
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
     * Iki dugum arasindaki en kisa yolu bulur (BFS ile)
     * @param from Baslangic dugumu
     * @param to Hedef dugum
     * @return Yol listesi (bos liste eger yol yoksa)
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
     * Topolojik siralama (DAG icin) - Gorev bagimliliklari icin
     * @return Topolojik sirali dugum listesi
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
     * Graf'ta dongu var mi kontrol eder (DFS ile)
     * @return true eger dongu varsa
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
     * Baglanti sayisini (seviye sayisini) hesaplar - BFS ile
     * @param start Baslangic dugumu
     * @param end Hedef dugum
     * @return Seviye sayisi (-1 eger yol yoksa)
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
     * Tum bagli bilesenleri bulur (Yonsuz graf icin)
     * @return Bagli bilesen listeleri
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
     * Dugum sayisini dondurur
     * @return Dugum sayisi
     */
    public int getVertexCount() {
        return vertexCount;
    }
    
    /**
     * Kenar sayisini dondurur
     * @return Kenar sayisi
     */
    public int getEdgeCount() {
        int count = 0;
        for (List<Integer> neighbors : adjacencyList.values()) {
            count += neighbors.size();
        }
        return count;
    }
    
    /**
     * Bir dugumun komsularini dondurur
     * @param vertex Dugum
     * @return Komsu listesi
     */
    public List<Integer> getNeighbors(int vertex) {
        if (adjacencyList.containsKey(vertex)) {
            return new ArrayList<>(adjacencyList.get(vertex));
        }
        return new ArrayList<>();
    }
    
    /**
     * Graf'i temizler
     */
    public void clear() {
        adjacencyList.clear();
        vertexCount = 0;
    }
    
    /**
     * Dugum var mi kontrol eder
     * @param vertex Kontrol edilecek dugum
     * @return true eger dugum varsa
     */
    public boolean containsVertex(int vertex) {
        return adjacencyList.containsKey(vertex);
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Graf (").append(vertexCount).append(" dugum):\n");
        for (Map.Entry<Integer, List<Integer>> entry : adjacencyList.entrySet()) {
            sb.append("  ").append(entry.getKey()).append(" -> ").append(entry.getValue()).append("\n");
        }
        return sb.toString();
    }
}
