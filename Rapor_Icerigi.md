# Homework and Report Template Content

Please copy and paste the following sections into your **Homework and Report Template.docx** file.

---

## 1. Student Information (Öğrenci Bilgileri)

| Name Surname (Adı Soyadı) | Student ID (Öğrenci No) | Email (E-posta) |
|---|---|---|
| Yaren Nisa ALKAN | 231401025 | yarennisa_alkan23@erdogan.edu.tr |
| Muhammed Emin ŞEKER | 231401029 | muhammedemin_seker23@erdogan.edu.tr |
| Ahmet Eren YÜKSEL | 231401036 | ahmeteren_yuksel23@erdogan.edu.tr |
| Habibe KOL | 231401050 | habibe_kol23@erdogan.edu.tr |

**Course (Ders):** CEN 207 - Data Structures
**Semester (Dönem):** Spring 2025-2026
**Department (Bölüm):** Computer Engineering (Bilgisayar Mühendisliği)

---

## 2. Project Title (Proje Başlığı)

**Simple Project Management Tool**
*(Basit Proje Yönetim Aracı)*

---

## 3. Project Description / Abstract (Proje Özeti)

This project is a console-based Project Management Application developed using Java and Maven. It is designed to help teams efficiently create projects, assign tasks, track progress, and analyze task dependencies. The application demonstrates the practical application of advanced data structures and algorithms learned in the Data Structures course.

Key capabilities include:
*   **User Management:** Secure login and registration system with role-based access (Admin, Developer, Guest).
*   **Project & Task Tracking:** Creating projects, adding tasks, and managing their status (Pending, In Progress, Completed).
*   **Dependency Analysis:** Defining dependencies between tasks and automatically detecting circular dependencies (deadlocks) using Tarjan's SCC Algorithm.
*   **Advanced Features:** Utilizing Huffman Coding for data compression and KMP Algorithm for fast text searching within projects.

*(Bu proje, Java ve Maven kullanılarak geliştirilmiş konsol tabanlı bir Proje Yönetim Uygulamasıdır. Ekiplerin projeler oluşturmasına, görevler atamasına, ilerlemeyi takip etmesine ve görev bağımlılıklarını analiz etmesine yardımcı olmak için tasarlanmıştır. Uygulama, Veri Yapıları dersinde öğrenilen gelişmiş veri yapıları ve algoritmaların pratik uygulamasını göstermektedir.*

*Temel yetenekler şunları içerir:*
*   ***Kullanıcı Yönetimi:** Rol tabanlı erişime (Yönetici, Geliştirici, Misafir) sahip güvenli giriş ve kayıt sistemi.*
*   ***Proje ve Görev Takibi:** Projeler oluşturma, görevler ekleme ve durumlarını (Beklemede, Devam Ediyor, Tamamlandı) yönetme.*
*   ***Bağımlılık Analizi:** Görevler arasındaki bağımlılıkları tanımlama ve Tarjan'ın SCC Algoritmasını kullanarak döngüsel bağımlılıkları (kilitlenmeleri) otomatik olarak algılama.*
*   ***Gelişmiş Özellikler:** Veri sıkıştırma için Huffman Kodlaması ve projeler içinde hızlı metin arama için KMP Algoritması kullanımı.)*

---

## 4. Features & Functionalities (Özellikler ve İşlevler)

1.  **Authentication System (Kimlik Doğrulama Sistemi):**
    *   Secure user registration and login.
    *   Guest mode for limited access.
2.  **Project Management (Proje Yönetimi):**
    *   Create, list, and delete projects.
    *   Add tasks to projects with descriptions and statuses.
3.  **Task Dependencies (Görev Bağımlılıkları):**
    *   Link tasks to ensure correct execution order.
    *   Visualize dependencies using Graph structures.
4.  **Algorithmic Analysis (Algoritmik Analiz):**
    *   **Deadlock Detection:** Identifies cycles in task dependencies using Strongly Connected Components (SCC).
    *   **Search:** High-performance search using Knuth-Morris-Pratt (KMP) algorithm.
    *   **Compression:** Efficient data storage simulation using Huffman Coding.
    *   **Traversal:** Analyze task graphs using BFS (Breadth-First Search) and DFS (Depth-First Search).

---

## 5. Technologies & Data Structures Used (Kullanılan Teknolojiler ve Veri Yapıları)

**Programming Language:** Java 8+
**Build Tool:** Apache Maven
**Testing:** JUnit 4, JaCoCo (Coverage)
**Documentation:** Doxygen

**Key Data Structures:**
*   **Doubly Linked List:** Used for storing lists of tasks and users.
*   **Hash Table:** Used for fast O(1) user lookups during login.
*   **Heap (Priority Queue):** Used for managing task priorities.
*   **B-Tree:** Used for indexing and organizing projects.
*   **Sparse Matrix:** Efficiently represents the graph of task dependencies.
*   **Stack & Queue:** Fundamental structures used in graph traversals (BFS/DFS).
