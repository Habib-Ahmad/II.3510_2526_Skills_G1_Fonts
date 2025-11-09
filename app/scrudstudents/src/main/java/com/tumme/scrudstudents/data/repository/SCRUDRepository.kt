package com.tumme.scrudstudents.data.repository

import com.tumme.scrudstudents.data.local.dao.CourseDao
import com.tumme.scrudstudents.data.local.dao.StudentDao
import com.tumme.scrudstudents.data.local.dao.SubscribeDao
import com.tumme.scrudstudents.data.local.model.CourseEntity
import com.tumme.scrudstudents.data.local.model.StudentEntity
import com.tumme.scrudstudents.data.local.model.SubscribeEntity
import kotlinx.coroutines.flow.Flow

/**
 * PURPOSE: Single abstraction over DAOs. ViewModels depend on the repository, not DAOs directly.
 * DATA FLOW: DAO (Flow/IO) -> Repository -> ViewModel (StateFlow) -> UI (collectAsState()).
 * UI events (insert/delete) -> ViewModel -> Repository -> DAO -> Room -> DAO Flow re-emits.
 */
class SCRUDRepository(
    // PARAMS: DAOs provided via DI (Hilt). Each DAO handles one table.
    private val studentDao: StudentDao,
    private val courseDao: CourseDao,
    private val subscribeDao: SubscribeDao
) {
    // Students
    /** Forward reactive list of students to ViewModel. */
    fun getAllStudents(): Flow<List<StudentEntity>> = studentDao.getAllStudents()

    /** Write: insert/replace a student (triggers Room change -> Flow re-emission). */
    suspend fun insertStudent(student: StudentEntity) = studentDao.insert(student)

    /** Write: delete a student (triggers Flow re-emission). */
    suspend fun deleteStudent(student: StudentEntity) = studentDao.delete(student)

    /** One-shot read for details/edits. */
    suspend fun getStudentById(id: Int) = studentDao.getStudentById(id)

    // Courses
    fun getAllCourses(): Flow<List<CourseEntity>> = courseDao.getAllCourses()
    suspend fun insertCourse(course: CourseEntity) = courseDao.insert(course)
    suspend fun deleteCourse(course: CourseEntity) = courseDao.delete(course)
    suspend fun getCourseById(id: Int) = courseDao.getCourseById(id)

    // Subscribes
    fun getAllSubscribes(): Flow<List<SubscribeEntity>> = subscribeDao.getAllSubscribes()
    fun getSubscribesByStudent(sId: Int): Flow<List<SubscribeEntity>> = subscribeDao.getSubscribesByStudent(sId)
    fun getSubscribesByCourse(cId: Int): Flow<List<SubscribeEntity>> = subscribeDao.getSubscribesByCourse(cId)
    suspend fun insertSubscribe(subscribe: SubscribeEntity) = subscribeDao.insert(subscribe)
    suspend fun deleteSubscribe(subscribe: SubscribeEntity) = subscribeDao.delete(subscribe)
}