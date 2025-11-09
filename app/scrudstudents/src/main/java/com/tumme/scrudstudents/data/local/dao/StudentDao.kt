package com.tumme.scrudstudents.data.local.dao

import androidx.room.*
import com.tumme.scrudstudents.data.local.model.StudentEntity
import kotlinx.coroutines.flow.Flow

/**
 * PURPOSE: Data Access Object for Student CRUD against the Room database.
 * DATA FLOW: Room <-> DAO <-> Repository. Returning Flow makes the UI reactive to DB changes.
 */
@Dao
interface StudentDao {
    /**
     * PURPOSE: Stream all students ordered by last/first name.
     * RETURN: Flow<List<StudentEntity>> — emits a new list whenever the table changes.
     * RECOMPOSITION: When collected up the chain and exposed to Compose, new emissions trigger UI updates.
     */
    @Query("SELECT * FROM students ORDER BY lastName, firstName")
    fun getAllStudents(): Flow<List<StudentEntity>>

    /**
     * PURPOSE: Insert or replace a single student.
     * PARAMS: [student] — entity to persist.
     * NOTES: suspend = Room performs IO off the main thread.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(student: StudentEntity)

    /**
     * PURPOSE: Delete the given student.
     * PARAMS: [student] — entity to remove.
     */
    @Delete
    suspend fun delete(student: StudentEntity)

    /**
     * PURPOSE: Fetch a single student by ID, one-shot (non-reactive).
     * PARAMS: [id] — primary key.
     * RETURN: StudentEntity? — null if not found.
     */
    @Query("SELECT * FROM students WHERE idStudent = :id LIMIT 1")
    suspend fun getStudentById(id: Int): StudentEntity?
}