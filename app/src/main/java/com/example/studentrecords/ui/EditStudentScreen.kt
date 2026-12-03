
package com.example.studentrecords.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.studentrecords.StudentViewModel
import com.example.studentrecords.data.Student
import com.example.studentrecords.util.validateStudent

@Composable
fun EditStudentScreen(
    viewModel: StudentViewModel,
    studentId: Int,
    onDone: () -> Unit
) {
    var student by remember {
        mutableStateOf<Student?>(null)
    }

    var name by rememberSaveable {
        mutableStateOf("")
    }

    var course by rememberSaveable {
        mutableStateOf("")
    }

    var year by rememberSaveable {
        mutableStateOf("")
    }

    var error by remember {
        mutableStateOf<String?>(null)
    }

    var showDeleteDialog by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(studentId) {
        val result = viewModel.getStudent(studentId)

        student = result

        if (result != null) {
            name = result.name
            course = result.course
            year = result.yearLevel.toString()
        }
    }

    val currentStudent = student

    if (currentStudent == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("Loading student information...")
        }
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {

        Text(
            text = "Edit Student",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Text("Update student information.")

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Student Name") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = course,
            onValueChange = { course = it },
            label = { Text("Course") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = year,
            onValueChange = { year = it },
            label = { Text("Year Level") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            singleLine = true
        )

        if (error != null) {
            Text(
                text = error!!,
                color = Color.Red
            )
        }

        Button(
            onClick = {
                error = validateStudent(
                    name,
                    course,
                    year
                )

                if (error == null) {
                    viewModel.updateStudent(
                        currentStudent.copy(
                            name = name.trim(),
                            course = course.trim(),
                            yearLevel = year.toInt()
                        )
                    )

                    onDone()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Changes")
        }

        OutlinedButton(
            onClick = onDone,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cancel")
        }

        OutlinedButton(
            onClick = {
                showDeleteDialog = true
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = Color.Red
            )
        ) {
            Text("Delete Student")
        }
    }

    if (showDeleteDialog) {
        DeleteConfirmDialog(
            studentName = currentStudent.name,
            onConfirm = {
                viewModel.deleteStudent(currentStudent)
                showDeleteDialog = false
                onDone()
            },
            onDismiss = {
                showDeleteDialog = false
            }
        )
    }
}
