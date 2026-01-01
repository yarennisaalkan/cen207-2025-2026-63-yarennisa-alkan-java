# Algoritma Kullanım Dokümantasyonu

## 1. Double Linked List - Kullanıcı ve Görev Yönetimi

**Nerede:**
- `DoublyLinkedList<T>` - Kullanıcı ve görev depolama
- Dosya: ```1:588:Pmanagement-app/src/main/java/com/TEAM/Pmanagement/DoublyLinkedList.java```
- Kullanım: `Project.getTasks()` ile görev listesi, `ProjectManager` içinde proje yönetimi

**Neden:**
- O(1) ekleme/silme işlemleri (başa/sona)
- Çift yönlü gezinme desteği
- Esnek veri yönetimi
- Dinamik boyutlandırma

**Veri Yapısı:**
```java
public class Node<T> {
    T data;
    Node<T> prev;  // Önceki node referansı
    Node<T> next;  // Sonraki node referansı
}
```

**Kullanım:**
```java
// Projeye görev ekleme - Project.java:56-58
Project project = new Project(1, "Proje Adı", "Açıklama");
Task task = new Task(1, "Görev Adı");
project.addTask(task);  // DoublyLinkedList.add() kullanır

// Görevleri listeleme - ProjectManager.java:161-165
DoublyLinkedList<Task> tasks = project.getTasks();
for (Task t : tasks) {
    System.out.println(t.getName());
}
```

---

## 2. XOR Linked List - Proje Depolama

**Nerede:**
- `DoublyLinkedList.XORLinkedList<E>` - Bellek verimli proje depolama
- Dosya: ```470:753:Pmanagement-app/src/main/java/com/TEAM/Pmanagement/DoublyLinkedList.java```
- Kullanım: Proje depolama için bellek tasarrufu

**Neden:**
- %50 bellek tasarrufu (tek pointer ile çift yönlü gezinme)
- O(n) gezinme karmaşıklığı
- Bellek sınırlı ortamlar için ideal
- Java'da index tabanlı simülasyon

**Veri Yapısı:**
```java
private static class XORNode<E> {
    E data;
    int xorPtr;  // Önceki ve sonraki index'lerin XOR'u
    int prev;    // Önceki node index
    int next;    // Sonraki node index
}
```

**XOR Pointer Mantığı:**
```java
// Yeni node ekleme
tailNode.next = newIndex;
tailNode.xorPtr = tailNode.prev ^ newIndex;  // XOR ile pointer

// Gezinme
int nextIndex = current.prev ^ current.xorPtr;
```

**Kullanım:**
```java
DoublyLinkedList.XORLinkedList<Project> projects = 
    new DoublyLinkedList.XORLinkedList<>();
projects.add(new Project(1, "Proje", "Açıklama"));
Project p = projects.get(0);
```

---

## 3. Sparse Matrix - Proje-Görev İlişkileri

**Nerede:**
- `SparseMatrix.TaskAssignmentMatrix` - Görev-kullanıcı atama matrisi
- Dosya: ```1:531:Pmanagement-app/src/main/java/com/TEAM/Pmanagement/SparseMatrix.java```
- Kullanım: Görev-kullanıcı atama yönetimi, proje-görev ilişkileri

**Neden:**
- O(k) karmaşıklığı (k = mevcut ilişkiler)
- Seyrek matrislerde bellek tasarrufu
- Sadece sıfır olmayan değerleri saklar
- Matris boyutu büyük olsa bile verimli

**Veri Yapısı:**
```java
public class SparseMatrix<T> {
    private Map<Long, T> elements;  // (row * cols + col) -> value
    private int rows, cols;
    private T defaultValue;
}
```

**Index Hesaplama:**
```java
private long getIndex(int row, int col) {
    return (long) row * cols + col;  // 2D -> 1D dönüşüm
}
```

**Kullanım:**
```java
SparseMatrix.TaskAssignmentMatrix matrix = 
    new SparseMatrix.TaskAssignmentMatrix(100, 50);

// Görev atama
matrix.assignTask(taskId, userId);

// Atama kontrolü
boolean assigned = matrix.isAssigned(taskId, userId);
```

---

## 4. Stack - Undo/Redo İşlemleri

