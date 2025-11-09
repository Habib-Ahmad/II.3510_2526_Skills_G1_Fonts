package com.tumme.scrudstudents.ui.course

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tumme.scrudstudents.data.local.model.CourseEntity
import com.tumme.scrudstudents.data.repository.SCRUDRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CourseViewModel @Inject constructor(
    private val repo: SCRUDRepository
) : ViewModel() {

    // List state for UI (reactive)
    val courses: StateFlow<List<CourseEntity>> =
        repo.getAllCourses().stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    // CRUD
    fun insert(course: CourseEntity) = viewModelScope.launch { repo.insertCourse(course) }
    fun delete(course: CourseEntity) = viewModelScope.launch { repo.deleteCourse(course) }
    suspend fun find(id: Int) = repo.getCourseById(id)
}
