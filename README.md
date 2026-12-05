# LearnTrack – Student & Course Management System

LearnTrack is a menu-driven console application built with **Core Java**. It lets an admin manage **students**, **courses** and **enrollments**. All data is kept in memory with `ArrayList`.

It was built for the Airtribe program to practise Java fundamentals: classes and objects, constructors, encapsulation, inheritance, polymorphism, static members, collections and basic exception handling.

## Features

**Student Management**
- Add a new student (with or without email)
- View all students
- Search a student by ID, or search by name
- Update a student's email or batch
- Deactivate a student (soft delete: `active = false`)

**Course Management**
- Add a new course
- View all courses
- Activate or deactivate a course

**Enrollment Management**
- Enroll a student in a course (checks that both exist and are active, and blocks duplicates)
- View enrollments for a student
- Mark an enrollment as COMPLETED or CANCELLED
- View all enrollments with the overall completion rate

**Other**
- View all people (students and trainers) in one list. This is the polymorphism demo.
- Invalid input (letters instead of numbers, unknown menu options, missing IDs) is handled with clear messages, and the program never crashes.
- Some sample data is loaded at startup so you can try the app right away.

## Project Structure

```
learntrack/
├── README.md
├── docs/
│   ├── Setup_Instructions.md
│   ├── JVM_Basics.md
│   ├── Design_Notes.md
│   └── HelloWorld.java
└── src/com/airtribe/learntrack/
    ├── entity/      Person, Student, Trainer, Course, Enrollment, EnrollmentStatus
    ├── service/     StudentService, CourseService, EnrollmentService, TrainerService
    ├── ui/          Main  (menus + input only)
    ├── exception/   EntityNotFoundException, InvalidInputException
    └── util/        IdGenerator, InputValidator
```

| Layer | Responsibility |
|---|---|
| `entity` | Plain data classes with private fields and getters/setters |
| `service` | Business rules: validation, searching, enrolling, status changes |
| `ui` | Shows menus, reads input, calls services, prints results |
| `exception` | Custom exceptions for "not found" and "invalid input" |
| `util` | Static helpers: ID generation and input validation |

## How to Compile and Run

**Requirement:** JDK 17 or newer (switch expressions with `->` are used).

### From the terminal

Run these from the project root (the folder that contains `src`):

```bash
# 1. Compile all .java files into the "out" folder
javac -d out $(find src -name "*.java")

# 2. Run the program
java -cp out com.airtribe.learntrack.ui.Main
```

On **Windows (PowerShell)**, use this for step 1:

```powershell
javac -d out (Get-ChildItem -Recurse -Filter *.java src).FullName
```

### From IntelliJ IDEA

1. Open the project folder.
2. Right-click `src` → **Mark Directory as** → **Sources Root**.
3. Open `src/com/airtribe/learntrack/ui/Main.java` and click the green ▶ Run button.

## Class Diagram

```mermaid
classDiagram
    direction TB

    class Person {
        -int id
        -String firstName
        -String lastName
        -String email
        +Person()
        +Person(id, firstName, lastName, email)
        +getDisplayName() String
    }

    class Student {
        -String batch
        -boolean active
        +Student(id, firstName, lastName, batch)
        +Student(id, firstName, lastName, email, batch)
        +getDisplayName() String
    }

    class Trainer {
        -String expertise
        +getDisplayName() String
    }

    class Course {
        -int id
        -String courseName
        -String description
        -int durationInWeeks
        -boolean active
        +getDurationInMonths() double
    }

    class Enrollment {
        -int id
        -int studentId
        -int courseId
        -LocalDate enrollmentDate
        -EnrollmentStatus status
    }

    class EnrollmentStatus {
        <<enumeration>>
        ACTIVE
        COMPLETED
        CANCELLED
    }

    class StudentService {
        -List~Student~ students
        +addStudent(firstName, lastName, batch) Student
        +addStudent(firstName, lastName, email, batch) Student
        +listStudents() List~Student~
        +findStudentById(id) Student
        +searchStudentsByName(keyword) List~Student~
        +updateStudent(id, email, batch) Student
        +deactivateStudent(id)
        +removeStudent(id)
    }

    class CourseService {
        -List~Course~ courses
        +addCourse(name, weeks) Course
        +addCourse(name, description, weeks) Course
        +listCourses() List~Course~
        +findCourseById(id) Course
        +setCourseActive(id, active)
    }

    class EnrollmentService {
        -List~Enrollment~ enrollments
        +enrollStudent(studentId, courseId) Enrollment
        +getEnrollmentsForStudent(studentId) List~Enrollment~
        +updateStatus(enrollmentId, status) Enrollment
        +getCompletionRate() double
    }

    class TrainerService {
        -List~Trainer~ trainers
        +addTrainer(...) Trainer
        +listTrainers() List~Trainer~
    }

    class IdGenerator {
        <<utility>>
        -int studentIdCounter$
        -int courseIdCounter$
        +getNextStudentId()$ int
        +getNextCourseId()$ int
        +getNextEnrollmentId()$ int
    }

    class InputValidator {
        <<utility>>
        +parseInt(input)$ int
        +parseInt(input, min, max)$ int
        +requireNonBlank(input, field)$ String
        +isValidEmail(email)$ boolean
    }

    class EntityNotFoundException
    class InvalidInputException
    class Exception

    class Main {
        +main(args)$
    }

    Person <|-- Student
    Person <|-- Trainer
    Exception <|-- EntityNotFoundException
    Exception <|-- InvalidInputException

    Enrollment --> EnrollmentStatus
    Enrollment ..> Student : studentId
    Enrollment ..> Course : courseId

    StudentService "1" o-- "*" Student
    CourseService "1" o-- "*" Course
    EnrollmentService "1" o-- "*" Enrollment
    TrainerService "1" o-- "*" Trainer
    EnrollmentService --> StudentService
    EnrollmentService --> CourseService

    Main --> StudentService
    Main --> CourseService
    Main --> EnrollmentService
    Main --> TrainerService

    StudentService ..> IdGenerator
    CourseService ..> IdGenerator
    EnrollmentService ..> IdGenerator
    StudentService ..> InputValidator
    StudentService ..> EntityNotFoundException
    StudentService ..> InvalidInputException
```

**Legend:** `<|--` inheritance · `o--` a service holds a list of entities · `-->` uses / depends on · `..>` uses temporarily or refers by ID · `$` static

## Documentation

- [Setup Instructions](docs/Setup_Instructions.md): JDK version and Hello World run
- [JVM Basics](docs/JVM_Basics.md): JDK vs JRE vs JVM, bytecode, "write once, run anywhere"
- [Design Notes](docs/Design_Notes.md): ArrayList vs array, static members, inheritance

## Sample Run

```
----------- MAIN MENU -----------
1. Student Management
2. Course Management
3. Enrollment Management
4. View All People (Students + Trainers)
0. Exit
Choose an option: abc
Error: 'abc' is not a valid whole number.
Choose an option: 3

--- Enrollment Management ---
Choose an option: 1
Student ID: 1
Course ID: 1
Enrolled -> Enrollment ID: 1 | Student ID: 1 | Course ID: 1 | Date: 2026-12-05 | ACTIVE
```
