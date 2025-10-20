package com.example.siarsip.ui.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Public
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.siarsip.data.TaskData
import com.example.siarsip.ui.theme.OrangePrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditTaskScreen(navController: NavController, taskId: Int) {
    val task = TaskData.initialTasks.find { it.id == taskId }

    if (task != null) {
        var title by remember { mutableStateOf(task.title) }
        var course by remember { mutableStateOf(task.course) }
        var taskType by remember { mutableStateOf(task.taskType) }
        var link by remember { mutableStateOf(task.link) }
        var desc by remember { mutableStateOf(task.description) }
        var isPublic by remember { mutableStateOf(task.isPublic) }

        val coursesList = TaskData.courses
        val taskTypesList = TaskData.taskTypes

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Edit Tugas", fontWeight = FontWeight.Bold) },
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
                            task.title = title
                            task.course = course
                            task.taskType = taskType
                            task.link = link
                            task.description = desc
                            task.isPublic = isPublic
                            navController.popBackStack()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                            .height(48.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = OrangePrimary)
                    ) {
                        Text("Simpan Perubahan")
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
    } else {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Tugas tidak ditemukan", Modifier.padding(24.dp))
        }
    }
}

@Composable
fun FormTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    singleLine: Boolean = true,
    minLines: Int = 1
) {
    Text(label, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
    Spacer(Modifier.height(4.dp))
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder) },
        modifier = Modifier.fillMaxWidth(),
        singleLine = singleLine,
        minLines = minLines
    )
    Spacer(Modifier.height(16.dp))
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormDropdown(
    label: String,
    options: List<String>,
    selectedOption: String,
    onOptionSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Text(label, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
    Spacer(Modifier.height(4.dp))
    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        OutlinedTextField(
            value = selectedOption,
            onValueChange = {},
            readOnly = true,
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
            },
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth()
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        onOptionSelected(option)
                        expanded = false
                    }
                )
            }
        }
    }
    Spacer(Modifier.height(16.dp))
}

@Composable
fun VisibilitySelector(isPublic: Boolean, onVisibilityChange: (Boolean) -> Unit) {
    Text("Visibility", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
    Spacer(Modifier.height(4.dp))
    Card(
        modifier = Modifier.fillMaxWidth(),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Column(Modifier.selectableGroup().padding(vertical = 8.dp)) {
            VisibilityOption(
                text = "Publik",
                description = "Semua mahasiswa bisa melihat dan mengakses link tugas anda",
                icon = Icons.Default.Public,
                selected = isPublic,
                onClick = { onVisibilityChange(true) }
            )
            Divider(Modifier.padding(horizontal = 16.dp))
            VisibilityOption(
                text = "Private",
                description = "Hanya anda yang dapat melihat tugas anda",
                icon = Icons.Default.Lock,
                selected = !isPublic,
                onClick = { onVisibilityChange(false) }
            )
        }
    }
}

@Composable
fun VisibilityOption(
    text: String,
    description: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    selected: Boolean,
    onClick: () -> Unit
) {
    Row(
        Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
            .selectable(
                selected = selected,
                onClick = onClick,
                role = Role.RadioButton
            )
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = selected,
            onClick = null
        )
        Spacer(Modifier.width(16.dp))
        Icon(imageVector = icon, contentDescription = null, modifier = Modifier.size(24.dp))
        Spacer(Modifier.width(16.dp))
        Column(Modifier.weight(1f)) {
            Text(text, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold)
            Text(description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}