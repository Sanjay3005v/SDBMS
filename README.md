# SDBMS

A console-based Student Database Management System written in Java. It follows a modular MVC-style layout (`model`, `view`, `controller`, and `sort` packages) and stores student records in memory using a `LinkedHashMap`.

## Tech Stack

- **Language:** Java (JavaSE-21 / JDK 21, Java Platform Module System via `module SDBMS`)
- **Standard Library:** `java.util` (`Scanner`, `Map`, `LinkedHashMap`, `TreeSet`, `Set`, `Comparator`)
- **Dependencies:** None (uses the JDK standard library only)
- **IDE Configuration:** Eclipse Java Project (`.project`, `.classpath`, `.settings/`)

## Features

Implemented in `controller.studentcontroller2` and exposed through the interactive console menu in `view.StudentView`:

1. **Add Student** — Captures name, age, marks, email, phone number, and gender; assigns an auto-incremented student ID starting at `101`.
2. **Search Student** — Looks up and prints a student record by student ID.
3. **Display All Students** — Prints all stored student records.
4. **Remove Student** — Prompts for a student ID and removes the record after typing `confirm`.
5. **Count Students** — Prints the total number of stored student records.
6. **Sort Students** — Displays students sorted alphabetically by name using `sort.sortByName` and a `TreeSet`.
7. **Update Student Mark** — Looks up a student by ID and updates their `marks` value.

## Project Structure

```text
SDBMS/
├── .classpath
├── .gitignore
├── .project
├── .settings/
│   ├── org.eclipse.core.resources.prefs
│   └── org.eclipse.jdt.core.prefs
└── src/
    ├── module-info.java              # Declares module SDBMS
    ├── model/
    │   └── Student.java              # Student entity (id, name, age, mail, phoneNum, marks, gender)
    ├── controller/
    │   ├── studentcontroller1.java   # Controller interface defining student operations
    │   └── studentcontroller2.java   # LinkedHashMap-backed implementation using Scanner
    ├── sort/
    │   └── sortByName.java           # Comparator<Student> sorting alphabetically by name
    └── view/
        └── StudentView.java          # Main entry point with interactive console menu
```

## Getting Started

### Prerequisites

- JDK 21 or later (configured for `JavaSE-21` in `SDBMS/.classpath` and `SDBMS/.settings/org.eclipse.jdt.core.prefs`)

### Option 1: Run in Eclipse

1. Open Eclipse and choose **File > Import... > General > Existing Projects into Workspace**.
2. Select the `SDBMS` directory as the root directory and finish the import.
3. Run `SDBMS/src/view/StudentView.java` as a **Java Application**.

### Option 2: Compile and Run from the Command Line

From the repository root:

```sh
javac -d SDBMS/bin SDBMS/src/module-info.java SDBMS/src/model/Student.java SDBMS/src/sort/sortByName.java SDBMS/src/controller/studentcontroller1.java SDBMS/src/controller/studentcontroller2.java SDBMS/src/view/StudentView.java
java -p SDBMS/bin -m SDBMS/view.StudentView
```