**Nerede:**
- `StackAndQueue.Stack<E>` ve `StackAndQueue.UndoRedoManager<E>`
- Dosya: ```1:514:Pmanagement-app/src/main/java/com/TEAM/Pmanagement/StackAndQueue.java```
- Kullanım: Proje yönetimi işlemlerinin geri alınması

**Neden:**
- O(1) push/pop işlemleri
- LIFO (Last In First Out) mantığı
- İşlem geçmişi yönetimi
- İki stack ile undo/redo desteği

**Veri Yapısı:**
```java
public static class Stack<E> {
    private StackNode<E> top;  // En üstteki element
    private int size;
}
```

**Undo/Redo Mantığı:**
```java
public static class UndoRedoManager<E> {
    private Stack<E> undoStack;  // Geri alınabilir işlemler
    private Stack<E> redoStack;  // Yeniden yapılabilir işlemler
}
```

**Kullanım:**
```java
StackAndQueue.UndoRedoManager<String> manager = 
    new StackAndQueue.UndoRedoManager<>();

// İşlem kaydetme
manager.recordAction("createProject");

// Geri alma
String action = manager.undo();

// Yeniden yapma
String redoAction = manager.redo();
```

---

## 5. Queue - Görev Zamanlama

**Nerede:**
- `StackAndQueue.Queue<E>` ve `StackAndQueue.TaskScheduler`
- Dosya: ```167:514:Pmanagement-app/src/main/java/com/TEAM/Pmanagement/StackAndQueue.java```
- Kullanım: FIFO görev zamanlama ve işleme

**Neden:**
- O(1) enqueue/dequeue işlemleri
- FIFO (First In First Out) sıralama
- Adil görev dağıtımı
- Sıraya göre işlem garantisi

**Veri Yapısı:**
```java
public static class Queue<E> {
    private QueueNode<E> front;  // İlk element
    private QueueNode<E> rear;   // Son element
    private int size;
}
```

**Task Scheduler:**
```java
public static class TaskScheduler {
    private Queue<Task> taskQueue;        // Bekleyen görevler
    private Queue<Task> completedTasks;   // Tamamlanan görevler
}
```

**Kullanım:**
```java
StackAndQueue.TaskScheduler scheduler = 
    new StackAndQueue.TaskScheduler();

// Görev ekleme
scheduler.scheduleTask(new Task(1, "Görev 1"));

// Görev işleme
Task task = scheduler.processNextTask();

// Bekleyen görev sayısı
int pending = scheduler.pendingCount();
```

---

## 6. Min Heap - Öncelikli Görev Yönetimi

**Nerede:**
- `Heap.PriorityTaskManager` - Öncelik bazlı görev yönetimi
- Dosya: ```1:436:Pmanagement-app/src/main/java/com/TEAM/Pmanagement/Heap.java```
- Kullanım: Yüksek öncelikli görevlerin önce işlenmesi

**Neden:**
- O(log n) insert/extract işlemleri
- En yüksek öncelikli görev root'ta
- Dinamik öncelik yönetimi
- Öncelik sırası garantisi

**Veri Yapısı:**
```java
public static class PriorityTaskManager {
    private List<PriorityTask> heap;  // Min-heap array
    
    private static class PriorityTask {
        Task task;
        int priority;  // Düşük değer = yüksek öncelik
    }
}
```

**Heapify İşlemleri:**
```java
// Yukarı heapify (ekleme sonrası)
private void heapifyUp(int index) {
    while (index > 0) {
        int parent = (index - 1) / 2;
        if (heap.get(index).compareTo(heap.get(parent)) < 0) {
            swap(index, parent);
            index = parent;
        }
    }
}

// Aşağı heapify (silme sonrası)
private void heapifyDown(int index) {
    // En küçük child ile karşılaştır ve yer değiştir
}
```

**Kullanım:**
```java
Heap.PriorityTaskManager manager = 
    new Heap.PriorityTaskManager();

// Öncelikli görev ekleme (1 = en yüksek)
manager.addTask(task1, 1);
manager.addTask(task2, 2);
manager.addTask(task3, 1);

// En yüksek öncelikli görevi al
Task highest = manager.getHighestPriorityTask();
```

---

## 7. BFS/DFS - Proje Bağımlılık Analizi

**Nerede:**
- `BfsAndDfs` - Graf algoritmaları
- Dosya: ```1:296:Pmanagement-app/src/main/java/com/TEAM/Pmanagement/BfsAndDfs.java```
- Kullanım: Proje bağımlılıklarının analizi, `Pmanagement.java:1071-1078` içinde kullanım

