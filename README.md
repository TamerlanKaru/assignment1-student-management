# Assignment 1: Object-Oriented Student Management System

## A. Project Overview
This project is a console-based Student Management System developed in Java. The main goal of the program is to manage student records, track their GPA and earned credits, and organize students into academic courses.

Through this assignment, core Object-Oriented Programming (OOP) principles were applied, including class design, constructors, encapsulation using private fields, getters and setters, arrays of objects, and composition between classes.

## B. Class Descriptions
### 1. Student Class (`Student.java`)
Represents an individual student and encapsulates their personal and academic data:
- **Private Fields:** `name`, `id`, `major`, `gpa`, and `credits`.
- **Constructor:** Initializes `name`, `id`, and `major` from parameters, while setting default values `gpa = 0.0` and `credits = 0`.
- **Methods:** Provides getters and setters with basic data validation, `addCredits(int c)` to increase earned credits, `updateGPA(double newGPA)` to update the GPA, `isHonors()` to check if `gpa >= 3.5`, and `toString()` to format student information.

### 2. Course Class (`Course.java`)
Represents an academic course and demonstrates **composition** (*has-a* relationship), as each `Course` object contains an array of `Student` objects (`Student[] students`).
- **Private Fields:** `courseName`, `instructor`, and `students[]`.
- **Constructor:** Sets the course title, instructor name, and initializes the `students` array with a specified capacity.
- **Methods:** `addStudent(Student s, int index)` safely inserts a student into the array with index bounds checking, `courseAverageGPA()` calculates the average GPA of enrolled students, `highestCreditStudent()` finds the student with the maximum credits, and `toString()` returns a summary of the course.

### 3. Main Class (`Main.java`)
Serves as the driver program. It creates five `Student` objects, updates their GPAs and credits, adds them to a `Course` instance, and processes an array of students using three static methods: `getTopStudent()`, `countHonors()`, and `totalCredits()`.

## C. Instructions to Compile and Run
Open a terminal in the project root directory and run the following commands:

```bash
cd src
javac *.java
java Main
```

## D. Screenshots
![Program Output](docs/screenshots/output.png)

## E. Reflection
Working on this project helped me better understand how to structure a Java program using multiple interacting classes instead of putting all logic into a single file. Implementing the `Course` class demonstrated how composition works in practice when one class manages an array of objects from another class.

One of the main challenges was handling `null` elements and array index boundaries safely so the program would not crash with `NullPointerException` or `ArrayIndexOutOfBoundsException`. Using encapsulation with `private` fields and validation inside setters also showed how easy it is to protect object data from invalid inputs like negative credits or a GPA above 4.0.