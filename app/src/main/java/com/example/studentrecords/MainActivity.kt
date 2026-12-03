
package com.example.studentrecords

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TextButton
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.studentrecords.ui.AddStudentScreen
import com.example.studentrecords.ui.EditStudentScreen
import com.example.studentrecords.ui.StudentListScreen
import com.example.studentrecords.ui.theme.StudentRecordsTheme

sealed class Screen {
    data object List : Screen()
    data object Add : Screen()
    data class Edit(val studentId: Int) : Screen()
}

class MainActivity : ComponentActivity() {

    private val viewModel: StudentViewModel by viewModels()

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            StudentRecordsTheme {

                var currentScreen by remember {
                    mutableStateOf<Screen>(Screen.List)
                }

                val isMainScreen = currentScreen is Screen.List

                val title = when (currentScreen) {
                    is Screen.List -> "Student Records"
                    is Screen.Add -> "Add Student"
                    is Screen.Edit -> "Edit Student"
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = MaterialTheme.colorScheme.background,

                    topBar = {
                        TopAppBar(
                            title = {
                                Text(
                                    text = title,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 21.sp
                                )
                            },
                            navigationIcon = {
                                if (!isMainScreen) {
                                    TextButton(
                                        onClick = {
                                            currentScreen = Screen.List
                                        }
                                    ) {
                                        Text("Back")
                                    }
                                }
                            },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor =
                                    MaterialTheme.colorScheme.surface,
                                titleContentColor =
                                    MaterialTheme.colorScheme.onSurface
                            )
                        )
                    },

                    floatingActionButton = {
                        if (isMainScreen) {
                            FloatingActionButton(
                                onClick = {
                                    currentScreen = Screen.Add
                                }
                            ) {
                                Text(
                                    text = "+",
                                    fontSize = 28.sp,
                                    fontWeight = FontWeight.Normal
                                )
                            }
                        }
                    }
                ) { innerPadding ->

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .padding(horizontal = 16.dp, vertical = 12.dp)
                    ) {

                        when (val screen = currentScreen) {

                            is Screen.List -> {
                                StudentListScreen(
                                    viewModel = viewModel,
                                    onAddClick = {
                                        currentScreen = Screen.Add
                                    },
                                    onStudentClick = { studentId ->
                                        currentScreen =
                                            Screen.Edit(studentId)
                                    }
                                )
                            }

                            is Screen.Add -> {
                                AddStudentScreen(
                                    viewModel = viewModel,
                                    onDone = {
                                        currentScreen = Screen.List
                                    }
                                )
                            }

                            is Screen.Edit -> {
                                EditStudentScreen(
                                    viewModel = viewModel,
                                    studentId = screen.studentId,
                                    onDone = {
                                        currentScreen = Screen.List
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
