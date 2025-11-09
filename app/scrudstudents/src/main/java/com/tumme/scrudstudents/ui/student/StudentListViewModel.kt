package com.tumme.scrudstudents.ui.student

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tumme.scrudstudents.data.local.model.StudentEntity
import com.tumme.scrudstudents.data.repository.SCRUDRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * PURPOSE: Hold UI state (students list + UI events) and expose it to Compose.
 * DATA FLOW (down): Repository Flow -> stateIn -> StateFlow<List<StudentEntity>> -> UI collects.
 * DATA FLOW (up via actions): UI calls insert/delete -> repo -> DAO -> Room -> Flow re-emits -> UI updates.
 */
@HiltViewModel
class StudentListViewModel @Inject constructor(
    /** PARAM: repo — provides student data operations. */
    private val repo: SCRUDRepository
) : ViewModel() {

    /**
     * PURPOSE: Hot observable state for the UI. Wrap DAO Flow with `stateIn` to:
     * - Cache the latest value (survive configuration changes in VM scope).
     * - Provide an initial value (emptyList) before Room emits.
     * - Start collecting lazily when the UI first observes.
     * ROLE: Read in Compose via `collectAsState()` to trigger recomposition on updates.
     */
    private val _students: StateFlow<List<StudentEntity>> =
        repo.getAllStudents().stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
    val students: StateFlow<List<StudentEntity>> = _students

    // UI event / error Flow
    /**
     * PURPOSE: One-off UI messages. Exposed as read-only SharedFlow.
     * ROLE: UI can collect to show transient messages; not persisted state.
     */
    private val _events = MutableSharedFlow<String>()
    val events = _events.asSharedFlow()

    /**
     * PURPOSE: Delete a student.
     * PARAMS: [student] — entity to remove.
     * EFFECT: Triggers Room change -> DAO Flow emits -> students StateFlow updates -> UI recomposes.
     */
    fun deleteStudent(student: StudentEntity) = viewModelScope.launch {
        repo.deleteStudent(student)
        _events.emit("Student deleted")
    }

    /**
     * PURPOSE: Insert (or replace) a student.
     * PARAMS: [student] — entity to add.
     * EFFECT: Same reactivity as delete.
     */
    fun insertStudent(student: StudentEntity) = viewModelScope.launch {
        repo.insertStudent(student)
        _events.emit("Student inserted")
    }

    /**
     * PURPOSE: One-shot lookup by ID (non-reactive).
     * PARAMS: [id] — primary key.
     * RETURN: StudentEntity? — null if not found.
     */
    suspend fun findStudent(id: Int) = repo.getStudentById(id)

}