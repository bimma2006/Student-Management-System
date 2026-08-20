package com.example.studentmanagementsystem

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface StudentDao {

    // Create: අලුත් ශිෂ්‍යයෙක් පද්ධතියට ඇතුළත් කිරීම
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addStudent(student: Student)

    // Update: ශිෂ්‍යයෙකුගේ විස්තර වෙනස් කිරීම
    @Update
    suspend fun updateStudent(student: Student)

    // Delete: ශිෂ්‍යයෙකුගේ වාර්තාවක් මකා දැමීම
    @Delete
    suspend fun deleteStudent(student: Student)

    // Read: සියලුම ශිෂ්‍යයන්ගේ විස්තර පිළිවෙළකට ලබාගැනීම
    @Query("SELECT * FROM student_table ORDER BY id ASC")
    fun readAllData(): LiveData<List<Student>>
}
