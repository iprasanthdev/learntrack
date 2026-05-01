# LearnTrack - Student & Course Management System

LearnTrack is a console-based learning management system built using Core Java. This project demonstrates fundamental Object-Oriented Programming (OOP) concepts, collection frameworks (`ArrayList`), exception handling, and clean code principles. It provides a menu-driven interface to manage students, courses, and enrollments entirely in memory.

## Features
- **Student Management:** Add new students, view the student directory, search by ID, and deactivate inactive students.
- **Course Management:** Create courses, list all available courses, and toggle their active status.
- **Enrollment Management:** Enroll students into specific courses, view a student's enrollment history, and update their enrollment status (e.g., ACTIVE, COMPLETED, CANCELLED).
- **Core OOP Paradigms:** Demonstrates Encapsulation (POJOs), Inheritance (`Student` extends `Person`), Polymorphism (method/constructor overloading), and custom exception handling.

## Class Diagram

Below is the class diagram showing the core entity relationships and services in LearnTrack.

```mermaid
classDiagram
    class Person {
        -int id
        -String firstName
        -String lastName
        -String email
        +getDisplayName() String
    }
    
    class Student {
        -String batch
        -boolean active
    }
    
    class Course {
        -int id
        -String courseName
        -String description
        -int durationInWeeks
        -boolean active
    }
    
    class Enrollment {
        -int id
        -int studentId
        -int courseId
        -Date enrollmentDate
        -EnrollmentStatus status
    }
    
    class StudentService {
        -List~Student~ students
        +addStudent()
        +getAllStudents()
        +findStudentById()
        +deactivateStudent()
    }
    
    class CourseService {
        -List~Course~ courses
        +addCourse()
        +getAllCourses()
        +findCourseById()
        +setCourseActiveStatus()
    }
    
    class EnrollmentService {
        -List~Enrollment~ enrollments
        +enrollStudent()
        +getEnrollmentsForStudent()
        +updateEnrollmentStatus()
    }
    
    class Main {
        +main(args)
    }

    Student --|> Person : Extends
    StudentService o-- Student : Manages
    CourseService o-- Course : Manages
    EnrollmentService o-- Enrollment : Manages
    Main --> StudentService : Uses
    Main --> CourseService : Uses
    Main --> EnrollmentService : Uses
```

## Entity-Relationship (ER) Diagram

This diagram visualizes the database-like relationships between our core entities, including the base `PERSON` entity which is specialized into a `STUDENT`.

![Entity-Relationship Diagram](docs/er_diagram.png)

## How to Compile and Run
1. Open your terminal or command prompt.
2. Navigate to the project root directory (`learntrack`).
3. Create an output directory and compile the Java source files:
   ```bash
   mkdir -p out
   javac -d out $(find src -name "*.java")
   ```
   *(Note: For Windows Command Prompt, type out paths directly or use an IDE like IntelliJ/Eclipse to build).*
4. Run the application:
   ```bash
   java -cp out com.airtribe.learntrack.ui.Main
   ```

## Additional Documentation
You can find further details about the implementation in the `docs` folder:
- [Setup Instructions](docs/Setup_Instructions.md)
- [JVM Basics](docs/JVM_Basics.md)
- [Design Notes](docs/Design_Notes.md)

## Submission Details
This repository serves as the fundamental submission for the LearnTrack project assignment. By pushing this local repository to GitHub, you can provide the remote repository link for submission.
