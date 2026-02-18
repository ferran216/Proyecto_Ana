package com.example.reusear.data.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.reusear.data.models.Badge

@Dao
interface BadgeDao {

    @Query("SELECT * FROM user_badges ORDER BY id ASC")
    fun getAllBadges(): LiveData<List<Badge>>

    @Query("SELECT * FROM user_badges WHERE isUnlocked = 1 ORDER BY unlockedAt DESC")
    fun getUnlockedBadges(): LiveData<List<Badge>>

    @Query("SELECT * FROM user_badges WHERE id = :badgeId")
    suspend fun getBadgeById(badgeId: Long): Badge?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBadge(badge: Badge): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBadges(badges: List<Badge>)

    @Update
    suspend fun updateBadge(badge: Badge)

    @Query("UPDATE user_badges SET isUnlocked = 1, unlockedAt = :timestamp WHERE id = :badgeId")
    suspend fun unlockBadge(badgeId: Long, timestamp: Long)

    @Query("UPDATE user_badges SET currentProgress = :progress WHERE id = :badgeId")
    suspend fun updateBadgeProgress(badgeId: Long, progress: Int)

    @Query("SELECT COUNT(*) FROM user_badges WHERE isUnlocked = 1")
    suspend fun getUnlockedCount(): Int
}

