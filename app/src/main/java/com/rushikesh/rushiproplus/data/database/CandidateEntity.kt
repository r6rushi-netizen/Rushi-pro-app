package com.rushikesh.rushiproplus.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "candidates")
data class CandidateEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String = "",
    val phone: String = "",
    val email: String = "",
    val designation: String = "",
    val experience: String = "",
    val education: String = "",
    val skills: String = "",
    val currentCtc: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
