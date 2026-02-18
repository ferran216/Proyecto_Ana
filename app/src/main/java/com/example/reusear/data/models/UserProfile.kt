package com.example.reusear.data.models

data class UserProfile(
    val name: String = "Usuario",
    val projectsCompleted: Int = 0,
    val itemsShared: Int = 0,
    val totalPoints: Int = 0,
    val currentStreak: Int = 0,
    val longestStreak: Int = 0,
    val co2Saved: Double = 0.0, // en kg
    val joinedDate: Long = System.currentTimeMillis()
)