**Neden:**
- O(V+E) karmaşıklığı (V=vertex, E=edge)
- Bağımlılık graflarının analizi
- En kısa yol bulma (BFS)
- Topolojik sıralama (DFS)

**Veri Yapısı:**
```java
public class BfsAndDfs {
    private Map<Integer, List<Integer>> adjacencyList;  // Graf yapısı
    private int vertexCount;
}
```

**BFS Algoritması:**
```java
public List<Integer> bfs(int start) {
    Queue<Integer> queue = new LinkedList<>();
    Set<Integer> visited = new HashSet<>();
    
    queue.add(start);
    visited.add(start);
    
    while (!queue.isEmpty()) {
        int current = queue.poll();
        // İşlemler...
        for (int neighbor : adjacencyList.get(current)) {
            if (!visited.contains(neighbor)) {
                visited.add(neighbor);
                queue.add(neighbor);
            }
        }
    }
}
```

**DFS Algoritması:**
```java
public List<Integer> dfs(int start) {
    Stack<Integer> stack = new Stack<>();
    Set<Integer> visited = new HashSet<>();
    
    stack.push(start);
    while (!stack.isEmpty()) {
        int current = stack.pop();
        if (!visited.contains(current)) {
            visited.add(current);
            // Komşuları stack'e ekle
        }
    }
}
```

**Kullanım:**
```java
// Pmanagement.java:1071-1078 - Bağımlılık analizi
BfsAndDfs graph = new BfsAndDfs();
for (Task t : p.getTasks()) {
    for (Integer depId : t.getDependencies()) {
        graph.addEdge(t.getId(), depId);  // Graf oluşturma
    }
}

// Bağımlılık analizi
List<Integer> dependencies = graph.bfs(taskId);

// En kısa yol bulma
List<Integer> path = graph.shortestPath(fromTaskId, toTaskId);

// Topolojik sıralama (görev sırası)
List<Integer> sortedTasks = graph.topologicalSort();
```

---

## 8. Hash Table - Kullanıcı Doğrulama

**Nerede:**
- `HashTable<K, V>` - Kullanıcı arama ve doğrulama
- Dosya: ```1:614:Pmanagement-app/src/main/java/com/TEAM/Pmanagement/HashTable.java```
- Kullanım: Hızlı kullanıcı arama ve login işlemleri

**Neden:**
- O(1) ortalama arama karmaşıklığı
- Kullanıcı adına göre hızlı erişim
- Chaining ile çakışma çözümü
- Dinamik boyutlandırma (load factor 0.75)

**Veri Yapısı:**
```java
public class HashTable<K, V> {
    private List<Entry<K, V>>[] buckets;  // Bucket array
    private int capacity;
    private int size;
    
    private static class Entry<K, V> {
        K key;
        V value;
    }
}
```

**Hash Fonksiyonu:**
```java
// HashTable.java:87-92
private int hash(K key) {
    if (key == null) {
        return 0;
    }
    return Math.abs(key.hashCode()) % capacity;  // Modulo hash
}
```

**Chaining ile Çakışma Çözümü:**
```java
// HashTable.java:130-145
public V get(K key) {
    if (key == null) {
        return null;
    }
    
    int index = hash(key);
    List<Entry<K, V>> bucket = buckets[index];
    
    // Bucket içinde linear search
    for (Entry<K, V> entry : bucket) {
        if (entry.key.equals(key)) {
            return entry.value;
        }
    }
    return null;
}
```

**Kullanım:**
```java
// Hash table ile kullanıcı doğrulama
HashTable<String, User> userTable = new HashTable<>(101);

// Kullanıcı ekleme
userTable.put("username", new User("username", "password", "Manager"));

// Login sırasında hızlı arama - O(1) ortalama
User user = userTable.get("username");
if (user != null && user.getPassword().equals(inputPassword)) {
    // Login başarılı
}
```

---

## 9. SCC Algorithm - Strongly Connected Components (Deadlock Detection)

**Nerede:**
- `SccAlgorithm` - Tarjan's Algorithm ile döngü tespiti
- Dosya: ```1:172:Pmanagement-app/src/main/java/com/TEAM/Pmanagement/SccAlgorithm.java```
- Kullanım: `ProjectManager.analyzeProjectHealth()` ile deadlock tespiti, `Pmanagement.java:790-830` içinde kullanım

