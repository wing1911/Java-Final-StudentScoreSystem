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

## 3. Related Work and Technology Selection

There are many ways to implement a student grade management system. Common approaches include database-based systems, web-based systems, and desktop applications.

### 3.1 Comparison of Implementation Approaches

| Approach | Advantages | Disadvantages |
|---|---|---|
| Database System | Strong data management, suitable for large-scale data | High dependency, requires database setup |
| Web System | Cross-platform, easy to access | Requires server and network environment |
| Desktop System with Local Files | Lightweight, simple deployment, no database required | Suitable for small-scale usage |

### 3.2 Selected Approach

This project uses a **Java Swing desktop application with local file storage**.

The reasons for this choice are as follows:

- Java Swing is suitable for building desktop GUI applications quickly.
- Local file storage reduces environmental dependencies.
- The system can run directly on a local computer.
- The architecture is clear and suitable for a course project.
- It is easier to demonstrate all core Java knowledge points.

---

## 4. Program Design

### 4.1 Architecture Design

The system is divided into the following layers:

- **Model Layer**: responsible for data entities and business logic.
- **View Layer**: responsible for the graphical user interface and user interaction.
- **Controller Layer**: responsible for handling user events and coordinating data flow.

Although the controller part may be implemented as event listeners inside the view layer, the system still follows a clear separation of concerns.

### 4.2 Core Classes

#### 4.2.1 Student Class
The `Student` class is a data entity that stores student information such as student ID, name, course scores, and average score. It provides getter and setter methods and methods for calculating grades.

#### 4.2.2 StudentManager Class
The `StudentManager` class is responsible for managing student data. It provides methods for adding, deleting, updating, querying, and saving students. It also handles file read and write operations.

#### 4.2.3 UI Class
The UI class is responsible for creating the main interface, including input fields, buttons, tables, and labels. It receives user input, displays data, and triggers corresponding business operations.

### 4.3 Functional Modules

The system consists of the following functional modules:

- **Student Information Input Module**: allows users to enter student ID, name, and scores.
- **Data Display Module**: shows all students in a table.
- **Add Module**: adds new student records.
- **Delete Module**: removes selected student records.
- **Update Module**: modifies existing student information.
- **Query Module**: searches for students by student ID.
- **Calculation Module**: calculates average scores automatically.
- **File Persistence Module**: saves and loads data.

### 4.4 UML Class Diagram

![UML Class Diagram](docs/class-diagram.png)

---

## 5. Implementation Process

### 5.1 Development Environment

- Language: Java
- GUI Framework: Java Swing
- Development Tool: Eclipse
- JDK Version: Java SE 25
- Version Control: Git and GitHub

### 5.2 Development Steps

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

### 5.3 Key Technologies

- Java Object-Oriented Programming
- Swing GUI Components (`JFrame`, `JTable`, `JButton`, `JTextField`, etc.)
- `ArrayList` for data management
- `ObjectOutputStream` and `ObjectInputStream` for file persistence
- `DefaultTableModel` for table data update
- Exception handling and input validation

---

## 6. Running Results

After completing the system, the following functions can be realized:

- The main interface displays student information in a table.
- Users can add new students by entering student ID, name, and scores.
- Users can delete selected students.
- Users can update existing student information.
- Users can query students by student ID.
- The system calculates the average score automatically.
- Data is saved to a local file.
- Data is loaded automatically when the program restarts.

### 6.1 Screenshots

Screenshots of the running system should be placed in the `assets/screenshots/` folder and referenced in this section.

Example:

![Main Interface](assets/screenshots/Main-Interface-Overview.png)
![Add Student](assets/screenshots/New-success-notification-screen.png)
![Query Student](assets/screenshots/Search-Edit-Function-Interface.png)

---

## 7. Analysis and Discussion

### 7.1 Project Advantages

- The system has a clear structure and complete functions.
- It covers many core Java knowledge points.
- The graphical interface makes operation intuitive.
- Local file storage is simple and convenient.
- The code has good readability and maintainability.

### 7.2 Limitations

- The current system uses local file storage, which may have performance issues when the amount of data increases.
- There is no user login or permission management.
- The interface style is relatively basic.
- Advanced functions such as score statistics, sorting, and data export are not implemented.

### 7.3 Future Improvements

- Add a database to replace local file storage.
- Add user authentication and permission management.
- Improve the UI style.
- Add score statistics and chart analysis.
- Support data export to Excel or CSV files.

---

## 8. Submission Requirements

The final submission should include the following items:

- Complete Java source code.
- README document written in English.
- UML class diagram.
- Running screenshots.
- Configuration files and necessary project files.

---

## 9. Important Notes

Please read the following requirements carefully before submission:

- All project files must be placed in the correct directory structure.
- The README document must be written in English.
- The UML class diagram and screenshots must be included in the repository.
- The GitHub repository must be valid and accessible.
- Do not include unnecessary system files or local build files in the repository.
- The submitted project must be your own work.

---

## 10. Project Structure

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

## 11. How to Run

1. Import the project into Eclipse.
2. Make sure the JDK version is configured correctly.
3. Run `Main.java` as a Java Application.
4. The main interface of the system will appear.
5. You can then add, delete, update, query, and calculate student grades.

---

## 12. References

[1] Liang, Y. D. *Introduction to Java Programming and Data Structures *[M]. 12th ed. Pearson Education, 2022.
[2] Eckel, B. *Thinking in Java*[M]. 4th ed. Prentice Hall, 2006.
[3] Topley, K. *Java Swing*[M]. 2nd ed. O'Reilly Media, 2002.
[4] Oracle Corporation. Java Platform, Standard Edition 25 Official Documentation[EB/OL]. [https://docs.oracle.com/en/java/javase/25/](https://docs.oracle.com/en/java/javase/25/), 2026.
[5] Oracle Corporation. Creating a GUI With Swing (The Java™ Tutorials)[EB/OL]. [https://docs.oracle.com/javase/tutorial/uiswing/](https://docs.oracle.com/javase/tutorial/uiswing/), 2026.
[6] Oracle Corporation. Java Object Serialization Specification[EB/OL]. [https://docs.oracle.com/en/java/javase/25/docs/specs/serialization/](https://docs.oracle.com/en/java/javase/25/docs/specs/serialization/), 2026.
[7] Oracle Corporation. Java Collections Framework Guide[EB/OL]. [https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/doc-files/coll-intro.html](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/doc-files/coll-intro.html), 2026.
[8] Fowler, M. *Patterns of Enterprise Application Architecture*[M]. Addison-Wesley, 2002.
---

## 13. License

This project is for academic course purposes.
