
# Student Records Android Application

A student records management application developed using Kotlin, Jetpack Compose, and Room Database.

## Project Overview

The application provides basic student record management through CRUD operations.

Users will be able to:
- Add student records.
- View the list of students.
- Search students by name or course.
- Update student information.
- Delete student records with confirmation.

## Technologies Used

- Kotlin
- Android Studio
- Jetpack Compose
- Material 3
- Room Database
- SQLite
- Kotlin Symbol Processing (KSP)
- Git and GitHub

## Student Information

Each student record contains:

| Field | Description |
|---|---|
| ID | Automatically generated student ID |
| Name | Student's full name |
| Course | Student's degree program |
| Year Level | Student's current year level |

## Database

The application uses Room Database for local data storage.

Database name: `student_records.db`

The application inserts five sample student records when the database is created for the first time.

## Project Structure

```text
com.example.studentrecords/
├── data/
│   ├── Student.kt
│   ├── StudentDao.kt
│   └── AppDatabase.kt
├── ui/
│   ├── AddStudentScreen.kt
│   ├── DeleteConfirmDialog.kt
│   ├── EditStudentScreen.kt
│   ├── StudentListScreen.kt
│   └── theme/
├── util/
│   └── Validation.kt
├── MainActivity.kt
└── StudentViewModel.kt
```

## Team Members

Add the names and assigned responsibilities of all five team members here.

## Installation

1. Clone the repository.
2. Open the project in Android Studio.
3. Allow Gradle to synchronize.
4. Run the application using an Android emulator or device.

## Development

This project uses Git branching and pull requests for team collaboration.

Each member works on an assigned feature branch and submits a pull request for review before merging into the main branch.
