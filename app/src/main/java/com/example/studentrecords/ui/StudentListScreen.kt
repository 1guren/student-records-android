
package com.example.studentrecords.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.studentrecords.StudentViewModel

@Composable
fun StudentListScreen(
    viewModel: StudentViewModel,
    onAddClick: () -> Unit,
    onStudentClick: (Int) -> Unit
) {
    val students by viewModel.students.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Button(
            onClick = onAddClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add Student")
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (students.isEmpty()) {
            Text("No students found.")
        } else {
            LazyColumn {
                items(
                    items = students,
                    key = { it.id }
                ) { student ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                            .clickable {
                                onStudentClick(student.id)
                            }
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = student.name,
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text("Course: ${student.course}")
                            Text("Year Level: ${student.yearLevel}")
                            Text(
                                "Tap to edit",
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }
    }
}
