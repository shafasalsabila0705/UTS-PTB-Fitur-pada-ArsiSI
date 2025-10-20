package com.example.siarsip.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.siarsip.data.TaskData
import com.example.siarsip.model.Task
import com.example.siarsip.ui.theme.OrangePrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTaskScreen(navController: NavController) {
    var title by remember { mutableStateOf("") }
    var course by remember { mutableStateOf(TaskData.courses.first()) }
    var taskType by remember { mutableStateOf(TaskData.taskTypes.first()) }
    var link by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }
    var isPublic by remember { mutableStateOf(true) }

    val coursesList = TaskData.courses
    val taskTypesList = TaskData.taskTypes

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tambah Tugas Baru", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = OrangePrimary,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        },
        bottomBar = {
            Surface(shadowElevation = 8.dp) {
                Button(
                    onClick = {
                        val newId = (TaskData.initialTasks.maxOfOrNull { it.id } ?: 0) + 1
                        val newTask = Task(
                            id = newId,
                            title = title,
                            course = course,
                            description = desc,
                            isPublic = isPublic,
                            taskType = taskType,
                            link = link,
                            views = 0,
                            timestamp = "Baru saja"
                        )
                        TaskData.initialTasks.add(0, newTask)
                        navController.popBackStack()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .height(48.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = OrangePrimary),
                    enabled = title.isNotBlank() && desc.isNotBlank() && link.isNotBlank()
                ) {
                    Text("Simpan")
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(Modifier.height(16.dp))

            FormTextField(
                label = "Judul Tugas",
                value = title,
                onValueChange = { title = it },
                placeholder = "Contoh : Tugas Use Case Diagram"
            )

            FormDropdown(
                label = "Mata Kuliah",
                options = coursesList,
                selectedOption = course,
                onOptionSelected = { course = it }
            )

            FormDropdown(
                label = "Tipe Tugas",
                options = taskTypesList,
                selectedOption = taskType,
                onOptionSelected = { taskType = it }
            )

            FormTextField(
                label = "Link Tugas",
                value = link,
                onValueChange = { link = it },
                placeholder = "https://drive.google.com/..."
            )

            FormTextField(
                label = "Deskripsi",
                value = desc,
                onValueChange = { desc = it },
                placeholder = "Jelaskan tentang tugas ini ..",
                singleLine = false,
                minLines = 4
            )

            VisibilitySelector(
                isPublic = isPublic,
                onVisibilityChange = { isPublic = it }
            )

            Spacer(Modifier.height(16.dp))
        }
    }
}