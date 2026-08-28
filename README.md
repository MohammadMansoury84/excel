<h1 align="center">
📊 JavaFX Excel Application
</h1>

<h3 align="center">
A Desktop Spreadsheet Application Built with Java and JavaFX
</h3>

<p align="center">
A custom Excel-like desktop application developed using Java, JavaFX, MVC architecture,
and self-implemented data structures.
</p>

<p align="center">
<img src="screenshots/banner.png" width="850">
</p>

---

## 📌 Overview

Excel Application is a desktop spreadsheet program developed with Java and JavaFX.

The project aims to demonstrate object-oriented programming concepts, GUI development,
MVC architecture, and fundamental data structure implementation by creating a functional
spreadsheet environment.

Users can create and edit cells, manage spreadsheet data, and perform calculations
through an interactive graphical interface.

---

## ✨ Features

### 🧮 Spreadsheet Management

- Create and edit spreadsheet cells
- Support different cell types
- Store and manage cell values
- Dynamic grid-based interface
- Spreadsheet-style user experience

### 🔢 Formula Evaluation

- Evaluate mathematical expressions
- Process formulas entered into cells
- Handle calculation logic separately from the user interface

### 📂 Custom Data Structures

This project implements several data structures manually:

- Custom Linked List
- Custom Stack
- Custom Queue

These structures are used for managing internal application data.

### 🎨 JavaFX User Interface

- Interactive desktop GUI
- FXML-based layouts
- MVC architecture separation
- Controller-based event handling

---

## 🏗️ Architecture

The application follows the MVC (Model-View-Controller) design pattern.

```
Model
 ├── Cell
 ├── CellType
 ├── Grid
 ├── LinkedList
 ├── Stack
 └── Queue

View
 ├── FXML layouts
 └── JavaFX UI components

Controller
 ├── GridController
 └── FormulaEvaluator
```

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Main programming language |
| JavaFX | Desktop graphical interface |
| FXML | UI design |
| Maven | Dependency management and build system |
| MVC | Software architecture pattern |

---

## 📁 Project Structure

```
excel/
│
├── src/main/java/
│   └── org/example/excel/
│
│       ├── Controller/
│       │   ├── FormulaEvaluator.java
│       │   └── GridController.java
│       │
│       ├── Model/
│       │   ├── Cell.java
│       │   ├── CellType.java
│       │   ├── Grid.java
│       │   ├── LinkedList.java
│       │   ├── Queue.java
│       │   └── Stack.java
│       │
│       ├── View/
│       │   ├── GridPageController.java
│       │   └── mainPageController.java
│       │
│       └── HelloApplication.java
│
└── src/main/resources/
    └── FXML files
```

---

## ▶️ Running the Project

### Requirements

- Java JDK 17 or newer
- Maven
- JavaFX SDK

### Run with Maven

```bash
mvn clean javafx:run
```

---

## 🎯 Learning Objectives

This project demonstrates:

- Object-Oriented Programming (OOP)
- Encapsulation and abstraction
- MVC architecture
- GUI application development
- Custom implementation of data structures
- Event-driven programming
- Software organization principles

---

## 👨‍💻 Author

Developed as a Java programming and software engineering project.
