# Student Grade Management System

### Author Information

- **Name**: [왕스하오]
- **Student ID**: [23217592]
- **Course**: Final Project of Java Programming
- **Instructor**: [서동만]

## 1. Project Overview

This project is a Java Swing-based desktop application for managing student grade information. The system provides a graphical user interface for adding, deleting, updating, querying, and calculating student grades. It adopts a layered design approach and uses local file storage to persist data, making it lightweight and easy to run.

The project covers core Java concepts such as object-oriented programming, Swing GUI development, collection frameworks, file I/O, exception handling, and MVC-like architecture. It is suitable for small-scale class grade management and can be used as a complete course project for Java application development.

---

## 2. Project Requirements

The system should implement the following core functions:

- Add student information, including student ID, name, and multiple course scores.
- Delete student records from the system.
- Update existing student information.
- Query students by student ID or other conditions.
- Calculate average scores automatically.
- Display student data in a table.
- Save data to a local file and load it when the program starts.
- Provide a user-friendly graphical interface with input validation.

The project should be developed using Java Swing, and the code structure should be clear, maintainable, and reusable.

---

## 3. Grading Criteria

The project will be evaluated based on the following criteria:

### 3.1 Completeness of Functions
- Whether all required functions are implemented.
- Whether the system runs stably without major bugs.
- Whether data can be added, deleted, modified, queried, and calculated correctly.

### 3.2 Code Quality
- Whether the code is well structured and modular.
- Whether Java object-oriented features are used properly.
- Whether naming conventions and comments are clear.
- Whether exception handling and input validation are implemented.

### 3.3 UI Design and User Experience
- Whether the interface is clear and easy to operate.
- Whether the layout is reasonable.
- Whether the system provides feedback for user operations.

### 3.4 Data Persistence
- Whether data is saved correctly.
- Whether data is restored after restarting the program.
- Whether file operations are handled safely.

### 3.5 Report and Documentation
- Whether the README document is complete.
- Whether the project description, design, implementation, and testing process are clearly explained.
- Whether screenshots or demonstration results are provided.

---

## 4. Related Work and Technology Selection

There are many ways to implement a student grade management system. Common approaches include database-based systems, web-based systems, and desktop applications.

### 4.1 Comparison of Implementation Approaches

| Approach | Advantages | Disadvantages |
|---|---|---|
| Database System | Strong data management, suitable for large-scale data | High dependency, requires database setup |
| Web System | Cross-platform, easy to access | Requires server and network environment |
| Desktop System with Local Files | Lightweight, simple deployment, no database required | Suitable for small-scale usage |

### 4.2 Selected Approach

This project uses a **Java Swing desktop application with local file storage**.

The reasons for this choice are as follows:

- Java Swing is suitable for building desktop GUI applications quickly.
- Local file storage reduces environmental dependencies.
- The system can run directly on a local computer.
- The architecture is clear and suitable for a course project.
- It is easier to demonstrate all core Java knowledge points.

---

## 5. Program Design

### 5.1 Architecture Design

The system is divided into the following layers:

- **Model Layer**: responsible for data entities and business logic.
- **View Layer**: responsible for the graphical user interface and user interaction.
- **Controller Layer**: responsible for handling user events and coordinating data flow.

Although the controller part may be implemented as event listeners inside the view layer, the system still follows a clear separation of concerns.

### 5.2 Core Classes

#### 5.2.1 Student Class
The `Student` class is a data entity that stores student information such as student ID, name, course scores, and average score. It provides getter and setter methods and methods for calculating grades.

#### 5.2.2 StudentManager Class
The `StudentManager` class is responsible for managing student data. It provides methods for adding, deleting, updating, querying, and saving students. It also handles file read and write operations.

#### 5.2.3 UI Class
The UI class is responsible for creating the main interface, including input fields, buttons, tables, and labels. It receives user input, displays data, and triggers corresponding business operations.

### 5.3 Functional Modules

The system consists of the following functional modules:

- **Student Information Input Module**: allows users to enter student ID, name, and scores.
- **Data Display Module**: shows all students in a table.
- **Add Module**: adds new student records.
- **Delete Module**: removes selected student records.
- **Update Module**: modifies existing student information.
- **Query Module**: searches for students by student ID.
- **Calculation Module**: calculates average scores automatically.
- **File Persistence Module**: saves and loads data.

### 5.4 UML Class Diagram

![UML Class Diagram](docs/class-diagram.png)

---

## 6. Implementation Process

### 6.1 Development Environment

- Language: Java
- GUI Framework: Java Swing
- Development Tool: Eclipse
- JDK Version: Java SE 25
- Version Control: Git and GitHub

### 6.2 Development Steps

