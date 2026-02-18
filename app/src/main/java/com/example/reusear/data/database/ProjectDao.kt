package com.example.reusear.data.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.reusear.data.models.UpcyclingProject

@Dao
interface ProjectDao {

    @Query("SELECT * FROM upcycling_projects ORDER BY id DESC")
    fun getAllProjects(): LiveData<List<UpcyclingProject>>

    @Query("SELECT * FROM upcycling_projects WHERE isFavorite = 1")
    fun getFavoriteProjects(): LiveData<List<UpcyclingProject>>

    @Query("SELECT * FROM upcycling_projects WHERE isCompleted = 1")
    fun getCompletedProjects(): LiveData<List<UpcyclingProject>>

    @Query("SELECT * FROM upcycling_projects WHERE id = :projectId")
    suspend fun getProjectById(projectId: Long): UpcyclingProject?

    @Query("SELECT * FROM upcycling_projects WHERE category = :category")
    fun getProjectsByCategory(category: String): LiveData<List<UpcyclingProject>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProject(project: UpcyclingProject): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProjects(projects: List<UpcyclingProject>)

    @Update
    suspend fun updateProject(project: UpcyclingProject)

    @Delete
    suspend fun deleteProject(project: UpcyclingProject)

    @Query("UPDATE upcycling_projects SET isFavorite = :isFavorite WHERE id = :projectId")
    suspend fun updateFavoriteStatus(projectId: Long, isFavorite: Boolean)

    @Query("UPDATE upcycling_projects SET isCompleted = :isCompleted WHERE id = :projectId")
    suspend fun updateCompletedStatus(projectId: Long, isCompleted: Boolean)

    @Query("SELECT COUNT(*) FROM upcycling_projects WHERE isCompleted = 1")
    suspend fun getCompletedCount(): Int
}

