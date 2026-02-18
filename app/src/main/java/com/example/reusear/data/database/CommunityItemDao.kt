package com.example.reusear.data.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.reusear.data.models.CommunityItem

@Dao
interface CommunityItemDao {

    @Query("SELECT * FROM community_items ORDER BY createdAt DESC")
    fun getAllItems(): LiveData<List<CommunityItem>>

    @Query("SELECT * FROM community_items WHERE isOffered = 1 ORDER BY createdAt DESC")
    fun getOfferedItems(): LiveData<List<CommunityItem>>

    @Query("SELECT * FROM community_items WHERE isOffered = 0 ORDER BY createdAt DESC")
    fun getRequestedItems(): LiveData<List<CommunityItem>>

    @Query("SELECT * FROM community_items WHERE id = :itemId")
    suspend fun getItemById(itemId: Long): CommunityItem?

    @Query("SELECT * FROM community_items WHERE category = :category")
    fun getItemsByCategory(category: String): LiveData<List<CommunityItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItem(item: CommunityItem): Long

    @Update
    suspend fun updateItem(item: CommunityItem)

    @Delete
    suspend fun deleteItem(item: CommunityItem)

    @Query("SELECT COUNT(*) FROM community_items WHERE isOffered = 1")
    suspend fun getOfferedCount(): Int
}

