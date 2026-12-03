
package com.example.studentrecords.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.studentrecords.StudentViewModel
import com.example.studentrecords.data.Student

@Composable
fun AddStudentScreen(
    viewModel: StudentViewModel,
    onDone: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var course by remember { mutableStateOf("") }
    var yearLevel by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Student Name") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = course,
            onValueChange = { course = it },
            label = { Text("Course") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = yearLevel,
            onValueChange = { yearLevel = it },
            label = { Text("Year Level") },
            modifier = Modifier.fillMaxWidth()
        )

        if (errorMessage.isNotEmpty()) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error
            )
        }

        Button(
            onClick = {
                val year = yearLevel.toIntOrNull()

                if (name.isBlank() || course.isBlank()) {
                    errorMessage = "Please complete all fields."
                } else if (year == null || year !in 1..5) {
                    errorMessage = "Year level must be between 1 and 5."
                } else {
                    viewModel.addStudent(
                        Student(
                            name = name.trim(),
                            course = course.trim(),
                            yearLevel = year
                        )
                    )
                    onDone()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Student")
        }
    }
}
