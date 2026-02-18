package com.example.reusear.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "community_items")
data class CommunityItem(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String,
    val category: String,
    val condition: ItemCondition,
    val location: String,
    val contactInfo: String,
    val imageUrl: String? = null,
    val isOffered: Boolean = true, // true = ofrecer, false = buscar
    val createdAt: Long = System.currentTimeMillis(),
    val userId: String = "user_local" // Para futura implementación multi-usuario
)

enum class ItemCondition {
    NUEVO, COMO_NUEVO, BUEN_ESTADO, USADO, NECESITA_REPARACION
}

