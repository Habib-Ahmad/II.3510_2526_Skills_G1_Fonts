package com.tumme.scrudstudents.ui.course

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tumme.scrudstudents.data.local.model.CourseEntity
import com.tumme.scrudstudents.data.local.model.LevelCourse

private val LEVELS = LevelCourse.entries

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CourseFormScreen(
    viewModel: CourseViewModel = hiltViewModel(),
    onSaved: () -> Unit = {}
) {
    var id by remember { mutableStateOf((0..10000).random()) }
    var name by remember { mutableStateOf("") }
    var ectsText by remember { mutableStateOf("1.0") }
    var level by remember { mutableStateOf(LEVELS.first()) }

    var ectsError by remember { mutableStateOf<String?>(null) }
    var nameError by remember { mutableStateOf<String?>(null) }

    var expanded by remember { mutableStateOf(false) }

    fun validate(): Boolean {
        nameError = if (name.isBlank()) "Name is required" else null
        val ects = ectsText.toFloatOrNull()
        ectsError = if (ects == null || ects <= 0f) "ECTS must be > 0" else null
        return nameError == null && ectsError == null
    }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Course name") },
            isError = nameError != null,
            supportingText = { if (nameError != null) Text(nameError!!) },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = ectsText,
            onValueChange = { ectsText = it },
            label = { Text("ECTS (float)") },
            isError = ectsError != null,
            supportingText = { if (ectsError != null) Text(ectsError!!) },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                value = level.value,
                onValueChange = {},
                readOnly = true,
                label = { Text("Level") },
                modifier = Modifier.menuAnchor().fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                LEVELS.forEach { opt ->
                    DropdownMenuItem(
                        text = { Text(opt.value) },
                        onClick = {
                            level = opt
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        Button(onClick = {
            if (!validate()) return@Button
            val ects = ectsText.toFloat()
            viewModel.insert(
                CourseEntity(
                    idCourse = id,
                    nameCourse = name,
                    ectsCourse = ects,
                    levelCourse = level
                )
            )
            onSaved()
        }) { Text("Save") }
    }
}
