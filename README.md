# Simple Project Management Tool

A console-based project management application built with Java and Maven. This tool allows teams to create projects, assign tasks, track progress, and analyze task dependencies using advanced data structures and algorithms.

## 📋 Project Information


<<<<<<< Updated upstream
The application is designed as a **console-based Java program** and focuses on core project management functionality using basic Java concepts.
=======
=======

| Course       | CEN 207 - Data Structures        |
|--------------|----------------------------------|
| Semester     | Spring 2025-2026                 |
| University   | Recep Tayyip Erdoğan University  |
| Department   | Computer Engineering             |


## 👥 Team Members

| Name | Student ID | Email |
|------|------------|-------|
| Yaren Nisa ALKAN | 231401025 | yarennisa_alkan23@erdogan.edu.tr |
| Muhammed Emin ŞEKER | 231401029 | muhammedemin_seker23@erdogan.edu.tr |
| Ahmet Eren YÜKSEL | 231401036 | ahmeteren_yuksel23@erdogan.edu.tr |
| Habibe KOL | 231401050 | habibe_kol23@erdogan.edu.tr |

## 🚀 Features

### Core Functionality
- **Project Management**: Create, list, and manage multiple projects
- **Task Management**: Add tasks to projects, update status (Pending/In Progress/Completed)
- **Task Dependencies**: Define dependencies between tasks
- **Progress Tracking**: View progress timeline and Gantt-style visualization
- **Reporting**: Generate detailed project reports

### User Management
- **Authentication System**: Login/Register functionality with role-based access
- **Guest Mode**: Limited access for unauthenticated users
- **Role-Based Access**: Admin, Developer, and Guest roles

