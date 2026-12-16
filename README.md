# Student Management System

## Project Overview
A Java console program that manages students and a course. It stores student data, calculates the average GPA, finds top students and rejects invalid input. It applies variables, conditions, loops, arrays, classes, encapsulation and composition.

- `Student`: stores one student's data
- `Course`: stores a course and its students
- `Main`: creates the objects and processes the student array

## Class Descriptions

### Student
**Fields (private):** `name`, `id`, `major`, `gpa`, `credits`

**Constructor:** takes `name`, `id` and `major`, and sets `gpa` to 0.0 and `credits` to 0.

**Methods:**
- Getters and setters for all fields
- `addCredits(int c)`: adds credits and rejects negative values
- `updateGPA(double newGPA)`: accepts values from 0.0 to 4.0
- `isHonors()`: returns true if GPA is 3.5 or higher
- `toString()`: returns the student's details as text

### Course
**Fields (private):** `courseName`, `instructor`, `students[]`

**Constructor:** takes the course name, instructor and array size.

**Methods:**
- `addStudent(Student s, int index)`: checks the index and adds the student
- `courseAverageGPA()`: returns the average GPA
- `highestCreditStudent()`: returns the student with the most credits
- `toString()`: returns a course summary

**Composition:** `Course` has an array of `Student` objects (a "has-a" relationship). The students are created in `Main` and can exist without the course, which is strictly called aggregation.

## How to Compile and Run
```
cd src
javac *.java
java Main
```

## Screenshot
![Program output](docs/screenshots/output-1.png)

## Reflection
In this project I learned how to create classes and objects, use arrays of objects and connect one class to another. I also practiced Git branches and pull requests. One challenge was that I committed `Course` to `main` before creating its branch, so I had to move it. Another was that `setMajor` saved an empty value because a `return` statement was missing.

Encapsulation keeps the fields private, so other classes must use methods to change them. These methods can check the data first, which prevents mistakes such as a GPA of 5.0. Splitting the program into classes also made the code easier to read and fix.