**Neden:**
- Dairesel bağımlılıkları (deadlock) tespit eder
- Tarjan's algoritması ile O(V+E) karmaşıklığı
- Görev bağımlılık graflarında cycle bulma
- Proje sağlık analizi için kritik

**Veri Yapısı:**
```java
public class SccAlgorithm {
    private List<List<Integer>> graph;  // Adjacency list
    private int[] disc;                  // Discovery time
    private int[] low;                   // Lowest reachable discovery time
    private boolean[] stackMember;       // Stack'te olup olmadığı
    private Stack<Integer> st;           // DFS stack
}
```

**Tarjan's Algorithm:**
```java
// SccAlgorithm.java:126-158
private void SCCUtil(int u) {
    disc[u] = time;
    low[u] = time;
    time++;
    st.push(u);
    stackMember[u] = true;
    
    // Komşuları ziyaret et
    for (int v : graph.get(u)) {
        if (disc[v] == -1) {
            SCCUtil(v);
            low[u] = Math.min(low[u], low[v]);
        } else if (stackMember[v]) {
            low[u] = Math.min(low[u], disc[v]);
        }
    }
    
    // Root node kontrolü (cycle tespiti)
    if (low[u] == disc[u]) {
        // Strongly Connected Component bulundu
    }
}
```

**Kullanım:**
```java
// ProjectManager.java:205-233 - Deadlock analizi
SccAlgorithm scc = new SccAlgorithm();
List<List<Integer>> cycles = scc.findCycles(p.getTasks());

if (cycles.isEmpty()) {
    System.out.println("[OK] PROJECT HEALTHY - No deadlocks!");
} else {
    System.out.println("[!] WARNING: DEADLOCK DETECTED!");
    for (List<Integer> cycle : cycles) {
        System.out.println("Deadlocked Tasks: " + cycle);
    }
}
```

---

## 10. KMP Algorithm - Metin Desen Arama

**Nerede:**
- `KmpAlgorithm` - Knuth-Morris-Pratt string searching
- Dosya: ```1:382:Pmanagement-app/src/main/java/com/TEAM/Pmanagement/KmpAlgorithm.java```
- Kullanım: `Pmanagement.java:821-855` içinde proje arama, hızlı metin arama

**Neden:**
- O(n + m) zaman karmaşıklığı (n=text, m=pattern)
- Naive O(n*m) yerine optimize edilmiş
- LPS (Longest Proper Prefix Suffix) array ile backtrack'i önler
- Büyük metinlerde verimli arama

**LPS Array Hesaplama:**
```java
// KmpAlgorithm.java:35-63
public int[] computeLPSArray(String pattern) {
    int m = pattern.length();
    int[] lps = new int[m];
    lps[0] = 0;
    int len = 0;  // Önceki en uzun prefix-suffix uzunluğu
    
    int i = 1;
    while (i < m) {
        if (pattern.charAt(i) == pattern.charAt(len)) {
            len++;
            lps[i] = len;
            i++;
        } else {
            if (len != 0) {
                len = lps[len - 1];  // Backtrack
            } else {
                lps[i] = 0;
                i++;
            }
        }
    }
    return lps;
}
```

**KMP Arama:**
```java
// KmpAlgorithm.java:72-111
public List<Integer> search(String text, String pattern) {
    int[] lps = computeLPSArray(pattern);
    int i = 0;  // text index
    int j = 0;  // pattern index
    
    while (i < text.length()) {
        if (pattern.charAt(j) == text.charAt(i)) {
            i++;
            j++;
        }
        
        if (j == pattern.length()) {
            // Eşleşme bulundu
            result.add(i - j);
            j = lps[j - 1];  // LPS kullanarak devam et
        } else if (i < text.length() && pattern.charAt(j) != text.charAt(i)) {
            if (j != 0) {
                j = lps[j - 1];  // Backtrack
            } else {
                i++;
            }
        }
    }
}
```

**Kullanım:**
```java
// Pmanagement.java:835-841 - Proje arama
KmpAlgorithm kmp = new KmpAlgorithm();
List<Project> results = kmp.searchProjects(projectList, searchTerm);

// Metin içinde arama
List<Integer> indices = kmp.search("Hello World", "World");
boolean found = kmp.contains("Project Management", "Manage");
```

