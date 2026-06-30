# Student Grade Calculator (Java Swing)

## Project Description

The **Student Grade Calculator** is a GUI-based Java application developed using **Swing**.
It allows users to enter marks for multiple subjects, calculate the **total marks**, **average percentage**, and automatically assign a **grade** based on the result.

---

## Features

*  User-friendly graphical interface
*  Dynamic input fields based on number of subjects
*  Input validation (marks between 0–100 only)
*  Prevents negative and invalid inputs
*  Scroll support for large number of subjects
*  Enter key navigation between fields
*  Automatic grade calculation
*  Clear/reset functionality

---

## Technologies Used

* Java
* Swing (GUI Framework)
* AWT (Layouts, Events, Colors)

---

## Grading System

| Average (%)  | Grade |
| ------------ | ----- |
| 90 and above | A     |
| 75 – 89      | B     |
| 60 – 74      | C     |
| 50 – 59      | D     |
| Below 50     | F     |

---

## How to Run the Project

1. Compile the program:

```
javac GradeCalculatorUI.java
```

2. Run the program:

```
java GradeCalculatorUI
```

---

## How It Works

1. Enter the number of subjects
2. Click **Add** → input fields will be generated
3. Enter marks for each subject
4. Press **Calculate** → results will be displayed
5. Click **Clear** to reset

---

## Author

**Harinipriya**

---

## Future Improvements

* Add grade visualization (charts)
* Export result as PDF
* Store student records
