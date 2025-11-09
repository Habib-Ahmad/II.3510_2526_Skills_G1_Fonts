package com.tumme.scrudstudents.ui.subscribe

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tumme.scrudstudents.data.local.model.SubscribeEntity
import com.tumme.scrudstudents.data.repository.SCRUDRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SubscribeRowUi(
    val studentId: Int,
    val courseId: Int,
    val studentName: String,
    val courseName: String,
    val score: Float
)

@HiltViewModel
class SubscribeViewModel @Inject constructor(
    private val repo: SCRUDRepository
) : ViewModel() {

    // dropdown data
    val students = repo.getAllStudents().stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
    val courses  = repo.getAllCourses().stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    // list rows with names (combine subscribes + students + courses)
    val rows: StateFlow<List<SubscribeRowUi>> =
        combine(
            repo.getAllSubscribes(),
            students,
            courses
        ) { subs, sList, cList ->
            val sMap = sList.associateBy { it.idStudent }
            val cMap = cList.associateBy { it.idCourse }
            subs.map { sub ->
                val s = sMap[sub.studentId]
                val c = cMap[sub.courseId]
                SubscribeRowUi(
                    studentId = sub.studentId,
                    courseId = sub.courseId,
                    studentName = if (s != null) "${s.lastName} ${s.firstName}" else "Unknown",
                    courseName = c?.nameCourse ?: "Unknown",
                    score = sub.score
                )
            }
        }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun upsert(sub: SubscribeEntity) = viewModelScope.launch { repo.insertSubscribe(sub) } // REPLACE acts like upsert
    fun delete(sub: SubscribeEntity) = viewModelScope.launch { repo.deleteSubscribe(sub) }
}
