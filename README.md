# TECLMS

TECLMS is a Learning Management System developed as a mini project for the OOP Practicum (Level 2, Semester 1). It is a Java-based application designed to manage educational resources and interactions between students, lecturers, and administrators.

## Project Structure

The system is modularized into several NetBeans projects, each serving a specific role:

*   **Main**: The central entry point for the application.
*   **AdminGUI**: The administrative dashboard for managing users, courses, and system configurations.
*   **Student**: The portal for students to access course materials and view details.
*   **TECLMSLecture**: The interface for lecturers to manage course content.
*   **TechnicalOfficer**: The module for technical officers to manage resources and support.

## Technologies Used

*   **Language**: Java
*   **IDE**: NetBeans
*   **Database**: MySQL
*   **Libraries**: MySQL Connector/J (v8.3.0)

## Setup Instructions

1.  **Prerequisites**: Ensure you have the Java Development Kit (JDK), NetBeans IDE, and MySQL Server installed.
2.  **Database**: 
    *   Set up your MySQL database.
    *   Update the database connection strings in the source code to match your local environment (username, password, and database name).
3.  **Import Projects**: Open NetBeans and import the sub-projects (`Main`, `AdminGUI`, `Student`, etc.).
4.  **Dependencies**: Ensure the MySQL Connector JAR is added to the classpath/libraries of the projects.
5.  **Run**: Build and run the `Main` project to launch the application.

## License

This project is created for academic purposes.