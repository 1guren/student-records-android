# Student Records Android Application

A Student Records Management System developed using Kotlin, Jetpack Compose, and Room Database. This Android application allows users to manage student information through Create, Read, Update, and Delete (CRUD) operations.

## 1. Project Overview

The Student Records Android Application provides a simple way to manage student information. Users can add new student records, view saved records, search for students, update existing information, and delete records.

The application stores student information locally using Room Database, which uses SQLite for persistent data storage.

## 2. Features

- **Create:** Add student records with their name, course, and year level.
- **Read:** Display the list of registered students.
- **Search:** Search for students using their names or courses.
- **Update:** Edit existing student information.
- **Delete:** Remove student records with a confirmation dialog.
- **Data Persistence:** Retain student records using Room Database.
- **Input Validation:** Prevent invalid or incomplete student information.

## 3. Technologies Used

| Technology | Purpose |
|---|---|
| Kotlin | Primary programming language |
| Android Studio | Development environment |
| Jetpack Compose | User interface development |
| Material 3 | UI components and styling |
| Room Database | Local database management |
| SQLite | Data storage |
| Git | Version control |
| GitHub | Repository hosting and collaboration |

## 4. Database Structure

Database name: `student_records.db`

Table name: `students`

| Field | Data Type | Description |
|---|---|---|
| id | Integer | Primary key, auto-generated |
| name | String | Student's full name |
| course | String | Student's academic program |
| yearLevel | Integer | Student's current year level |

The application also inserts five sample student records when the database is first created.

## 5. Project Folder Structure

```text
StudentRecords/
│
├── app/
│   └── src/
│       └── main/
│           ├── java/com/example/studentrecords/
│           │   ├── data/
│           │   │   ├── Student.kt
│           │   │   ├── StudentDao.kt
│           │   │   └── AppDatabase.kt
│           │   │
│           │   ├── ui/
│           │   │   ├── AddStudentScreen.kt
│           │   │   ├── StudentListScreen.kt
│           │   │   ├── EditStudentScreen.kt
│           │   │   ├── DeleteConfirmDialog.kt
│           │   │   └── theme/
│           │   │
│           │   ├── MainActivity.kt
│           │   └── StudentViewModel.kt
│           │
│           └── res/
│
├── gradle/
├── .gitignore
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## 6. Installation Instructions

1. Clone the repository.
2. Open the project in Android Studio.
3. Allow Gradle to sync.
4. Connect an Android device or start an emulator.
5. Build and run the application.

Repository: https://github.com/1guren/student-records-android

## 7. Team Members and Responsibilities

| Member                  | Responsibility |
|-------------------------|---|
| Fajardo, Grain Justin   | Team Leader, Repository Maintainer, Project Setup, Database, Documentation |
| Estores, Katelyn        | Create Student Feature |
| Evangelista, Wilm Aaros | Read, List, and Search Student Features |
| Gargarino, Mark Jason   | Update Student Feature |
| Fabiala, Jhon Michael   | Delete Confirmation and Application Theme |

## 8. Git Branching and Collaboration Workflow

The team follows a feature-branch workflow to organize development and collaboration.

Main branch:
`main`

Feature branches:
- `feature/setup-docs`
- `feature/create`
- `feature/read`
- `feature/update`
- `feature/delete`

Each member works on their assigned branch, commits their changes, and submits a Pull Request for review.

Team members review assigned Pull Requests before merging changes into the main branch.

## 9. Project Information

**Project:** Student Records Android Application

**Platform:** Android

**Development Language:** Kotlin

**Database:** Room / SQLite

**Version:** 1.0.0