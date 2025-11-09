package com.tumme.scrudstudents.ui.subscribe

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tumme.scrudstudents.data.local.model.SubscribeEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubscribeListScreen(
    viewModel: SubscribeViewModel = hiltViewModel(),
    onNavigateToForm: () -> Unit = {},
    onNavigateToDetail: (Int) -> Unit = {},
    onNavigateToCourses: () -> Unit = {},
    onNavigateToStudents: () -> Unit = {},
    onNavigateToSubscribes: () -> Unit = {}
) {
    val rows by viewModel.rows.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Subscribes") },
                actions = {
                    TextButton(onClick = onNavigateToStudents) { Text("Students") }
                    TextButton(onClick = onNavigateToCourses)  { Text("Courses") }
                }
            )
        },
        floatingActionButton = { FloatingActionButton(onClick = onNavigateToForm) { Text("+") } }
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Row(Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                Text("Student", Modifier.weight(0.4f))
                Text("Course",  Modifier.weight(0.4f))
                Text("Score",   Modifier.weight(0.2f))
            }
            Divider()
            LazyColumn(Modifier.fillMaxSize()) {
                items(rows) { r ->
                    Row(Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                        Text(r.studentName, Modifier.weight(0.4f))
                        Text(r.courseName,  Modifier.weight(0.4f))
                        Text(r.score.toString(), Modifier.weight(0.2f))
                        Button(
                            onClick = {
                                viewModel.delete(SubscribeEntity(r.studentId, r.courseId, r.score))
                            },
                            modifier = Modifier.padding(start = 8.dp)
                        ) { Text("Delete") }
                    }
                }
            }
        }
    }
}
