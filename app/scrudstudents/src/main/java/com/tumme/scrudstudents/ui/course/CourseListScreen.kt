package com.tumme.scrudstudents.ui.course

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tumme.scrudstudents.data.local.model.CourseEntity
import com.tumme.scrudstudents.ui.components.TableHeader

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CourseListScreen(
    viewModel: CourseViewModel = hiltViewModel(),
    onNavigateToForm: () -> Unit = {},
    onNavigateToStudents: () -> Unit = {},
    onNavigateToSubscribes: () -> Unit = {}
) {
    val courses by viewModel.courses.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Courses") },
                actions = {
                    TextButton(onClick = onNavigateToStudents)  { Text("Students") }
                    TextButton(onClick = onNavigateToSubscribes){ Text("Subscribes") }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onNavigateToForm) { Text("+") }
        }
    ) { padding ->
        Column(
            Modifier.fillMaxSize().padding(padding).padding(16.dp)
        ) {
            // If you don't have TableHeader, you can remove this block.
            TableHeader(
                cells = listOf("ID", "Name", "ECTS", "Level", "Actions"),
                weights = listOf(0.15f, 0.35f, 0.15f, 0.15f, 0.20f)
            )
            Spacer(Modifier.height(8.dp))

            LazyColumn(Modifier.fillMaxSize()) {
                items(courses) { c -> CourseRow(c, onDelete = { viewModel.delete(c) }) }
            }
        }
    }
}

@Composable
private fun CourseRow(
    course: CourseEntity,
    onDelete: () -> Unit
) {
    Row(Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Text("${course.idCourse}", Modifier.weight(0.15f))
        Text(course.nameCourse, Modifier.weight(0.35f))
        Text(course.ectsCourse.toString(), Modifier.weight(0.15f))
        Text(course.levelCourse.value, Modifier.weight(0.15f))
        Row(Modifier.weight(0.20f)) {
            Button(onClick = onDelete) { Text("Delete") }
        }
    }
}
