# 🏫 School Management System — Java OOP

A console-based **School Management System** built in Java, demonstrating core Object-Oriented Programming principles including encapsulation, inheritance, polymorphism, and abstraction.

---

## 📋 Table of Contents

- [About](#about)
- [Features](#features)
- [OOP Concepts Used](#oop-concepts-used)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
- [How to Run](#how-to-run)
- [Diagrams](#diagrams)
- [License](#license)

---

## About

This project is a Java-based School Management System designed as an academic exercise in Object-Oriented Programming. It models real-world school entities such as students, teachers, and courses, and provides functionality to manage and interact with them through a structured class hierarchy.

---

## Features

- Manage **students** — add, view, and organize student records
- Manage **teachers** — track teacher assignments and details
- Manage **courses** — associate courses with students and teachers
- Menu-driven console interface for easy navigation
- Demonstrates clean OOP design with reusable, modular classes

---

## OOP Concepts Used

| Concept | Application |
|---|---|
| **Encapsulation** | Private fields with getters/setters in entity classes |
| **Inheritance** | Shared base class for common person attributes |
| **Polymorphism** | Overridden methods for different entity types |
| **Abstraction** | Abstract classes / interfaces defining contracts |

---

## Project Structure

```
School-Manangement-System-Java-OOP/
├── Diagrams/               # UML and design diagrams
├── SMS/
│   └── SMS/
│       └── src/
│           └── sms/        # Java source files
│               ├── SMS.java            # Main entry point
│               ├── Student.java        # Student entity
│               ├── Teacher.java        # Teacher entity
│               ├── Course.java         # Course entity
│               └── ...                 # Supporting classes
└── LICENSE
```

---

## Getting Started

### Prerequisites

- **Java JDK 8** or higher
- An IDE such as [NetBeans](https://netbeans.apache.org/), [IntelliJ IDEA](https://www.jetbrains.com/idea/), or [Eclipse](https://www.eclipse.org/) — or just the command line

### Clone the Repository

```bash
git clone https://github.com/ZGreatEvil/School-Manangement-System-Java-OOP.git
cd School-Manangement-System-Java-OOP
```

---

## How to Run

### Using an IDE (Recommended)

1. Open your IDE and import the project from the `SMS/SMS` folder.
2. Locate `SMS.java` as the main class.
3. Build and run the project.

### Using the Command Line

```bash
cd SMS/SMS/src
javac sms/*.java
java sms.SMS
```

---

## Diagrams

UML and design diagrams are available in the [`Diagrams/`](./Diagrams) folder. These include class diagrams illustrating the relationships between entities in the system.

---

## License

This project is licensed under the [MIT License](./LICENSE).

---

> Built as an OOP practice project. Feel free to fork, explore, and extend it!