### Advanced Algorithms
- **SCC Algorithm (Tarjan's)**: Detect circular dependencies (deadlocks) in task graphs
- **KMP Algorithm**: Fast pattern matching for project/task search
- **Huffman Coding**: Data compression for task information
- **BFS/DFS Traversal**: Graph traversal for dependency analysis

### Data Structures
- **Doubly Linked List**: Efficient task storage and manipulation
- **Hash Table**: Fast user lookup operations
- **Heap (Priority Queue)**: Task prioritization
- **B-Tree**: Indexed project storage
- **Sparse Matrix**: Dependency matrix representation
- **Stack & Queue**: Various traversal operations

## 🛠️ Technologies

- **Language**: Java 8+
- **Build Tool**: Apache Maven
- **Testing**: JUnit 4
- **Logging**: SLF4J with Logback
- **Code Coverage**: JaCoCo
- **Documentation**: Doxygen with Coverxygen

## 📊 Test Coverage


| Metric | Badge |
|--------|-------|
| Combined Coverage | ![All](assets/badge_combined.svg) |
| Branch Coverage | ![Branch Coverage](assets/badge_branchcoverage.svg) |
| Line Coverage | ![Line Coverage](assets/badge_linecoverage.svg) |
| Method Coverage | ![Method Coverage](assets/badge_methodcoverage.svg) |

## 🔧 Installation & Setup

### Prerequisites
- Java JDK 8 or higher
- Apache Maven 3.6+
- (Optional) Eclipse IDE

### Quick Start

1. **Clone the repository**
   ```bash
   git clone https://github.com/your-repo/pmanagement-app.git
   cd pmanagement-app
   ```

2. **Build the project**
   ```bash
   cd Pmanagement-app
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn exec:java -Dexec.mainClass="com.TEAM.Pmanagement.PmanagementApp"
   ```

   Or use the provided batch file:
   ```bash
   ./8-run-app.bat
   ```

### Using Batch Scripts

| Script | Description |
|--------|-------------|
| `7-build-app.bat` | Build project and generate coverage reports |
| `8-run-app.bat` | Run the application |
| `9-run-webpage.bat` | Open documentation webpage |

## 📁 Project Structure

```
Pmanagement-app/
├── src/
│   ├── main/java/com/TEAM/Pmanagement/
│   │   ├── PmanagementApp.java      # Application entry point
│   │   ├── Pmanagement.java         # Main menu and UI logic
│   │   ├── ProjectManager.java      # Business logic layer
│   │   ├── Project.java             # Project entity
│   │   ├── Task.java                # Task entity
│   │   ├── User.java                # User entity
│   │   ├── LoginSystem.java         # Authentication
│   │   ├── SccAlgorithm.java        # Circular dependency detection
│   │   ├── KmpAlgorithm.java        # Pattern matching search
│   │   ├── HuffmanCoding.java       # Data compression
│   │   ├── BfsAndDfs.java           # Graph traversal
│   │   ├── DoublyLinkedList.java    # Custom linked list
│   │   ├── HashTable.java           # Hash-based storage
│   │   ├── Heap.java                # Priority queue
│   │   ├── BTree.java               # Balanced tree
│   │   ├── SparseMatrix.java        # Sparse matrix operations
│   │   ├── StackAndQueue.java       # Stack/Queue implementations
│   │   ├── FileOperations.java      # Persistence layer
│   │   └── Node.java                # Generic node
│   └── test/java/com/TEAM/Pmanagement/
│       └── *Test.java               # Unit tests
├── pom.xml                          # Maven configuration
└── target/                          # Build output
```

## 🎮 Usage

### Main Menu Options

```
╔════════════════════════════════════════════════════╗
║         SIMPLE PROJECT MANAGEMENT TOOL             ║
╠════════════════════════════════════════════════════╣
║  1. User Authentication                            ║
║  2. Project Setup                                  ║
║  3. Task Assignment                                ║
║  4. Progress Tracking                              ║
║  5. Reporting                                      ║
║  0. Exit                                           ║
╚════════════════════════════════════════════════════╝
```

### Example Workflow

1. **Login** with default admin credentials or register new user
2. **Create a project** with name and description
3. **Add tasks** to the project
4. **Define dependencies** between tasks
5. **Analyze** project for circular dependencies
6. **Track progress** and generate reports

## 🧪 Running Tests

```bash
# Run all tests
mvn test

# Run with coverage report
mvn test jacoco:report

# View coverage report
open Pmanagement-app/target/site/jacoco/index.html
```

## 📚 Documentation

Generate Doxygen documentation:
```bash
doxygen Doxyfile
```

The documentation will be generated in the `docs/` directory.

##  License

This project is licensed under the GNU General Public License v3.0 - see the [LICENSE](LICENSE) file for details.

## 🙏 Acknowledgments

- Course Instructor: Asst. Prof. Dr. Uğur CORUH
- Recep Tayyip Erdoğan University, Computer Engineering Department
>>>>>>> Stashed changes
=======
>>>>>>> main

## 👥 Team Members

| Name | Student ID | Email |
|------|------------|-------|
| Yaren Nisa ALKAN | 231401025 | yarennisa_alkan23@erdogan.edu.tr |
| Muhammed Emin ŞEKER | 231401029 | muhammedemin_seker23@erdogan.edu.tr |
| Ahmet Eren YÜKSEL | 231401036 | ahmeteren_yuksel23@erdogan.edu.tr |
| Habibe KOL | 231401050 | habibe_kol23@erdogan.edu.tr |

## 🚀 Features

### Core Functionality
- **Project Management**: Create, list, and manage multiple projects
- **Task Management**: Add tasks to projects, update status (Pending/In Progress/Completed)
- **Task Dependencies**: Define dependencies between tasks
- **Progress Tracking**: View progress timeline and Gantt-style visualization
- **Reporting**: Generate detailed project reports

### User Management
- **Authentication System**: Login/Register functionality with role-based access
- **Guest Mode**: Limited access for unauthenticated users
- **Role-Based Access**: Admin, Developer, and Guest roles

### Advanced Algorithms
- **SCC Algorithm (Tarjan's)**: Detect circular dependencies (deadlocks) in task graphs
- **KMP Algorithm**: Fast pattern matching for project/task search
- **Huffman Coding**: Data compression for task information
- **BFS/DFS Traversal**: Graph traversal for dependency analysis

### Data Structures
- **Doubly Linked List**: Efficient task storage and manipulation
- **Hash Table**: Fast user lookup operations
- **Heap (Priority Queue)**: Task prioritization
- **B-Tree**: Indexed project storage
- **Sparse Matrix**: Dependency matrix representation
- **Stack & Queue**: Various traversal operations

## 🛠️ Technologies

- **Language**: Java 8+
- **Build Tool**: Apache Maven
- **Testing**: JUnit 4
- **Logging**: SLF4J with Logback
- **Code Coverage**: JaCoCo
- **Documentation**: Doxygen with Coverxygen

## 📊 Test Coverage


| Metric | Badge |
|--------|-------|
| Combined Coverage | ![All](assets/badge_combined.svg) |
| Branch Coverage | ![Branch Coverage](assets/badge_branchcoverage.svg) |
| Line Coverage | ![Line Coverage](assets/badge_linecoverage.svg) |
| Method Coverage | ![Method Coverage](assets/badge_methodcoverage.svg) |

## 🔧 Installation & Setup

### Prerequisites
- Java JDK 8 or higher
- Apache Maven 3.6+
- (Optional) Eclipse IDE

### Quick Start

1. **Clone the repository**
   ```bash
   git clone https://github.com/your-repo/pmanagement-app.git
   cd pmanagement-app
   ```

2. **Build the project**
   ```bash
   cd Pmanagement-app
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn exec:java -Dexec.mainClass="com.TEAM.Pmanagement.PmanagementApp"
   ```

   Or use the provided batch file:
   ```bash
   ./8-run-app.bat
   ```

### Using Batch Scripts

| Script | Description |
|--------|-------------|
| `7-build-app.bat` | Build project and generate coverage reports |
| `8-run-app.bat` | Run the application |
| `9-run-webpage.bat` | Open documentation webpage |

## 📁 Project Structure

```
Pmanagement-app/
├── src/
│   ├── main/java/com/TEAM/Pmanagement/
│   │   ├── PmanagementApp.java      # Application entry point
│   │   ├── Pmanagement.java         # Main menu and UI logic
│   │   ├── ProjectManager.java      # Business logic layer
│   │   ├── Project.java             # Project entity
│   │   ├── Task.java                # Task entity
│   │   ├── User.java                # User entity
│   │   ├── LoginSystem.java         # Authentication
│   │   ├── SccAlgorithm.java        # Circular dependency detection
│   │   ├── KmpAlgorithm.java        # Pattern matching search
│   │   ├── HuffmanCoding.java       # Data compression
│   │   ├── BfsAndDfs.java           # Graph traversal
│   │   ├── DoublyLinkedList.java    # Custom linked list
│   │   ├── HashTable.java           # Hash-based storage
│   │   ├── Heap.java                # Priority queue
│   │   ├── BTree.java               # Balanced tree
│   │   ├── SparseMatrix.java        # Sparse matrix operations
│   │   ├── StackAndQueue.java       # Stack/Queue implementations
│   │   ├── FileOperations.java      # Persistence layer
│   │   └── Node.java                # Generic node
│   └── test/java/com/TEAM/Pmanagement/
│       └── *Test.java               # Unit tests
├── pom.xml                          # Maven configuration
└── target/                          # Build output
```

## 🎮 Usage

### Main Menu Options

```
╔════════════════════════════════════════════════════╗
║         SIMPLE PROJECT MANAGEMENT TOOL             ║
╠════════════════════════════════════════════════════╣
║  1. User Authentication                            ║
║  2. Project Setup                                  ║
║  3. Task Assignment                                ║
║  4. Progress Tracking                              ║
║  5. Reporting                                      ║
║  0. Exit                                           ║
╚════════════════════════════════════════════════════╝
```

### Example Workflow

1. **Login** with default admin credentials or register new user
2. **Create a project** with name and description
3. **Add tasks** to the project
4. **Define dependencies** between tasks
5. **Analyze** project for circular dependencies
6. **Track progress** and generate reports

## 🧪 Running Tests

```bash
# Run all tests
mvn test

# Run with coverage report
mvn test jacoco:report

# View coverage report
open Pmanagement-app/target/site/jacoco/index.html
```

## 📚 Documentation

Generate Doxygen documentation:
```bash
doxygen Doxyfile
```

The documentation will be generated in the `docs/` directory.

## 📄 License

This project is licensed under the GNU General Public License v3.0 - see the [LICENSE](LICENSE) file for details.

## 🙏 Acknowledgments

- Course Instructor: Asst. Prof. Dr. Uğur CORUH
- Recep Tayyip Erdoğan University, Computer Engineering Department

---

*Developed as part of CEN 207 - Data Structures course project, Spring 2025-2026*
