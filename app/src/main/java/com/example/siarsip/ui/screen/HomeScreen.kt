package com.example.siarsip.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.siarsip.data.TaskData
import com.example.siarsip.model.Task
import com.example.siarsip.ui.theme.OrangePrimary
import com.example.siarsip.ui.theme.OrangeSecondary
import com.example.siarsip.ui.theme.BackgroundLight

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {

    var selectedTab by remember { mutableStateOf(0) }
    var query by remember { mutableStateOf("") }

    // Kita buat 'tasks' jadi state agar bisa dihapus
    val tasks = remember { mutableStateListOf<Task>().apply { addAll(TaskData.initialTasks) } }

    Scaffold(
        topBar = {
            HomeAppBar()
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate("add") },
                containerColor = OrangePrimary,
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, contentDescription = "Tambah Tugas")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(OrangePrimary)
                    .padding(16.dp)
            ) {
                HomeTabs(selectedTab = selectedTab, onTabSelected = { selectedTab = it })
                Spacer(Modifier.height(16.dp))
                SearchBar(query = query, onQueryChange = { query = it })
            }

            if (selectedTab == 0) {
                TaskList(
                    navController = navController,
                    query = query,
                    tasks = tasks, // Kirim daftar 'tasks' yang stateful
                    onDeleteTask = { task ->
                        tasks.remove(task) // Logika untuk hapus
                    }
                )
            } else {
                CourseList(query = query)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeAppBar() {
    TopAppBar(
        title = { Text("Repository Project", fontWeight = FontWeight.Bold) },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = OrangePrimary,
            titleContentColor = Color.White
        )
    )
}

@Composable
fun HomeTabs(selectedTab: Int, onTabSelected: (Int) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Tombol 1: Tugas Saya
        Button(
            onClick = { onTabSelected(0) },
            modifier = Modifier
                .weight(1f)
                .height(48.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                // Jika aktif (selectedTab == 0), background putih, teks oranye
                containerColor = if (selectedTab == 0) Color.White else OrangeSecondary,
                contentColor = if (selectedTab == 0) OrangePrimary else Color.White
            ),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp)
        ) {
            Text("Tugas Saya", fontWeight = FontWeight.SemiBold)
        }

        // Tombol 2: Eksplorasi
        Button(
            onClick = { onTabSelected(1) },
            modifier = Modifier
                .weight(1f)
                .height(48.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                // Jika aktif (selectedTab == 1), background putih, teks oranye
                containerColor = if (selectedTab == 1) Color.White else OrangeSecondary,
                contentColor = if (selectedTab == 1) OrangePrimary else Color.White
            ),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp)
        ) {
            Text("Eksplorasi", fontWeight = FontWeight.SemiBold)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchBar(query: String, onQueryChange: (String) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        TextField(
            value = query,
            onValueChange = onQueryChange,
            placeholder = { Text("Cari Project...") },
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(12.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                disabledIndicatorColor = Color.Transparent
            )
        )
        Spacer(Modifier.width(8.dp))
        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            IconButton(
                onClick = { /* TODO: Filter logic */ },
                modifier = Modifier.size(56.dp),
            ) {
                Icon(Icons.Default.FilterList, contentDescription = "Filter")
            }
        }
    }
}

@Composable
fun TaskList(
    navController: NavController,
    query: String,
    tasks: List<Task>,
    onDeleteTask: (Task) -> Unit
) {
    val filtered = tasks.filter {
        it.title.contains(query, ignoreCase = true) || it.course.contains(query, ignoreCase = true)
    }

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(16.dp)
    ) {
        items(filtered, key = { it.id }) { task ->
            TaskCard(
                task = task,
                onCardClick = {
                    // Navigasi ke Detail Screen
                    navController.navigate("detail/${task.id}")
                },
                onEditClick = {
                    // Navigasi ke Edit Screen
                    navController.navigate("edit/${task.id}")
                },
                onDeleteClick = {
                    // Panggil fungsi hapus
                    onDeleteTask(task)
                }
            )
        }
    }
}

@Composable
fun TaskCard(
    task: Task,
    onCardClick: () -> Unit,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    // State untuk mengontrol menu dropdown
    var menuExpanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCardClick() }, // Klik card -> onCardClick
        elevation = CardDefaults.cardElevation(2.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.titleLarge.copy(fontSize = 18.sp, fontWeight = FontWeight.SemiBold),
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 8.dp)
                )

                // Box untuk 'anchor' menu dropdown
                Box {
                    IconButton(onClick = { menuExpanded = true }) {
                        Icon(Icons.Default.MoreVert, contentDescription = "Options")
                    }

                    // Menu Dropdown
                    DropdownMenu(
                        expanded = menuExpanded,
                        onDismissRequest = { menuExpanded = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Edit Tugas") },
                            onClick = {
                                menuExpanded = false
                                onEditClick()
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Hapus Tugas") },
                            onClick = {
                                menuExpanded = false
                                onDeleteClick()
                            }
                        )
                    }
                }
            }
            Spacer(Modifier.height(8.dp))
            Card(
                shape = RoundedCornerShape(50),
                colors = CardDefaults.cardColors(
                    containerColor = OrangeSecondary.copy(alpha = 0.2f),
                    contentColor = OrangePrimary
                )
            ) {
                Text(task.course, style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp))
            }
            Spacer(Modifier.height(12.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = if (task.isPublic) Icons.Default.Public else Icons.Default.Lock,
                        contentDescription = "Visibility",
                        modifier = Modifier.size(16.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = if (task.isPublic) "Publik" else "Private",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.width(12.dp))
                    Icon(
                        imageVector = Icons.Default.Visibility,
                        contentDescription = "Views",
                        modifier = Modifier.size(16.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = task.views.toString(),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Text(
                    text = task.timestamp,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun CourseList(query: String) {
    val courses = TaskData.courses
    val tasks = TaskData.initialTasks
    val filtered = courses.filter { it.contains(query, ignoreCase = true) }

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(16.dp)
    ) {
        items(filtered) { courseName ->
            val taskCount = tasks.count { it.course == courseName }
            CourseCard(courseName = courseName, taskCount = taskCount)
        }
    }
}

@Composable
fun CourseCard(courseName: String, taskCount: Int) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(2.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(courseName, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text(
                    "JSI61103",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(
                "$taskCount\nTugas",
                style = MaterialTheme.typography.titleMedium.copy(color = OrangePrimary),
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Right
            )
        }
    }
}