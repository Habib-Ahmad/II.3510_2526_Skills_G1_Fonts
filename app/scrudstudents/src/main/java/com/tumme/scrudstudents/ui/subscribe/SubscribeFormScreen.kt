package com.tumme.scrudstudents.ui.subscribe

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tumme.scrudstudents.data.local.model.SubscribeEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubscribeFormScreen(
    viewModel: SubscribeViewModel = hiltViewModel(),
    onSaved: () -> Unit = {}
) {
    val students by viewModel.students.collectAsState()
    val courses by viewModel.courses.collectAsState()

    var selectedStudentId by remember { mutableStateOf<Int?>(null) }
    var selectedCourseId by remember { mutableStateOf<Int?>(null) }
    var scoreText by remember { mutableStateOf("10.0") }

    var studentMenu by remember { mutableStateOf(false) }
    var courseMenu by remember { mutableStateOf(false) }
    var scoreError by remember { mutableStateOf<String?>(null) }

    fun validate(): Boolean {
        val s = scoreText.toFloatOrNull()
        scoreError = if (s == null) "Score must be a number" else null
        return selectedStudentId != null && selectedCourseId != null && scoreError == null
    }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        // Student dropdown (show last + first)
        ExposedDropdownMenuBox(expanded = studentMenu, onExpandedChange = { studentMenu = !studentMenu }) {
            OutlinedTextField(
                value = selectedStudentId?.let { id ->
                    students.firstOrNull { it.idStudent == id }?.let { "${it.lastName} ${it.firstName}" }
                } ?: "",
                onValueChange = {},
                readOnly = true,
                label = { Text("Student") },
                modifier = Modifier.menuAnchor().fillMaxWidth()
            )
            ExposedDropdownMenu(expanded = studentMenu, onDismissRequest = { studentMenu = false }) {
                students.forEach { s ->
                    DropdownMenuItem(
                        text = { Text("${s.lastName} ${s.firstName}") },
                        onClick = { selectedStudentId = s.idStudent; studentMenu = false }
                    )
                }
            }
        }
        Spacer(Modifier.height(8.dp))

        // Course dropdown (show course name)
        ExposedDropdownMenuBox(expanded = courseMenu, onExpandedChange = { courseMenu = !courseMenu }) {
            OutlinedTextField(
                value = selectedCourseId?.let { id ->
                    courses.firstOrNull { it.idCourse == id }?.nameCourse
                } ?: "",
                onValueChange = {},
                readOnly = true,
                label = { Text("Course") },
                modifier = Modifier.menuAnchor().fillMaxWidth()
            )
            ExposedDropdownMenu(expanded = courseMenu, onDismissRequest = { courseMenu = false }) {
                courses.forEach { c ->
                    DropdownMenuItem(
                        text = { Text(c.nameCourse) },
                        onClick = { selectedCourseId = c.idCourse; courseMenu = false }
                    )
                }
            }
        }
        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = scoreText,
            onValueChange = { scoreText = it },
            label = { Text("Score (Float)") },
            isError = scoreError != null,
            supportingText = { if (scoreError != null) Text(scoreError!!) },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        Button(onClick = {
            if (!validate()) return@Button
            viewModel.upsert(
                SubscribeEntity(
                    studentId = selectedStudentId!!,
                    courseId = selectedCourseId!!,
                    score = scoreText.toFloat()
                )
            )
            onSaved()
        }) { Text("Save") }
    }
}
