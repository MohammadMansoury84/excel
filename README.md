<h1 align="center">
📊 Excel Application
</h1>

<h3 align="center">
A Desktop Spreadsheet Application Built with Java and JavaFX
</h3>

<p align="center">
A custom Excel-like desktop application developed using Java, JavaFX,
MVC architecture, and self-implemented data structures.
</p>

<p align="center">
<img src="screenshots/banner.png" width="850">
</p>

<hr>

<h2>📌 Overview</h2>

<p>
Excel Application is a desktop spreadsheet program developed using Java and JavaFX.
The application provides an Excel-like environment where users can create,
edit, and manage spreadsheet data through an interactive graphical interface.
</p>

<p>
The main goal of this project is to demonstrate object-oriented programming,
GUI development, MVC architecture, formula processing, and custom data structure
implementation by creating a functional spreadsheet system.
</p>


<h2>✨ Features</h2>


<h3>📊 Spreadsheet Management</h3>

<p>
The application provides a spreadsheet-style environment for managing
tabular information.
</p>

<ul>
<li>Create and manage spreadsheet grids</li>
<li>Edit individual cells through the graphical interface</li>
<li>Organize data in rows and columns</li>
<li>Store and update cell values dynamically</li>
<li>Provide an Excel-like user experience</li>
</ul>


<h3>📝 Cell Management System</h3>

<p>
Each spreadsheet cell is implemented as an independent object with its own
properties and behavior.
</p>

<ul>
<li>Store different types of cell values</li>
<li>Manage empty and filled cells</li>
<li>Maintain structured spreadsheet data</li>
<li>Support future extension for new cell types</li>
</ul>


<h3>🧮 Formula Calculation Engine</h3>

<p>
The application includes a formula evaluation system that allows users to
perform calculations inside spreadsheet cells.
</p>

<ul>
<li>Process mathematical expressions</li>
<li>Evaluate formulas automatically</li>
<li>Perform arithmetic operations</li>
<li>Separate calculation logic from the user interface</li>
</ul>


<h3>🔢 Custom Data Structures</h3>

<p>
This project implements fundamental data structures manually instead of
only using Java built-in collections.
</p>

<ul>
<li><b>Custom Linked List</b> for dynamic data management</li>
<li><b>Custom Stack</b> for formula processing and expression evaluation</li>
<li><b>Custom Queue</b> for ordered data operations</li>
</ul>


<h3>🎨 JavaFX User Interface</h3>

<ul>
<li>Interactive desktop graphical interface</li>
<li>Spreadsheet-style layout</li>
<li>FXML-based UI design</li>
<li>Event-driven user interactions</li>
<li>Clear separation between UI and application logic</li>
</ul>


<h2>🏗️ Architecture</h2>

<p>
The application follows the MVC (Model-View-Controller) design pattern
to provide a clean separation between data, user interface, and application logic.
</p>

<pre>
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
</pre>


<h2>🛠️ Technologies Used</h2>

<table>
<tr>
<th>Technology</th>
<th>Purpose</th>
</tr>

<tr>
<td>Java</td>
<td>Main programming language</td>
</tr>

<tr>
<td>JavaFX</td>
<td>Desktop graphical interface development</td>
</tr>

<tr>
<td>FXML</td>
<td>User interface layout design</td>
</tr>

<tr>
<td>Maven</td>
<td>Dependency management and build system</td>
</tr>

<tr>
<td>MVC</td>
<td>Software architecture pattern</td>
</tr>

</table>


<h2>📁 Project Structure</h2>

<pre>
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
</pre>


<h3>🔧 Extensible Design</h3>

<p>
The project structure allows future improvements such as:
</p>

<ul>
<li>Advanced spreadsheet formulas</li>
<li>File import/export</li>
<li>Multiple worksheets</li>
<li>Cell formatting options</li>
<li>Additional spreadsheet functions</li>
</ul>


<h2>▶️ How to Run</h2>

<h3>Requirements</h3>

<ul>
<li>Java JDK 17 or newer</li>
<li>Maven</li>
<li>JavaFX SDK</li>
</ul>

<h3>Run Using Maven</h3>

<pre>
mvn clean javafx:run
</pre>

<p>
After running the command, the JavaFX desktop application will start.
</p>


<h2>🛠️ Technologies Used</h2>

<table>
<tr>
<th>Technology</th>
<th>Purpose</th>
</tr>

<tr>
<td>Java</td>
<td>Main programming language</td>
</tr>

<tr>
<td>JavaFX</td>
<td>Desktop graphical interface</td>
</tr>

<tr>
<td>FXML</td>
<td>User interface design</td>
</tr>

<tr>
<td>Maven</td>
<td>Dependency management and build system</td>
</tr>

<tr>
<td>MVC</td>
<td>Software architecture pattern</td>
</tr>

</table>


<h2>🎯 Learning Objectives</h2>

<ul>
<li>Object-Oriented Programming (OOP)</li>
<li>Encapsulation and abstraction</li>
<li>MVC architecture</li>
<li>GUI application development</li>
<li>Custom data structure implementation</li>
<li>Event-driven programming</li>
</ul>


<h2>👨‍💻 Author</h2>

<p>
Developed as a Java programming and software engineering project.
</p>