---

## 11. Huffman Coding - Metin Sıkıştırma

**Nerede:**
- `HuffmanCoding` - Lossless data compression
- Dosya: ```1:508:Pmanagement-app/src/main/java/com/TEAM/Pmanagement/HuffmanCoding.java```
- Kullanım: `Pmanagement.java:1099-1132` içinde veri sıkıştırma, proje verilerinin optimizasyonu

**Neden:**
- Lossless (kayıpsız) sıkıştırma
- Karakter frekanslarına göre optimal kodlama
- Sık kullanılan karakterlere kısa kodlar
- Proje verilerinde bellek tasarrufu

**Huffman Tree Oluşturma:**
```java
// HuffmanCoding.java:157-182
public HuffmanNode buildHuffmanTree(Map<Character, Integer> frequency) {
    PriorityQueue<HuffmanNode> pq = new PriorityQueue<>();
    
    // Her karakter için leaf node oluştur
    for (Map.Entry<Character, Integer> entry : frequency.entrySet()) {
        pq.add(new HuffmanNode(entry.getKey(), entry.getValue()));
    }
    
    // İki en düşük frekanslı node'u birleştir
    while (pq.size() > 1) {
        HuffmanNode left = pq.poll();
        HuffmanNode right = pq.poll();
        HuffmanNode parent = new HuffmanNode(
            left.frequency + right.frequency, left, right);
        pq.add(parent);
    }
    
    return pq.poll();  // Root node
}
```

**Kod Oluşturma:**
```java
// HuffmanCoding.java:205-220
private void generateCodesHelper(HuffmanNode node, String code) {
    if (node.isLeaf()) {
        huffmanCodes.put(node.character, code);
        reverseHuffmanCodes.put(code, node.character);
        return;
    }
    
    generateCodesHelper(node.left, code + "0");   // Sol = 0
    generateCodesHelper(node.right, code + "1");  // Sağ = 1
}
```

**Sıkıştırma/Çözme:**
```java
// HuffmanCoding.java:229-282
public String compress(String text) {
    Map<Character, Integer> frequency = calculateFrequency(text);
    buildHuffmanTree(frequency);
    generateCodes(root);
    
    StringBuilder compressed = new StringBuilder();
    for (char c : text.toCharArray()) {
        compressed.append(huffmanCodes.get(c));
    }
    return compressed.toString();
}

public String decompress(String compressed) {
    HuffmanNode current = root;
    StringBuilder decompressed = new StringBuilder();
    
    for (char bit : compressed.toCharArray()) {
        current = (bit == '0') ? current.left : current.right;
        
        if (current.isLeaf()) {
            decompressed.append(current.character);
            current = root;
        }
    }
    return decompressed.toString();
}
```

**Kullanım:**
```java
// Pmanagement.java:1113-1115
HuffmanCoding huffman = new HuffmanCoding();
String compressed = huffman.compress(text);
String decompressed = huffman.decompress(compressed);
double ratio = huffman.getCompressionRatio(text, compressed);
```

---

## 12. B+ Tree - Dosya İndeksleme

**Nerede:**
- `BTree<K, V>` - B+ Tree implementation
- Dosya: ```1:564:Pmanagement-app/src/main/java/com/TEAM/Pmanagement/BTree.java```
- Kullanım: Dosya indeksleme, veritabanı operasyonları, sıralı veri yönetimi

**Neden:**
- O(log n) arama, ekleme, silme
- Dengeli ağaç yapısı (balanced tree)
- Leaf node'lar arası bağlantı ile range query desteği
- Büyük veri setleri için optimize

**Veri Yapısı:**
```java
public static class BTreeNode<K, V> {
    List<K> keys;                        // Anahtarlar
    List<V> values;                      // Değerler (sadece leaf'lerde)
    List<BTreeNode<K, V>> children;      // Çocuk node'lar
    BTreeNode<K, V> next;                // Sonraki leaf (range query için)
    boolean isLeaf;                      // Leaf node mu?
}
```

