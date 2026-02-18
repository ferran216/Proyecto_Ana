package com.example.reusear.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "upcycling_projects")
data class UpcyclingProject(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String,
    val difficulty: DifficultyLevel,
    val estimatedTime: Int, // en minutos
    val category: String,
    val materials: List<String>,
    val steps: List<String>,
    val imageUrl: String? = null,
    val isCompleted: Boolean = false,
    val isFavorite: Boolean = false
)

enum class DifficultyLevel {
    EASY, MEDIUM, HARD
}

