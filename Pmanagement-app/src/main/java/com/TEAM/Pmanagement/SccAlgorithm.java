package com.TEAM.Pmanagement;

import java.util.*;

/**
 * Tarjan's Algorithm kullanarak SCC (Strongly Connected Components) bulur.
 * Projedeki dongusel bagimliliklari (Deadlock) tespit etmek icin kullanilir.
 */
public class SccAlgorithm {

    private int V; // Toplam gorev sayisi
    private int time;
    private List<List<Integer>> graph; // Bagimlilik haritasi (Graph)
    private int[] disc; // Kesif zamanlari
    private int[] low;  // En dusuk baglanti degerleri
    private boolean[] stackMember; // Yiginda mi?
    private Stack<Integer> st;
    
    // Sonuclari burada tutacagiz (Dongulerin listesi)
    private List<List<Integer>> foundCycles;

    // Harita: Task ID -> Index (0, 1, 2...) cevirmek icin
    private Map<Integer, Integer> idToIndex;
    private Map<Integer, Integer> indexToId;

    public SccAlgorithm() {
        // Bos yapici metot
    }

    /**
     * Gorev listesini alir ve icindeki donguleri bulur.
     * @param tasks Bizim DoublyLinkedList icindeki gorevler
     * @return Dongu olusturan gorev gruplarinin listesi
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

        // 1. Hazirlik: Listeleri ve Haritalari olustur
        for (int i = 0; i < size; i++) {
            graph.add(new ArrayList<>());
            disc[i] = -1;
            low[i] = -1;
            stackMember[i] = false;
        }

        // 2. ID Eslestirmesi Yap (Task ID -> 0,1,2... sirali index)
        int index = 0;
        for (Task t : tasks) {
            idToIndex.put(t.getId(), index);
            indexToId.put(index, t.getId());
            index++;
        }

        // 3. Grafigi (Bagimliliklari) Olustur
        for (Task t : tasks) {
            int u = idToIndex.get(t.getId()); // Kaynak gorev indexi
            
            for (Integer depId : t.getDependencies()) {
                if (idToIndex.containsKey(depId)) {
                    int v = idToIndex.get(depId); // Hedef gorev indexi
                    graph.get(u).add(v);
                }
            }
        }

        // 4. Tarjan Algoritmasini Calistir
        for (int i = 0; i < V; i++) {
            if (disc[i] == -1) {
                SCCUtil(i);
            }
        }

        return foundCycles;
    }

    // Tarjan'in meşhur özyinelemeli (recursive) fonksiyonu
    private void SCCUtil(int u) {
        disc[u] = time;
        low[u] = time;
        time++;
        st.push(u);
        stackMember[u] = true;

        for (int v : graph.get(u)) {
            if (disc[v] == -1) {
                SCCUtil(v);
                low[u] = Math.min(low[u], low[v]);
            } else if (stackMember[v]) {
                low[u] = Math.min(low[u], disc[v]);
            }
        }

        // SCC bulundu mu? (Kendi basina bir kok dugum mu?)
        int w = -1;
        if (low[u] == disc[u]) {
            List<Integer> component = new ArrayList<>();
            while (w != u) {
                w = st.pop();
                component.add(indexToId.get(w)); // Index'i tekrar Task ID'ye cevir
                stackMember[w] = false;
            }
            
            // Eger grupta 1'den fazla eleman varsa veya kendine bagliysa dongudur
            if (component.size() > 1 || (component.size() == 1 && hasSelfLoop(u))) {
                foundCycles.add(component);
            }
        }
    }
    
    // Kendine bagimlilik var mi kontrolu (A -> A)
    private boolean hasSelfLoop(int u) {
        for (int v : graph.get(u)) {
            if (v == u) return true;
        }
        return false;
    }
}