**Leaf Split İşlemi:**
```java
// BTree.java:321-351
private void splitLeaf(BTreeNode<K, V> leaf) {
    int mid = leaf.keys.size() / 2;
    BTreeNode<K, V> newLeaf = new BTreeNode<>(true);
    
    // Sağ yarıyı yeni leaf'e taşı
    newLeaf.keys.addAll(leaf.keys.subList(mid, leaf.keys.size()));
    newLeaf.values.addAll(leaf.values.subList(mid, leaf.values.size()));
    
    // Leaf bağlantılarını güncelle
    newLeaf.next = leaf.next;
    leaf.next = newLeaf;
    
    // Orta key'i parent'a yükselt
    K promoteKey = newLeaf.keys.get(0);
    if (leaf == root) {
        // Yeni root oluştur
        BTreeNode<K, V> newRoot = new BTreeNode<>(false);
        newRoot.keys.add(promoteKey);
        newRoot.children.add(leaf);
        newRoot.children.add(newLeaf);
        root = newRoot;
    }
}
```

**Range Query:**
```java
// BTree.java:207-230
public List<V> rangeSearch(K startKey, K endKey) {
    List<V> result = new ArrayList<>();
    BTreeNode<K, V> leafNode = findLeafNode(startKey);
    
    // Leaf node'lar arası gezinti
    while (leafNode != null) {
        for (int i = 0; i < leafNode.keys.size(); i++) {
            K currentKey = leafNode.keys.get(i);
            if (currentKey.compareTo(startKey) >= 0 && 
                currentKey.compareTo(endKey) <= 0) {
                result.add(leafNode.values.get(i));
            }
            if (currentKey.compareTo(endKey) > 0) {
                return result;
            }
        }
        leafNode = leafNode.next;  // Sonraki leaf'e geç
    }
    return result;
}
```

**Kullanım:**
```java
// B+ Tree ile dosya indeksleme
BTree<String, Integer> index = new BTree<>(4);  // Order = 4

// Anahtar-değer ekleme
index.insert("project1", 101);
index.insert("project2", 102);
index.insert("project3", 103);

// Arama
Integer value = index.search("project1");

// Range query
List<Integer> values = index.rangeSearch("project1", "project3");
```

---

## 13. File Operations - Hash Tabanlı Dosya İndeksleme

**Nerede:**
- `FileOperations` - Çeşitli hash tabanlı dosya indeksleme yöntemleri
- Dosya: ```1:799:Pmanagement-app/src/main/java/com/TEAM/Pmanagement/FileOperations.java```
- Kullanım: Hızlı dosya arama, çakışma çözümü teknikleri

**Neden:**
- Farklı hash çakışma çözümü stratejileri
- Dosya arama performansını artırır
- Bellek verimli indeksleme
- Büyük dosya setlerinde hızlı erişim

### 13.1. Progressive Overflow

**Nerede:**
- `FileOperations.FileIndex` - Progressive overflow method
- Dosya: ```359:500:Pmanagement-app/src/main/java/com/TEAM/Pmanagement/FileOperations.java```

**Neden:**
- Primary area ve overflow area ayrımı
- Çakışmalar overflow area'da saklanır
- Basit ve anlaşılır yapı

**Veri Yapısı:**
```java
public static class FileIndex {
    private String[] primaryArea;    // Ana depolama alanı
    private String[] overflowArea;   // Taşma alanı
    private int primarySize;
    private int overflowSize;
}
```

**Kullanım:**
```java
FileOperations.FileIndex index = new FileOperations.FileIndex(100, 50);

// Anahtar ekleme
index.insert("filename1.txt");

// Arama
int pos = index.search("filename1.txt");
```

### 13.2. Linear Quotient Hashing

**Nerede:**
- `FileOperations.LinearQuotientIndex` - Linear quotient method
- Dosya: ```502:646:Pmanagement-app/src/main/java/com/TEAM/Pmanagement/FileOperations.java```

**Neden:**
- Hash'in bölümü (quotient) step size olarak kullanılır
- Çakışmalarda daha iyi dağılım
- Primary clustering'i azaltır

**Quotient Hesaplama:**
```java
// FileOperations.java:569-572
private int quotient(String key) {
    int q = Math.abs(key.hashCode()) / size;
    return q == 0 ? 1 : q;  // 0 olamaz
}

// Insert işlemi
public boolean insert(String key) {
    int index = hash(key);
    int step = quotient(key);  // Quotient step size
    
    while (table[index] != null) {
        index = (index + step) % size;  // Quotient kadar ilerle
    }
    table[index] = key;
}
```

