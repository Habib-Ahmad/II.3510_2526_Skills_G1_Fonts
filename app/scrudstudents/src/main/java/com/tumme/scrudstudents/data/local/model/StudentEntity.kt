package com.tumme.scrudstudents.data.local.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

/**
 * PURPOSE: Defines the Room entity (table row) for the "students" table.
 * LAYER: Model (local database). Used by DAO -> Repository -> ViewModel -> UI.
 * DATA FLOW: Room persists/reads this type; DAO returns entities to repository; repository exposes to ViewModel;
 * ViewModel publishes to UI via StateFlow which Compose collects and displays.
 */
@Entity(tableName = "students")
data class StudentEntity(
    /** Primary key for the student. In this lab it's provided from UI; could be auto-generated in real apps. */
    @PrimaryKey val idStudent: Int,
    /** Last name (family name). Used for sorting/display. */
    val lastName: String,
    /** First name (given name). Used for sorting/display. */
    val firstName: String,
    /** Date of birth. ROLE: stored as a Date; typically needs a Room TypeConverter (Long <-> Date). */
    val dateOfBirth: Date,
    /** Gender. ROLE: enum; usually persisted via a TypeConverter (e.g., String <-> Gender). */
    val gender: Gender
)