1. Requirement analysis and function definition.
2. Design the system architecture and class structure.
3. Create the project and package structure in Eclipse.
4. Implement the `Student` class.
5. Implement the `StudentManager` class.
6. Design and implement the Swing GUI.
7. Add event listeners for buttons.
8. Implement input validation.
9. Implement file save and load functions.
10. Test all functions and fix bugs.

### 6.3 Key Technologies

- Java Object-Oriented Programming
- Swing GUI Components (`JFrame`, `JTable`, `JButton`, `JTextField`, etc.)
- `ArrayList` for data management
- `ObjectOutputStream` and `ObjectInputStream` for file persistence
- `DefaultTableModel` for table data update
- Exception handling and input validation

---

## 7. Running Results

After completing the system, the following functions can be realized:

- The main interface displays student information in a table.
- Users can add new students by entering student ID, name, and scores.
- Users can delete selected students.
- Users can update existing student information.
- Users can query students by student ID.
- The system calculates the average score automatically.
- Data is saved to a local file.
- Data is loaded automatically when the program restarts.

### 7.1 Screenshots

Screenshots of the running system should be placed in the `assets/screenshots/` folder and referenced in this section.

Example:

![Main Interface](assets/screenshots/Main-Interface-Overview.png)
![Add Student](assets/screenshots/New-success-notification-screen.png)
![Query Student](assets/screenshots/Search-Edit-Function-Interface.png)

---

## 8. Analysis and Discussion

### 8.1 Project Advantages

- The system has a clear structure and complete functions.
- It covers many core Java knowledge points.
- The graphical interface makes operation intuitive.
- Local file storage is simple and convenient.
- The code has good readability and maintainability.

### 8.2 Limitations

- The current system uses local file storage, which may have performance issues when the amount of data increases.
- There is no user login or permission management.
- The interface style is relatively basic.
- Advanced functions such as score statistics, sorting, and data export are not implemented.

### 8.3 Future Improvements

- Add a database to replace local file storage.
- Add user authentication and permission management.
- Improve the UI style.
- Add score statistics and chart analysis.
- Support data export to Excel or CSV files.

---

## 9. Submission Requirements

The final submission should include the following items:

- Complete Java source code.
- README document written in English.
- UML class diagram.
- Running screenshots.
- Configuration files and necessary project files.

The project must be uploaded to GitHub. The GitHub repository should be created as a **public repository** unless otherwise specified.

---

## 10. Important Notes

Please read the following requirements carefully before submission:

- All project files must be placed in the correct directory structure.
- The README document must be written in English.
- The UML class diagram and screenshots must be included in the repository.
- The GitHub repository must be valid and accessible.
- Do not include unnecessary system files or local build files in the repository.
- The submitted project must be your own work.

---

## 11. Project Structure

Java-Final-StudentScoreSystem/
├── src/
│   ├── model/
│   │   ├── Student.java
│   │   └── StudentManager.java
│   └── view/
│       └── StudentScoreUI.java
├── Main.java
├── docs/
│   └── class-diagram.png
├── assets/
│   └── screenshots/
├── .gitignore
├── LICENSE
└── README.md
---

## 12. How to Run

1. Import the project into Eclipse.
2. Make sure the JDK version is configured correctly.
3. Run `Main.java` as a Java Application.
4. The main interface of the system will appear.
5. You can then add, delete, update, query, and calculate student grades.

---

## 13. References

[1] Liang, Y. D. *Introduction to Java Programming and Data Structures *[M]. 12th ed. Pearson Education, 2022.
[2] Eckel, B. *Thinking in Java*[M]. 4th ed. Prentice Hall, 2006.
[3] Topley, K. *Java Swing*[M]. 2nd ed. O'Reilly Media, 2002.
[4] Oracle Corporation. Java Platform, Standard Edition 25 Official Documentation[EB/OL]. [https://docs.oracle.com/en/java/javase/25/](https://docs.oracle.com/en/java/javase/25/), 2026.
[5] Oracle Corporation. Creating a GUI With Swing (The Java™ Tutorials)[EB/OL]. [https://docs.oracle.com/javase/tutorial/uiswing/](https://docs.oracle.com/javase/tutorial/uiswing/), 2026.
[6] Oracle Corporation. Java Object Serialization Specification[EB/OL]. [https://docs.oracle.com/en/java/javase/25/docs/specs/serialization/](https://docs.oracle.com/en/java/javase/25/docs/specs/serialization/), 2026.
[7] Oracle Corporation. Java Collections Framework Guide[EB/OL]. [https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/doc-files/coll-intro.html](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/doc-files/coll-intro.html), 2026.
[8] Fowler, M. *Patterns of Enterprise Application Architecture*[M]. Addison-Wesley, 2002.
---

## 14. License

This project is for academic course purposes.
