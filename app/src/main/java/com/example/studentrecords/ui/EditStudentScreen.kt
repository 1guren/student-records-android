
package com.example.studentrecords.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.studentrecords.StudentViewModel

@Composable
fun EditStudentScreen(
    viewModel: StudentViewModel,
    studentId: Int,
    onDone: () -> Unit
) {
    Text("Edit Student: $studentId")
}