**Kullanım:**
```java
FileOperations.LinearQuotientIndex index = 
    new FileOperations.LinearQuotientIndex(101);

index.insert("file1.txt");
int pos = index.search("file1.txt");
```

### 13.3. Brent's Method

**Nerede:**
- `FileOperations.BrentHashIndex` - Brent's optimization method
- Dosya: ```648:789:Pmanagement-app/src/main/java/com/TEAM/Pmanagement/FileOperations.java```

**Neden:**
- Probe uzunluğunu optimize eder
- Mevcut elementleri taşıyarak toplam probe sayısını azaltır
- En iyi ortalama performans

**Brent's Optimizasyonu:**
```java
// FileOperations.java:700-742
public boolean insert(String key) {
    int index = hash(key);
    int step = hash2(key);
    
    if (table[index] == null) {
        table[index] = key;
        return true;
    }
    
    // Brent optimizasyonu: Mevcut elementi taşımak daha mı iyi?
    String existingKey = table[index];
    int existingStep = hash2(existingKey);
    int newPos = (index + step) % size;
    int existingNewPos = (index + existingStep) % size;
    
    // Yeni element için daha iyi pozisyon var mı?
    if (table[newPos] == null) {
        table[newPos] = key;
        return true;
    }
    
    // Mevcut elementi taşımak daha iyi mi?
    if (table[existingNewPos] == null) {
        table[existingNewPos] = existingKey;  // Mevcut elementi taşı
        table[index] = key;                   // Yeni elementi ekle
        return true;
    }
    
    // Normal linear probing
    while (table[newPos] != null) {
        newPos = (newPos + step) % size;
    }
    table[newPos] = key;
}
```

**Kullanım:**
```java
FileOperations.BrentHashIndex index = 
    new FileOperations.BrentHashIndex(100);

index.insert("file1.txt");
int pos = index.search("file1.txt");
```

**Karşılaştırma:**
- **Progressive Overflow:** Basit, overflow area gerekir
- **Linear Quotient:** Orta performans, quotient hesaplama
- **Brent's Method:** En iyi ortalama performans, daha karmaşık

---

## Özet: Algoritma Seçim Gerekçeleri

| Algoritma | Veri Yapısı | Karmaşıklık | Kullanım Amacı |
|-----------|-------------|-------------|----------------|
| Double Linked List | UserNode, TaskNode | O(n) arama, O(1) ekleme | Kullanıcı ve görev yönetimi |
| XOR Linked List | ProjectNode | O(n) gezinme, %50 bellek tasarrufu | Proje depolama |
| Sparse Matrix | SparseMatrixNode | O(k) k=mevcut ilişkiler | Proje-görev ilişkileri |
| Stack | Stack | O(1) push/pop | Undo/Redo işlemleri |
| Queue | Queue | O(1) enqueue/dequeue | Görev zamanlama |
| Min Heap | Heap | O(log n) insert/extract | Öncelikli görev yönetimi |
| BFS/DFS | Graph | O(V+E) | Proje bağımlılık analizi |
| Hash Table | HashTable | O(1) ortalama | Kullanıcı doğrulama |
| SCC Algorithm | SccAlgorithm | O(V+E) | Deadlock tespiti |
| KMP Algorithm | KmpAlgorithm | O(n+m) | Metin desen arama |
| Huffman Coding | HuffmanCoding | O(n log n) | Metin sıkıştırma |
| B+ Tree | BTree | O(log n) | Dosya indeksleme |
| Progressive Overflow | FileIndex | O(1) ortalama | Hash tabanlı dosya indeksleme |
| Linear Quotient | LinearQuotientIndex | O(1) ortalama | Quotient hash ile indeksleme |
| Brent's Method | BrentHashIndex | O(1) ortalama | Optimize hash indeksleme |

**Sonuç:**
Proje, farklı senaryolara uygun veri yapıları ve algoritmalar kullanıyor: bellek tasarrufu (XOR, Huffman), hızlı arama (Hash Table, KMP, B+ Tree), öncelik yönetimi (Heap), bağımlılık analizi (Graph+BFS/DFS+SCC) ve dosya indeksleme (Progressive Overflow, Linear Quotient, Brent's Method). Her algoritma, kullanım amacına uygun olarak seçilmiş ve optimize edilmiştir.
